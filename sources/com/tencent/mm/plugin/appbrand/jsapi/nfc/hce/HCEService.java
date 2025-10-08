package com.tencent.mm.plugin.appbrand.jsapi.nfc.hce;

import a61.f;
import android.app.KeyguardManager;
import android.content.Intent;
import android.nfc.cardemulation.HostApduService;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.util.Base64;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import n03.l;
import n03.t;
import org.json.JSONException;
import org.json.JSONObject;
import y51.j;
import y51.o;
import y51.p;
import z51.a;

/* loaded from: classes12.dex */
public class HCEService extends HostApduService {

    /* renamed from: d */
    public String f77532d = null;

    /* renamed from: e */
    public List f77533e = null;

    /* renamed from: f */
    public boolean f77534f = false;

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        m2.j("MicroMsg.HCEService", "HCEService onCreate", null);
        this.f77533e = p.b();
        try {
            l lVar = t.f307946r;
        } catch (ClassNotFoundException unused) {
            m2.j("MicroMsg.HCEService", "onCreate init LiteAppNFCServiceMgr", null);
        }
    }

    @Override // android.nfc.cardemulation.HostApduService
    public void onDeactivated(int i16) throws JSONException {
        boolean z16 = false;
        if (!this.f77534f) {
            m2.j("MicroMsg.HCEService", "HCEService onDeactivated reason: %d", Integer.valueOf(i16));
            o oVar = o.f430037n;
            oVar.f430043f = false;
            oVar.f430044g = false;
            Bundle bundle = new Bundle();
            bundle.putInt("key_on_deactivated_reason", i16);
            oVar.g(this.f77532d, 41, bundle);
            return;
        }
        if (f.f1387d == null) {
            f.f1387d = new f();
        }
        f fVar = f.f1387d;
        fVar.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("HCE_KEY_COMMAND_TYPE", "HCE_EVENT_DISCONNECT");
        jSONObject.put("HCE_KEY_REASON", i16);
        a aVar = f.f1386c;
        if (aVar != null && fVar.f1388b != null) {
            z16 = true;
        }
        if (z16 && aVar != null) {
            aVar.a(jSONObject, this);
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        m2.j("MicroMsg.HCEService", "HCEService onDestroy", null);
        if (!this.f77534f) {
            o.f430037n.h();
        } else {
            this.f77534f = false;
            m2.j("MicroMsg.HCEService", "HCEService LiteAppHce onDestroy", null);
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i16, int i17) {
        m2.j("MicroMsg.HCEService", "HCEService onStartCommand", null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        m2.j("MicroMsg.HCEService", "HCEService onStartCommand start: %d", Long.valueOf(jCurrentTimeMillis));
        if (intent == null) {
            return super.onStartCommand(intent, i16, i17);
        }
        try {
        } catch (Exception e16) {
            m2.n("MicroMsg.HCEService", e16, "under dos attack(?): invalid key_result_receiver", new Object[0]);
        }
        if (intent.getIntExtra(WxaLiteAppInfo.KEY_LITE_APP, 0) == 1) {
            ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("key_aid_list");
            if (stringArrayListExtra == null) {
                return super.onStartCommand(intent, i16, i17);
            }
            if (this.f77533e == null) {
                this.f77533e = new ArrayList();
            }
            ((ArrayList) this.f77533e).addAll(stringArrayListExtra);
            return super.onStartCommand(intent, i16, i17);
        }
        o oVar = o.f430037n;
        ResultReceiver resultReceiver = (ResultReceiver) intent.getParcelableExtra("HCE_Result_Receiver");
        oVar.getClass();
        m2.j("MicroMsg.HCEServiceMgr", "setHceService", null);
        oVar.f430048k = this;
        oVar.f430047j = resultReceiver;
        this.f77532d = intent.getStringExtra("key_appid");
        oVar.b(intent);
        String str = this.f77532d;
        ArrayList<String> stringArrayListExtra2 = intent.getStringArrayListExtra("key_aid_list");
        oVar.f430038a = str;
        oVar.f430039b = stringArrayListExtra2;
        oVar.f();
        oVar.f430041d = false;
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        m2.j("MicroMsg.HCEService", "HCEService onStartCommand end: %d, total: %d", Long.valueOf(jCurrentTimeMillis2), Long.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis));
        return super.onStartCommand(intent, i16, i17);
    }

    @Override // android.nfc.cardemulation.HostApduService
    public byte[] processCommandApdu(byte[] bArr, Bundle bundle) throws JSONException {
        j jVar = new j(this, bArr);
        String hexCommand = jVar.f430031b;
        m2.j("MicroMsg.HCEService", "HCECOMMAND processCommandApdu, received command from system: %s", hexCommand);
        if (this.f77533e == null) {
            this.f77533e = new ArrayList();
        }
        m2.j("MicroMsg.HCEService", "liteAppAidList=%s", this.f77533e.toString());
        if (hexCommand.startsWith("00a4")) {
            if (((ArrayList) this.f77533e).contains(jVar.a())) {
                this.f77534f = true;
            }
        }
        boolean zInKeyguardRestrictedInputMode = false;
        if (!this.f77534f) {
            KeyguardManager keyguardManager = (KeyguardManager) a3.f181960a.getSystemService("keyguard");
            if (keyguardManager == null) {
                m2.s("HCEService.Utils", "isScreenLocked failed, cause keyguardManager is null", null);
            } else {
                zInKeyguardRestrictedInputMode = keyguardManager.inKeyguardRestrictedInputMode();
            }
            if (zInKeyguardRestrictedInputMode) {
                return null;
            }
            byte[] bArrEncode = Base64.encode(bArr, 2);
            Bundle bundle2 = new Bundle();
            bundle2.putString("key_apdu_command", new String(bArrEncode, StandardCharsets.UTF_8));
            o.f430037n.c(31, this.f77532d, bundle2);
            return null;
        }
        m2.j("MicroMsg.HCEService", "send liteapp hce command", null);
        if (f.f1387d == null) {
            f.f1387d = new f();
        }
        f fVar = f.f1387d;
        String aidCommand = jVar.a();
        fVar.getClass();
        kotlin.jvm.internal.o.g(hexCommand, "hexCommand");
        kotlin.jvm.internal.o.g(aidCommand, "aidCommand");
        fVar.f1388b = this;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("HCE_KEY_COMMAND_TYPE", "HCE_EVENT_HEX_COMMAND");
        jSONObject.put("HCE_KEY_HEX", hexCommand);
        jSONObject.put("HCE_KEY_AID", aidCommand);
        a aVar = f.f1386c;
        if (((aVar == null || fVar.f1388b == null) ? false : true) && aVar != null) {
            aVar.a(jSONObject, this);
        }
        return null;
    }
}

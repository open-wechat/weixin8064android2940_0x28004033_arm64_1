package com.tencent.mm.plugin.appbrand.jsapi.scanner;

import android.content.Intent;
import android.util.Base64;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.plugin.scanner.i1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class m implements ue.l {

    /* renamed from: a */
    public final /* synthetic */ c0 f78064a;

    /* renamed from: b */
    public final /* synthetic */ int f78065b;

    /* renamed from: c */
    public final /* synthetic */ p f78066c;

    public m(p pVar, c0 c0Var, int i16) {
        this.f78066c = pVar;
        this.f78064a = c0Var;
        this.f78065b = i16;
    }

    @Override // ue.l
    public boolean a(int i16, int i17, Intent intent) {
        int iA;
        String stringExtra;
        String stringExtra2;
        int intExtra = 0;
        p.f78069g = false;
        if (i16 != (this.f78066c.hashCode() & 65535)) {
            return false;
        }
        if (i17 == -1) {
            String strEncodeToString = Base64.encodeToString(new byte[0], 2);
            if (intent != null) {
                stringExtra2 = intent.getStringExtra("key_scan_result");
                byte[] byteArrayExtra = intent.getByteArrayExtra("key_scan_result_raw");
                if (byteArrayExtra != null) {
                    strEncodeToString = Base64.encodeToString(byteArrayExtra, 2);
                }
                stringExtra = intent.getStringExtra("key_scan_result_code_name");
                iA = i1.a(stringExtra);
                intExtra = intent.getIntExtra("key_scan_result_code_version", 0);
            } else {
                iA = 0;
                stringExtra = null;
                stringExtra2 = "";
            }
            HashMap map = new HashMap();
            map.put("charSet", ProtocolPackage.ServerEncoding);
            map.put("rawData", strEncodeToString);
            map.put("codeVersion", Integer.valueOf(intExtra));
            if (iA != 19 && iA != 22) {
                map.put("result", stringExtra2);
                boolean z16 = x8.f182599a;
                map.put("scanType", stringExtra != null ? stringExtra : "");
                this.f78064a.a(this.f78065b, this.f78066c.r("ok", map));
                return true;
            }
            map.put("result", iA != 22 ? stringExtra2 : "");
            map.put("scanType", iA == 22 ? "WX_CODE" : "QR_CODE");
            if (w4.s(this.f78064a.getF139119d())) {
                m2.j("MicroMsg.JsApiScanCode", "online mode", null);
                JsApiScanCode$GetA8KeyTask jsApiScanCode$GetA8KeyTask = new JsApiScanCode$GetA8KeyTask();
                jsApiScanCode$GetA8KeyTask.f78034f = stringExtra2;
                jsApiScanCode$GetA8KeyTask.f78037i = iA;
                jsApiScanCode$GetA8KeyTask.f78038m = intExtra;
                jsApiScanCode$GetA8KeyTask.f78039n = new l(this, jsApiScanCode$GetA8KeyTask, map, stringExtra2);
                jsApiScanCode$GetA8KeyTask.d();
            } else {
                m2.j("MicroMsg.JsApiScanCode", "offline mode", null);
                this.f78064a.a(this.f78065b, this.f78066c.r("ok", map));
            }
        } else if (i17 != 0) {
            this.f78064a.a(this.f78065b, this.f78066c.o("fail"));
        } else {
            this.f78064a.a(this.f78065b, this.f78066c.o("cancel"));
        }
        return true;
    }
}

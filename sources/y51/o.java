package y51;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.nfc.NfcAdapter;
import android.nfc.cardemulation.CardEmulation;
import android.nfc.cardemulation.HostApduService;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.util.Base64;
import com.tencent.mm.plugin.appbrand.jsapi.nfc.hce.HCEService;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import zc1.k0;

/* loaded from: classes12.dex */
public class o {

    /* renamed from: l */
    public static final byte[] f430035l = {0, 0};

    /* renamed from: m */
    public static long f430036m = -1;

    /* renamed from: n */
    public static final o f430037n;

    /* renamed from: b */
    public ArrayList f430039b;

    /* renamed from: c */
    public int f430040c;

    /* renamed from: j */
    public ResultReceiver f430047j;

    /* renamed from: k */
    public HostApduService f430048k;

    /* renamed from: a */
    public String f430038a = null;

    /* renamed from: d */
    public boolean f430041d = false;

    /* renamed from: e */
    public boolean f430042e = true;

    /* renamed from: f */
    public boolean f430043f = false;

    /* renamed from: g */
    public boolean f430044g = false;

    /* renamed from: h */
    public final b61.a f430045h = new m(this, null);

    /* renamed from: i */
    public final b61.b f430046i = new n(this, null);

    static {
        f430037n = null;
        f430037n = new o();
    }

    public static void a(o oVar, byte[] bArr, boolean z16, HostApduService hostApduService) {
        synchronized (oVar) {
            m2.j("MicroMsg.HCEServiceMgr", "HCECOMMAND sendResponseCommandToSystem isDefaultCommand: %b, hasCommandNotResponded: %b", Boolean.valueOf(z16), Boolean.valueOf(oVar.f430042e));
            if (oVar.f430042e) {
                oVar.f430042e = false;
                long jCurrentTimeMillis = System.currentTimeMillis();
                m2.j("MicroMsg.HCEServiceMgr", "HCECOMMAND send response command time: %d, cost: %d", Long.valueOf(jCurrentTimeMillis), Long.valueOf(jCurrentTimeMillis - f430036m));
                if (hostApduService != null) {
                    hostApduService.sendResponseApdu(bArr);
                } else {
                    m2.e("MicroMsg.HCEServiceMgr", "sendResponseCommandToSystem hceService is null", null);
                }
                if (z16) {
                    String str = oVar.f430038a;
                    m2.j("MicroMsg.HCEReportManager", "reportHCEtimeExceeded appId: %s", str);
                    ((q91.d) ((com.tencent.mm.plugin.appbrand.profile.c) uc.f.d(com.tencent.mm.plugin.appbrand.profile.c.class, true))).b(14838, str);
                }
            }
        }
    }

    public void b(Intent intent) {
        int intExtra = intent.getIntExtra("key_time_limit", 1500);
        this.f430040c = intExtra;
        if (intExtra < 1500) {
            m2.j("MicroMsg.HCEServiceMgr", "HCEService timeLimit: %d smaller than: %d and set a valid value", Integer.valueOf(intExtra), 1500);
            this.f430040c = 1500;
        }
        int i16 = this.f430040c;
        if (i16 > 60000) {
            m2.j("MicroMsg.HCEServiceMgr", "HCEService timeLimit: %d, bigger than: %d and set a valid value", Integer.valueOf(i16), Integer.valueOf(CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL));
            this.f430040c = CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL;
        }
        m2.j("MicroMsg.HCEServiceMgr", "HCEService valid timeLimit: %d", Integer.valueOf(this.f430040c));
    }

    public void c(int i16, String str, Bundle bundle) {
        String string;
        m2.j("MicroMsg.HCEServiceMgr", "genCallHCEService type = %d", Integer.valueOf(i16));
        if (i16 == 13) {
            h();
            HostApduService hostApduService = this.f430048k;
            if (hostApduService != null) {
                hostApduService.stopSelf();
                return;
            }
            return;
        }
        b61.a aVar = this.f430045h;
        if (i16 == 31) {
            if (aVar != null) {
                String string2 = bundle.getString("key_apdu_command");
                m mVar = (m) aVar;
                mVar.getClass();
                m2.j("MicroMsg.HCEServiceMgr", "HCECOMMAND send to AppBrand, appId: %s, command: %s", str, string2);
                if (x8.K0(str) || x8.K0(string2)) {
                    m2.e("MicroMsg.HCEServiceMgr", "HCECOMMAND invalid appId or command when send request command to AppBrand", null);
                    return;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putString("key_apdu_command", string2);
                o oVar = mVar.f430033a;
                oVar.g(str, 31, bundle2);
                oVar.f430042e = true;
                if (!oVar.f430043f) {
                    oVar.f430043f = true;
                    oVar.f430044g = false;
                    f430036m = System.currentTimeMillis();
                    k0.a().b(new l(mVar), oVar.f430040c);
                    return;
                }
                if (oVar.f430044g) {
                    m2.s("MicroMsg.HCEServiceMgr", "HCECOMMAND TimeExceeded, just return default command", null);
                    a(oVar, f430035l, true, oVar.f430048k);
                    oVar.f430044g = false;
                    return;
                }
                return;
            }
            return;
        }
        if (i16 != 32) {
            b61.b bVar = this.f430046i;
            switch (i16) {
                case 21:
                    if (bVar != null) {
                        ((n) bVar).getClass();
                        m2.j("MicroMsg.HCEServiceMgr", "HCELifeCycle AppBrandUI onCreate", null);
                        break;
                    }
                    break;
                case 22:
                    if (bVar != null) {
                        n nVar = (n) bVar;
                        nVar.getClass();
                        m2.j("MicroMsg.HCEServiceMgr", "HCELifeCycle AppBrandUI onResume", null);
                        o oVar2 = nVar.f430034a;
                        if (oVar2.f430041d) {
                            oVar2.f();
                            oVar2.f430041d = false;
                            break;
                        }
                    }
                    break;
                case 23:
                    if (bVar != null) {
                        n nVar2 = (n) bVar;
                        nVar2.getClass();
                        m2.j("MicroMsg.HCEServiceMgr", "HCELifeCycle AppBrandUI onPause", null);
                        o oVar3 = nVar2.f430034a;
                        oVar3.h();
                        oVar3.f430041d = true;
                        break;
                    }
                    break;
                case 24:
                    if (bVar != null) {
                        ((n) bVar).getClass();
                        m2.j("MicroMsg.HCEServiceMgr", "HCELifeCycle AppBrandUI onDestroy", null);
                        break;
                    }
                    break;
            }
            return;
        }
        if (aVar != null) {
            String string3 = bundle.getString("key_apdu_command");
            o oVar4 = ((m) aVar).f430033a;
            String str2 = oVar4.f430038a;
            if (str2 == null || !str2.equals(str) || x8.K0(string3)) {
                m2.e("MicroMsg.HCEServiceMgr", "HCECOMMAND not the same appId, or invalid response command, mAppId: %s, appId: %s, responseCommand: %s", oVar4.f430038a, str, string3);
                return;
            }
            byte[] bArrDecode = Base64.decode(string3, 2);
            Object[] objArr = new Object[4];
            objArr[0] = str;
            objArr[1] = string3;
            Pattern pattern = p.f430049a;
            if (bArrDecode == null || bArrDecode.length == 0) {
                string = "";
            } else {
                StringBuilder sb6 = new StringBuilder();
                for (byte b16 : bArrDecode) {
                    int i17 = b16 & 15;
                    int i18 = 48;
                    int i19 = i17 + (i17 < 10 ? 48 : 55);
                    int i26 = (b16 & 240) >> 4;
                    if (i26 >= 10) {
                        i18 = 55;
                    }
                    sb6.append(i26 + i18);
                    sb6.append(i19);
                }
                string = sb6.toString();
            }
            objArr[2] = string;
            objArr[3] = Boolean.valueOf(oVar4.f430042e);
            m2.j("MicroMsg.HCEServiceMgr", "HCECOMMAND response from AppBrand, appId: %s, command in base64: %s, send to system: %s, hasCommandNotResponded: %b", objArr);
            a(oVar4, bArrDecode, false, oVar4.f430048k);
        }
    }

    public List d(Context context) {
        NfcAdapter defaultAdapter = NfcAdapter.getDefaultAdapter(context);
        if (defaultAdapter != null) {
            return CardEmulation.getInstance(defaultAdapter).getAidsForService(new ComponentName(context, (Class<?>) HCEService.class), "payment");
        }
        m2.e("MicroMsg.HCEServiceMgr", "NfcAdapter is null when get registered aid list", null);
        return new ArrayList();
    }

    public void e(boolean z16) {
        Bundle bundle = new Bundle();
        if (z16) {
            bundle.putInt("errCode", 0);
            bundle.putString("errMsg", "");
        } else {
            bundle.putInt("errCode", 13006);
            bundle.putString("errMsg", "register aids failed");
        }
        g(this.f430038a, 12, bundle);
    }

    public void f() {
        HostApduService hostApduService;
        if (this.f430039b == null || (hostApduService = this.f430048k) == null) {
            m2.e("MicroMsg.HCEServiceMgr", "mAidList is null, or mHceService is null fail to register", null);
            return;
        }
        NfcAdapter defaultAdapter = NfcAdapter.getDefaultAdapter(hostApduService);
        if (defaultAdapter == null) {
            m2.e("MicroMsg.HCEServiceMgr", "NfcAdapter is null when register aids", null);
            return;
        }
        CardEmulation cardEmulation = CardEmulation.getInstance(defaultAdapter);
        if (cardEmulation != null) {
            try {
                HostApduService hostApduService2 = this.f430048k;
                ComponentName componentName = new ComponentName(hostApduService2, hostApduService2.getClass());
                boolean zRegisterAidsForService = cardEmulation.registerAidsForService(componentName, "payment", this.f430039b);
                m2.j("MicroMsg.HCEServiceMgr", "register aids result: %b", Boolean.valueOf(zRegisterAidsForService));
                if (!zRegisterAidsForService) {
                    e(false);
                    return;
                }
                e(true);
                List<String> aidsForService = cardEmulation.getAidsForService(componentName, "payment");
                if (aidsForService == null || aidsForService.size() <= 0) {
                    return;
                }
                for (int i16 = 0; i16 < aidsForService.size(); i16++) {
                    m2.e("MicroMsg.HCEServiceMgr", "dynamicAIDList aid=" + aidsForService.get(i16), null);
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.HCEServiceMgr", e16, "HCEService register aid exception", new Object[0]);
                e(false);
            }
        }
    }

    public void g(String str, int i16, Bundle bundle) {
        bundle.putString("key_appid", str);
        bundle.putInt("key_event_type", i16);
        m2.j("MicroMsg.HCEServiceMgr", "HCE EVENT mm to AppBrand", null);
        ResultReceiver resultReceiver = this.f430047j;
        if (resultReceiver != null) {
            resultReceiver.send(10002, bundle);
        }
    }

    public void h() {
        CardEmulation cardEmulation;
        ArrayList arrayList;
        HostApduService hostApduService = this.f430048k;
        if (hostApduService == null) {
            m2.e("MicroMsg.HCEServiceMgr", "mHceService is null fail to unregisterAids", null);
            return;
        }
        NfcAdapter defaultAdapter = NfcAdapter.getDefaultAdapter(hostApduService);
        if (defaultAdapter == null || (cardEmulation = CardEmulation.getInstance(defaultAdapter)) == null) {
            return;
        }
        List<String> listD = d(this.f430048k);
        if (listD != null && (arrayList = this.f430039b) != null) {
            listD.removeAll(arrayList);
            if (!listD.isEmpty()) {
                HostApduService hostApduService2 = this.f430048k;
                m2.j("MicroMsg.HCEServiceMgr", "register with merged AID result: %b", Boolean.valueOf(cardEmulation.registerAidsForService(new ComponentName(hostApduService2, hostApduService2.getClass()), "payment", listD)));
                return;
            }
        }
        HostApduService hostApduService3 = this.f430048k;
        ComponentName componentName = new ComponentName(hostApduService3, hostApduService3.getClass());
        m2.j("MicroMsg.HCEServiceMgr", "HCEService unregister aids", null);
        cardEmulation.removeAidsForService(componentName, "payment");
    }
}

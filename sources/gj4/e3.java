package gj4;

import com.google.android.gms.common.Scopes;
import com.tencent.mm.plugin.appbrand.jsapi.b6;
import com.tencent.mm.plugin.appbrand.jsapi.m9;
import com.tencent.mm.plugin.appbrand.jsapi.media.x3;
import com.tencent.mm.plugin.appbrand.jsapi.t4;
import com.tencent.mm.plugin.appbrand.jsapi.zb;
import com.tencent.mm.pluginsdk.ui.tools.z8;
import com.tencent.mm.sdk.platformtools.ba;
import com.tencent.mm.sdk.platformtools.m6;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class e3 {

    /* renamed from: a */
    public static final Set f247372a = new HashSet();

    /* renamed from: b */
    public static String f247373b = "";

    /* renamed from: c */
    public static String f247374c = "";

    /* renamed from: d */
    public static String f247375d = "";

    public static void a(Map map, boolean z16, String str, String str2) {
        if (map != null) {
            map.put("fromMenu", Boolean.valueOf(z16));
            map.put("keyParam", str);
            if (x8.K0((String) map.get("appId"))) {
                map.put("appId", str2);
            }
        }
    }

    public static void b(String str, Map map) {
        String str2;
        String str3;
        String str4;
        String str5;
        boolean zN1;
        boolean zN12;
        int iQ1;
        int iQ12;
        int iQ13;
        String str6 = str;
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewSecurityUtil", "function name is null or nil.", null);
            return;
        }
        if (map != null) {
            zN1 = x8.n1((Boolean) map.get("fromMenu"));
            str2 = (String) map.get("keyParam");
            if (str2 == null) {
                str2 = "";
            }
            str3 = (String) map.get("appId");
            if (str3 == null) {
                str3 = "";
            }
            zN12 = x8.n1((Boolean) map.get("isSuccess"));
            iQ1 = x8.q1((Integer) map.get("permissionValue"));
            iQ12 = x8.q1((Integer) map.get("baseErrorCode"));
            iQ13 = x8.q1((Integer) map.get("jsapiErrorCode"));
            str4 = (String) map.get("containerEnv");
            if (str4 == null) {
                str4 = "";
            }
            str5 = (String) map.get("miniProgramPath");
            if (str5 == null) {
                str5 = "";
            }
        } else {
            str2 = null;
            str3 = "";
            str4 = str3;
            str5 = str4;
            zN1 = false;
            zN12 = false;
            iQ1 = 0;
            iQ12 = 0;
            iQ13 = 0;
        }
        String str7 = f247373b;
        if (str7 == null) {
            str7 = "";
        }
        m6 m6Var = z8.f181549a;
        String strA = ba.a(str7);
        if (x8.K0(strA) && map != null) {
            String str8 = (String) map.get("report_initUrl");
            if (str8 == null) {
                str8 = "";
            }
            strA = ba.a(str8);
        }
        String str9 = f247374c;
        if (str9 == null) {
            str9 = "";
        }
        String strA2 = ba.a(str9);
        boolean z16 = !x8.K0(str4);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(strA);
        sb6.append(",");
        sb6.append(strA2);
        sb6.append(",");
        String str10 = f247375d;
        sb6.append(str10 != null ? str10 : "");
        sb6.append(",");
        sb6.append(str6 == null ? "" : str6);
        sb6.append(",");
        sb6.append(zN1 ? "1" : "0");
        sb6.append(",");
        if (str2 == null) {
            str2 = "";
        }
        sb6.append(str2);
        sb6.append(",");
        sb6.append(str3);
        sb6.append(",");
        sb6.append(zN12 ? "1" : "0");
        sb6.append(",");
        sb6.append(iQ1);
        if (zN12) {
            sb6.append(",0,0,0");
        } else {
            sb6.append(",0,");
            sb6.append(iQ12);
            sb6.append(",");
            sb6.append(iQ13);
        }
        String string = sb6.toString();
        if (z16) {
            if (System.currentTimeMillis() % 20 == 0) {
                sb6.append(",");
                sb6.append(str4);
                sb6.append(",");
                sb6.append(str5);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(18816, sb6.toString());
            }
        } else {
            if (System.currentTimeMillis() % 20 == 0) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(10417, string);
            }
        }
        HashSet hashSet = (HashSet) f247372a;
        if (hashSet.size() <= 0) {
            hashSet.add("openUrlByExtBrowser");
            hashSet.add("startVoipCall");
            hashSet.add("getCurrentSSID");
            hashSet.add(com.tencent.mm.plugin.appbrand.jsapi.media.c3.NAME);
            hashSet.add("uploadImage");
            hashSet.add("chooseVideo");
            hashSet.add("uploadVideo");
            hashSet.add("getOpenDeviceId");
            hashSet.add("chooseIdCard");
            hashSet.add("recordVideo");
            hashSet.add(x3.NAME);
            hashSet.add("requestWxFacePictureVerify");
            hashSet.add("requestWxFacePictureVerifyUnionVideo");
            hashSet.add(y31.o0.NAME);
            hashSet.add(com.tencent.mm.plugin.appbrand.jsapi.appdownload.g0.NAME);
            hashSet.add(com.tencent.mm.plugin.appbrand.jsapi.appdownload.q.NAME);
            hashSet.add(com.tencent.mm.plugin.appbrand.jsapi.appdownload.x.NAME);
            hashSet.add(com.tencent.mm.plugin.appbrand.jsapi.appdownload.l1.NAME);
            hashSet.add(com.tencent.mm.plugin.appbrand.jsapi.appdownload.m0.NAME);
            hashSet.add("launch3rdApp");
            hashSet.add(com.tencent.mm.plugin.appbrand.jsapi.appdownload.h1.NAME);
            hashSet.add(zb.NAME);
            hashSet.add("launchApplication");
            hashSet.add(com.tencent.mm.plugin.appbrand.jsapi.appdownload.v.NAME);
            hashSet.add(Scopes.PROFILE);
            hashSet.add("addContact");
            hashSet.add("jumpToBizProfile");
            hashSet.add("startTempSession");
            hashSet.add("quicklyAddBrandContact");
            hashSet.add("openBizChat");
            hashSet.add(com.tencent.mm.plugin.appbrand.jsapi.share.d1.NAME);
            hashSet.add("sendAppMessage");
            hashSet.add("sendServiceAppMessage");
            hashSet.add("getSendC2CMessageRequest");
            hashSet.add("shareQQ");
            hashSet.add("selectSingleContact");
            hashSet.add("sendAppMessageToSpecifiedContact");
            hashSet.add("sendSingleAppMessage");
            hashSet.add("openWeApp");
            hashSet.add(com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.l.NAME);
            hashSet.add("addCustomMenuItems");
            hashSet.add("openUrlWithExtraWebview");
            hashSet.add("enableFullScreen");
            hashSet.add("openCustomWebview");
            hashSet.add("openSpecificView");
            hashSet.add("getBrandWCPayBindCardRequest");
            hashSet.add("getTransferMoneyRequest");
            hashSet.add("verifyWCPayPassword");
            hashSet.add("getRecevieBizHongBaoRequest");
            hashSet.add("getH5PrepayRequest");
            hashSet.add("getH5TransactionRequest");
            hashSet.add("getWebPayCheckoutCounterRequst");
            hashSet.add("getWCPayRealnameVerify");
            hashSet.add("unbindBankCard");
            hashSet.add("idCardRealnameVerify");
            hashSet.add("openLuckyMoneyDetailView");
            hashSet.add("setWCPayPassword");
            hashSet.add(m9.NAME);
            hashSet.add(com.tencent.mm.plugin.appbrand.jsapi.bio.face.h.NAME);
            hashSet.add("scanLicence");
            hashSet.add(com.tencent.mm.plugin.appbrand.jsapi.fakenative.h.NAME);
            hashSet.add("getBrandWCPayRequest");
            hashSet.add(com.tencent.mm.plugin.appbrand.jsapi.pay.j1.NAME);
            hashSet.add("editAddress");
            hashSet.add("getLatestAddress");
            hashSet.add(com.tencent.mm.plugin.appbrand.jsapi.lbs.g0.NAME);
            hashSet.add(t4.NAME);
            hashSet.add("requireSoterBiometricAuthentication");
            hashSet.add(b6.NAME);
        }
        if (hashSet.contains(str6)) {
            StringBuilder sb7 = new StringBuilder();
            sb7.append(strA);
            sb7.append(",");
            sb7.append(strA2);
            sb7.append(",");
            if (str6 == null) {
                str6 = "";
            }
            sb7.append(str6);
            sb7.append(",");
            sb7.append(str3);
            sb7.append(",");
            sb7.append(zN12 ? "1" : "0");
            String string2 = sb7.toString();
            if (!z16) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(17048, string2);
                return;
            }
            sb7.append(",");
            sb7.append(str4);
            sb7.append(",");
            sb7.append(str5);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(18817, sb7.toString());
        }
    }
}

package pw3;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.plugin.scanner.ScanCodeSheetItemLogic;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.c2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.i1;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.net.URLEncoder;
import org.json.JSONException;
import org.json.JSONObject;
import v80.q2;
import v80.u1;
import v80.z1;
import w80.g2;
import w80.n2;

/* loaded from: classes4.dex */
public final class a0 {

    /* renamed from: a */
    public final Context f331361a;

    /* renamed from: b */
    public i1 f331362b;

    /* renamed from: c */
    public g2 f331363c;

    /* renamed from: d */
    public int f331364d;

    /* renamed from: e */
    public int f331365e;

    /* renamed from: f */
    public volatile String f331366f;

    /* renamed from: g */
    public int f331367g = 0;

    /* renamed from: h */
    public String f331368h;

    /* renamed from: i */
    public String f331369i;

    /* renamed from: j */
    public final nx3.n0 f331370j;

    /* renamed from: k */
    public final int f331371k;

    /* renamed from: l */
    public String f331372l;

    /* renamed from: m */
    public int f331373m;

    /* renamed from: n */
    public final String f331374n;

    /* renamed from: o */
    public final WeakReference f331375o;

    /* renamed from: p */
    public Bundle f331376p;

    public a0(Context context, nx3.n0 n0Var, int i16, Bundle bundle) {
        this.f331361a = context;
        this.f331370j = n0Var;
        this.f331371k = i16;
        if (c2.b(bundle, "qrInitBottomSheet", true)) {
            SnsMethodCalculate.markStartTimeMs("initScanCode", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
            if (this.f331363c != null) {
                SnsMethodCalculate.markEndTimeMs("initScanCode", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
            } else {
                this.f331362b = new i1(context, 1, false);
                ((q2) ((n2) bv4.n0.c(n2.class))).getClass();
                this.f331363c = new ScanCodeSheetItemLogic(context);
                i1 i1Var = this.f331362b;
                i1Var.O1 = true;
                i1Var.f198461i = new q(this);
                i1Var.p(new r(this));
                SnsMethodCalculate.markEndTimeMs("initScanCode", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
            }
        }
        this.f331376p = bundle;
        SnsMethodCalculate.markStartTimeMs("parseExtraParams", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
        try {
            String strK = c2.k(bundle, "qrExtInfo");
            boolean z16 = x8.f182599a;
            this.f331372l = strK == null ? "" : strK;
            this.f331373m = c2.f(bundle, "qrIsDirectJump", 0);
        } catch (Throwable unused) {
            m2.e("SnsAdQRHelper", "there is something wrong in parseExtraParams", null);
        }
        SnsMethodCalculate.markEndTimeMs("parseExtraParams", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
    }

    public static /* synthetic */ i1 a(a0 a0Var) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
        i1 i1Var = a0Var.f331362b;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
        return i1Var;
    }

    public static /* synthetic */ Context b(a0 a0Var) {
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
        Context context = a0Var.f331361a;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
        return context;
    }

    public static /* synthetic */ String c(a0 a0Var) {
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
        String str = a0Var.f331366f;
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
        return str;
    }

    public static /* synthetic */ int d(a0 a0Var) {
        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
        int i16 = a0Var.f331364d;
        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
        return i16;
    }

    public static /* synthetic */ nx3.n0 e(a0 a0Var) {
        SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
        nx3.n0 n0Var = a0Var.f331370j;
        SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
        return n0Var;
    }

    public static /* synthetic */ Bundle f(a0 a0Var) {
        SnsMethodCalculate.markStartTimeMs("access$700", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
        Bundle bundle = a0Var.f331376p;
        SnsMethodCalculate.markEndTimeMs("access$700", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
        return bundle;
    }

    public static JSONObject h(int i16, String str, String str2, int i17) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("buildExtData", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("qrResult", i16);
            boolean z16 = x8.f182599a;
            if (str2 == null) {
                str2 = "";
            }
            jSONObject.put("qrUrl", str2);
            jSONObject.put("qrResultUrlType", i17);
            jSONObject.put("qrResultUrl", str);
        } catch (Exception e16) {
            m2.e("SnsAdQRHelper", "buildExtDataForSearchJsapi exp: " + e16, null);
        }
        SnsMethodCalculate.markEndTimeMs("buildExtData", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
        return jSONObject;
    }

    public static void q(int i16, String str, String str2, String str3, int i17) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("reportScanResultForSearchJsapi", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
        SnsMethodCalculate.markStartTimeMs("buildCgiReportData", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("extInfo", h(i16, str, str2, i17));
            boolean z16 = x8.f182599a;
            if (str3 == null) {
                str3 = "";
            }
            jSONObject.put("uxinfo", str3);
            jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 1);
        } catch (Exception e16) {
            m2.e("SnsAdQRHelper", "buildCgiReportDataForSearchJsapi exp: " + e16, null);
        }
        String string = jSONObject.toString();
        m2.j("SnsAdQRHelper", "buildCgiReportDataForSearchJsapi ret: " + string, null);
        SnsMethodCalculate.markEndTimeMs("buildCgiReportData", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
        l0.a("search_ad_jsapi_qr_scan_result", string);
        SnsMethodCalculate.markEndTimeMs("reportScanResultForSearchJsapi", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
    }

    public String g(int i16, String str, boolean z16) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("buildCgiReportData", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
        JSONObject jSONObject = new JSONObject();
        try {
            nx3.n0 n0Var = this.f331370j;
            JSONObject jSONObjectI = i(i16, str, z16);
            String strO = n0Var.o();
            boolean z17 = x8.f182599a;
            if (strO == null) {
                strO = "";
            }
            String strK = n0Var.k();
            int iL = n0Var.l();
            long jE1 = x8.E1(n0Var.e());
            jSONObject.put("extInfo", jSONObjectI);
            jSONObject.put("uxinfo", strO);
            jSONObject.put("snsId", strK);
            jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, iL);
            jSONObject.put("canvasId", jE1);
            if (!TextUtils.isEmpty(n0Var.a())) {
                jSONObject.put("adExtInfo", n0Var.a());
            }
        } catch (Exception e16) {
            m2.e("SnsAdQRHelper", "buildCgiReportData exp:" + e16.toString(), null);
        }
        String string = jSONObject.toString();
        SnsMethodCalculate.markEndTimeMs("buildCgiReportData", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
        return string;
    }

    public JSONObject i(int i16, String str, boolean z16) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("buildExtData", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", i16);
            jSONObject.put("qrResult", z16 ? 0 : 1);
            jSONObject.put("qrUrl", this.f331369i);
            jSONObject.put("qrResultUrl", str);
            jSONObject.put("qrExtInfo", this.f331372l);
            jSONObject.put("directJump", this.f331373m);
            int i17 = this.f331367g;
            if (i17 != 0) {
                jSONObject.put("qrResultUrlType", i17);
            }
        } catch (Exception e16) {
            m2.e("SnsAdQRHelper", "buildKVData exp:" + e16.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("buildExtData", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
        return jSONObject;
    }

    public boolean j(int i16, String str) {
        SnsMethodCalculate.markStartTimeMs("isValidQRCode", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
        if (TextUtils.isEmpty(str)) {
            SnsMethodCalculate.markEndTimeMs("isValidQRCode", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
            return false;
        }
        ((z1) ((w80.c2) bv4.n0.c(w80.c2.class))).getClass();
        if (com.tencent.mm.plugin.scanner.y0.o(i16, str)) {
            this.f331367g = 2;
            SnsMethodCalculate.markEndTimeMs("isValidQRCode", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
            return true;
        }
        if (com.tencent.mm.plugin.scanner.y0.d(i16, str)) {
            this.f331367g = 3;
            SnsMethodCalculate.markEndTimeMs("isValidQRCode", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
            return true;
        }
        if (com.tencent.mm.plugin.scanner.y0.l(i16, str)) {
            this.f331367g = 4;
            SnsMethodCalculate.markEndTimeMs("isValidQRCode", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
            return true;
        }
        if (com.tencent.mm.plugin.scanner.y0.h(i16, str)) {
            this.f331367g = 5;
            SnsMethodCalculate.markEndTimeMs("isValidQRCode", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
            return true;
        }
        if (com.tencent.mm.plugin.scanner.y0.n(i16, str)) {
            this.f331367g = 1;
            SnsMethodCalculate.markEndTimeMs("isValidQRCode", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
            return true;
        }
        if (!com.tencent.mm.plugin.scanner.y0.i(i16, str, true)) {
            SnsMethodCalculate.markEndTimeMs("isValidQRCode", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
            return false;
        }
        this.f331367g = 6;
        SnsMethodCalculate.markEndTimeMs("isValidQRCode", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
        return true;
    }

    public boolean k(String str, String str2, z zVar) {
        SnsMethodCalculate.markStartTimeMs("onClickDirect", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
        this.f331368h = str;
        this.f331369i = str2;
        m2.j("SnsAdQRHelper", "onClickDirect, filePath=" + this.f331368h, null);
        if (TextUtils.isEmpty(this.f331368h)) {
            if (zVar != null) {
                zVar.a(str2, false, "imgPath is empty", this.f331376p);
            }
            m();
            SnsMethodCalculate.markEndTimeMs("onClickDirect", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((u1) ((w80.z1) bv4.n0.c(w80.z1.class))).getClass();
        gc5.r0.f237424h.b(this.f331361a, jCurrentTimeMillis, this.f331368h, new x(this, zVar, str2));
        SnsMethodCalculate.markEndTimeMs("onClickDirect", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
        return true;
    }

    public boolean l(String str, String str2, z zVar) {
        SnsMethodCalculate.markStartTimeMs("onLongClick", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
        this.f331368h = str;
        this.f331369i = str2;
        m2.j("SnsAdQRHelper", "onLongClick, filePath=" + this.f331368h, null);
        if (TextUtils.isEmpty(this.f331368h)) {
            if (zVar != null) {
                zVar.a(str2, false, "imgPath is empty", this.f331376p);
            }
            m();
            SnsMethodCalculate.markEndTimeMs("onLongClick", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((u1) ((w80.z1) bv4.n0.c(w80.z1.class))).getClass();
        gc5.r0.f237424h.b(this.f331361a, jCurrentTimeMillis, this.f331368h, new w(this, zVar, str2));
        SnsMethodCalculate.markEndTimeMs("onLongClick", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
        return true;
    }

    public void m() {
        SnsMethodCalculate.markStartTimeMs("reSet", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
        this.f331366f = "";
        this.f331364d = -1;
        this.f331368h = "";
        this.f331369i = "";
        this.f331365e = 0;
        this.f331367g = 0;
        this.f331376p = null;
        SnsMethodCalculate.markEndTimeMs("reSet", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
    }

    public void n(String str, boolean z16) throws UnsupportedEncodingException {
        SnsMethodCalculate.markStartTimeMs("reportImgLongClick", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
        int i16 = this.f331371k;
        int i17 = i16 != 1 ? i16 == 2 ? 6 : i16 == 3 ? 8 : 0 : 2;
        o(i(i17, str, z16).toString());
        l0.a(String.valueOf(17539), g(i17, str, z16));
        SnsMethodCalculate.markEndTimeMs("reportImgLongClick", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
    }

    public void o(String str) throws UnsupportedEncodingException {
        SnsMethodCalculate.markStartTimeMs("reportKV17539", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
        try {
            nx3.n0 n0Var = this.f331370j;
            String strK = n0Var.k();
            String strO = n0Var.o();
            boolean z16 = x8.f182599a;
            String str2 = "";
            if (strO == null) {
                strO = "";
            }
            String strC = n0Var.c();
            if (strC != null) {
                str2 = strC;
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(17539, strK, str2, strO, Integer.valueOf(n0Var.l()), URLEncoder.encode(str, rv.f32703b));
        } catch (Exception e16) {
            m2.e("SnsAdQRHelper", "reportKV17539 exp:" + e16.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("reportKV17539", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
    }

    public void p(String str, boolean z16) throws UnsupportedEncodingException {
        SnsMethodCalculate.markStartTimeMs("reportMenuItemClick", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
        int i16 = this.f331371k;
        int i17 = i16 != 1 ? i16 == 2 ? 7 : i16 == 3 ? 9 : 0 : 3;
        o(i(i17, str, z16).toString());
        l0.a(String.valueOf(17539), g(i17, str, z16));
        SnsMethodCalculate.markEndTimeMs("reportMenuItemClick", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
    }

    public a0(Context context, String str) {
        this.f331375o = new WeakReference(context);
        this.f331374n = str;
    }
}

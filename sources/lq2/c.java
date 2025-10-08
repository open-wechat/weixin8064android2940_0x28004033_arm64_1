package lq2;

import android.text.TextUtils;
import com.tencent.mm.autogen.mmdata.rpt.FaceDetectInterfaceCalledResultStruct;
import com.tencent.mm.autogen.mmdata.rpt.FaceFlashCommonReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.FaceFlashLogOpenStruct;
import com.tencent.mm.autogen.mmdata.rpt.FaceFlashLogPayStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public abstract class c {

    /* renamed from: a */
    public static FaceFlashLogOpenStruct f299279a = null;

    /* renamed from: b */
    public static long f299280b = 0;

    /* renamed from: c */
    public static FaceFlashLogPayStruct f299281c = null;

    /* renamed from: d */
    public static FaceDetectInterfaceCalledResultStruct f299282d = null;

    /* renamed from: e */
    public static JSONArray f299283e = null;

    /* renamed from: f */
    public static JSONArray f299284f = null;

    /* renamed from: g */
    public static String f299285g = "";

    public static void a(boolean z16) {
        m2.j("MicroMsg.FaceFlashManagerReport", "doReport14560 success:%s", Boolean.valueOf(z16));
        d().f53378h = z16 ? 1L : 0L;
        d().f53379i = System.currentTimeMillis() - d().f53374d;
        d().f53384n = System.currentTimeMillis();
        d().k();
        f299282d = null;
    }

    public static FaceFlashLogOpenStruct b() {
        if (f299279a == null) {
            FaceFlashLogOpenStruct faceFlashLogOpenStruct = new FaceFlashLogOpenStruct();
            f299279a = faceFlashLogOpenStruct;
            faceFlashLogOpenStruct.f53403p = f299280b;
            f299279a.C = oj.A() ? 2 : 1;
        }
        return f299279a;
    }

    public static FaceFlashLogPayStruct c() {
        if (f299281c == null) {
            f299281c = new FaceFlashLogPayStruct();
        }
        return f299281c;
    }

    public static FaceDetectInterfaceCalledResultStruct d() {
        if (f299282d == null) {
            f299282d = new FaceDetectInterfaceCalledResultStruct();
        }
        return f299282d;
    }

    public static void e(int i16, String str) {
        FaceFlashCommonReportStruct faceFlashCommonReportStruct = new FaceFlashCommonReportStruct();
        faceFlashCommonReportStruct.f53387d = 2;
        faceFlashCommonReportStruct.f53388e = 0;
        faceFlashCommonReportStruct.f53389f = i16;
        faceFlashCommonReportStruct.f53390g = faceFlashCommonReportStruct.b("ErrorMsg", str, true);
        faceFlashCommonReportStruct.k();
    }

    public static void f(int i16) {
        FaceFlashLogOpenStruct faceFlashLogOpenStructB = b();
        faceFlashLogOpenStructB.f53391d = i16;
        JSONArray jSONArray = f299284f;
        if (jSONArray != null) {
            faceFlashLogOpenStructB.f53401n = faceFlashLogOpenStructB.b("AndroidStateRecord", jSONArray.toString().replace(',', ';'), true);
        }
        JSONArray jSONArray2 = f299283e;
        if (jSONArray2 != null) {
            faceFlashLogOpenStructB.A = faceFlashLogOpenStructB.b("SdkStatusStr", jSONArray2.toString().replace(',', ';'), true);
        }
        faceFlashLogOpenStructB.f53400m = faceFlashLogOpenStructB.b("StateRecord", f299285g, true);
        if (!TextUtils.isEmpty(f299285g)) {
            try {
                if (f299285g.split("-").length > 0) {
                    faceFlashLogOpenStructB.f53393f = Integer.parseInt(r5[r5.length - 1]);
                }
            } catch (Exception unused) {
            }
        }
        f299280b = f299279a.f53403p;
        faceFlashLogOpenStructB.k();
        f299279a = null;
        f299285g = "";
        f299284f = null;
        f299283e = null;
    }

    public static void g(String str) {
        b().f53411x = System.currentTimeMillis();
        try {
            JSONObject jSONObject = new JSONObject(str);
            f(jSONObject.optInt("err_code", jSONObject.optInt(TPReportKeys.LiveExKeys.LIVE_EX_ERR_CODE, 0)));
        } catch (JSONException e16) {
            m2.n("MicroMsg.FaceFlashManagerError", e16, "parse face fail result error.%s", str);
        }
    }

    public static void h(int i16) {
        FaceFlashLogPayStruct faceFlashLogPayStructC = c();
        faceFlashLogPayStructC.f53414d = i16;
        JSONArray jSONArray = f299284f;
        if (jSONArray != null) {
            faceFlashLogPayStructC.f53425o = faceFlashLogPayStructC.b("AndroidStateRecord", jSONArray.toString().replace(',', ';'), true);
        }
        faceFlashLogPayStructC.f53424n = faceFlashLogPayStructC.b("StateRecord", f299285g, true);
        if (!TextUtils.isEmpty(f299285g)) {
            try {
                if (f299285g.split("-").length > 0) {
                    faceFlashLogPayStructC.f53416f = Integer.parseInt(r4[r4.length - 1]);
                }
            } catch (Exception unused) {
            }
        }
        faceFlashLogPayStructC.k();
        f299281c = null;
        f299285g = "";
        f299284f = null;
    }

    public static void i(int i16, int i17, String str) {
        FaceFlashCommonReportStruct faceFlashCommonReportStruct = new FaceFlashCommonReportStruct();
        faceFlashCommonReportStruct.f53387d = 1;
        faceFlashCommonReportStruct.f53388e = i16;
        faceFlashCommonReportStruct.f53389f = i17;
        faceFlashCommonReportStruct.f53390g = faceFlashCommonReportStruct.b("ErrorMsg", str, true);
        faceFlashCommonReportStruct.k();
    }

    public static void j(String str) {
        k(str, 0);
    }

    public static synchronized void k(String str, Object obj) {
        if (f299284f == null) {
            f299284f = new JSONArray();
        }
        m2.j("MicroMsg.FaceFlashManagerReport", "updateFaceFlashState key:%s value:%s", str, obj);
        if (f299284f.toString().length() <= 1000) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(str, obj);
            } catch (JSONException unused) {
            }
            f299284f.put(jSONObject);
        }
    }

    public static void l(String str) {
        JSONArray jSONArray = f299284f;
        if (jSONArray == null || !jSONArray.toString().contains(str)) {
            j(str);
        }
    }

    public static void m(int i16) {
        if (TextUtils.isEmpty(f299285g)) {
            f299285g += String.valueOf(i16);
            return;
        }
        f299285g += "-" + i16;
    }
}

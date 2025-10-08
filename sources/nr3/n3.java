package nr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.MMActivity;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class n3 {

    /* renamed from: a, reason: collision with root package name */
    public static final n3 f313769a = new n3();

    /* renamed from: b, reason: collision with root package name */
    public static final kotlinx.coroutines.q0 f313770b;

    static {
        int i16 = kotlinx.coroutines.q0.J0;
        f313770b = new m3(kotlinx.coroutines.p0.f293213d);
    }

    public static final void a(n3 n3Var, com.tencent.mm.ui.widget.dialog.r3 r3Var) {
        SnsMethodCalculate.markStartTimeMs("access$dismissDialog", "com.tencent.mm.plugin.sns.ad.helper.AdQrClickHelper");
        n3Var.getClass();
        SnsMethodCalculate.markStartTimeMs("dismissDialog", "com.tencent.mm.plugin.sns.ad.helper.AdQrClickHelper");
        if (r3Var != null) {
            try {
                if (r3Var.isShowing()) {
                    r3Var.dismiss();
                }
            } catch (Throwable unused) {
            }
        }
        SnsMethodCalculate.markEndTimeMs("dismissDialog", "com.tencent.mm.plugin.sns.ad.helper.AdQrClickHelper");
        SnsMethodCalculate.markEndTimeMs("access$dismissDialog", "com.tencent.mm.plugin.sns.ad.helper.AdQrClickHelper");
    }

    public static final void d(uq3.j1 j1Var, MMActivity activity, String str, String str2, String str3, int i16, String str4) {
        SnsMethodCalculate.markStartTimeMs("openQr", "com.tencent.mm.plugin.sns.ad.helper.AdQrClickHelper");
        kotlin.jvm.internal.o.g(activity, "activity");
        if (j1Var == null) {
            SnsMethodCalculate.markEndTimeMs("openQr", "com.tencent.mm.plugin.sns.ad.helper.AdQrClickHelper");
            return;
        }
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        kotlinx.coroutines.x0 x0VarB = us4.m.b(activity);
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        ((kotlinx.coroutines.b3) kotlinx.coroutines.l.d(x0VarB, kotlinx.coroutines.internal.b0.f293133a.plus(f313770b), null, new k3(j1Var, activity, h0Var, str, str3, str2, i16, str4, null), 2, null)).N(new l3(h0Var));
        SnsMethodCalculate.markEndTimeMs("openQr", "com.tencent.mm.plugin.sns.ad.helper.AdQrClickHelper");
    }

    public final JSONObject b(h3 reportInfo) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("buildExtData", "com.tencent.mm.plugin.sns.ad.helper.AdQrClickHelper");
        kotlin.jvm.internal.o.g(reportInfo, "reportInfo");
        JSONObject jSONObject = new JSONObject();
        try {
            SnsMethodCalculate.markStartTimeMs("getType", "com.tencent.mm.plugin.sns.ad.helper.AdQrClickHelper$AdQrReportInfo");
            SnsMethodCalculate.markEndTimeMs("getType", "com.tencent.mm.plugin.sns.ad.helper.AdQrClickHelper$AdQrReportInfo");
            jSONObject.put("type", reportInfo.f313664e);
            SnsMethodCalculate.markStartTimeMs("getQrResult", "com.tencent.mm.plugin.sns.ad.helper.AdQrClickHelper$AdQrReportInfo");
            SnsMethodCalculate.markEndTimeMs("getQrResult", "com.tencent.mm.plugin.sns.ad.helper.AdQrClickHelper$AdQrReportInfo");
            jSONObject.put("qrResult", reportInfo.f313665f);
            SnsMethodCalculate.markStartTimeMs("getQrUrl", "com.tencent.mm.plugin.sns.ad.helper.AdQrClickHelper$AdQrReportInfo");
            SnsMethodCalculate.markEndTimeMs("getQrUrl", "com.tencent.mm.plugin.sns.ad.helper.AdQrClickHelper$AdQrReportInfo");
            String str = reportInfo.f313666g;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            jSONObject.put("qrUrl", str);
            SnsMethodCalculate.markStartTimeMs("getQrResultUrl", "com.tencent.mm.plugin.sns.ad.helper.AdQrClickHelper$AdQrReportInfo");
            SnsMethodCalculate.markEndTimeMs("getQrResultUrl", "com.tencent.mm.plugin.sns.ad.helper.AdQrClickHelper$AdQrReportInfo");
            String str3 = reportInfo.f313667h;
            if (str3 == null) {
                str3 = "";
            }
            jSONObject.put("qrResultUrl", str3);
            SnsMethodCalculate.markStartTimeMs("getQrExtInfo", "com.tencent.mm.plugin.sns.ad.helper.AdQrClickHelper$AdQrReportInfo");
            SnsMethodCalculate.markEndTimeMs("getQrExtInfo", "com.tencent.mm.plugin.sns.ad.helper.AdQrClickHelper$AdQrReportInfo");
            String str4 = reportInfo.f313668i;
            if (str4 != null) {
                str2 = str4;
            }
            jSONObject.put("qrExtInfo", str2);
            SnsMethodCalculate.markStartTimeMs("getDirectJump", "com.tencent.mm.plugin.sns.ad.helper.AdQrClickHelper$AdQrReportInfo");
            SnsMethodCalculate.markEndTimeMs("getDirectJump", "com.tencent.mm.plugin.sns.ad.helper.AdQrClickHelper$AdQrReportInfo");
            jSONObject.put("directJump", 1);
            SnsMethodCalculate.markStartTimeMs("getQrResultUrlType", "com.tencent.mm.plugin.sns.ad.helper.AdQrClickHelper$AdQrReportInfo");
            SnsMethodCalculate.markEndTimeMs("getQrResultUrlType", "com.tencent.mm.plugin.sns.ad.helper.AdQrClickHelper$AdQrReportInfo");
            int i16 = reportInfo.f313669j;
            if (i16 != 0) {
                SnsMethodCalculate.markStartTimeMs("getQrResultUrlType", "com.tencent.mm.plugin.sns.ad.helper.AdQrClickHelper$AdQrReportInfo");
                SnsMethodCalculate.markEndTimeMs("getQrResultUrlType", "com.tencent.mm.plugin.sns.ad.helper.AdQrClickHelper$AdQrReportInfo");
                jSONObject.put("qrResultUrlType", i16);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("AdQrClickHelper", "buildKVData exp:" + e16, null);
        }
        SnsMethodCalculate.markEndTimeMs("buildExtData", "com.tencent.mm.plugin.sns.ad.helper.AdQrClickHelper");
        return jSONObject;
    }

    public final String c() {
        SnsMethodCalculate.markStartTimeMs("getTAG", "com.tencent.mm.plugin.sns.ad.helper.AdQrClickHelper");
        SnsMethodCalculate.markEndTimeMs("getTAG", "com.tencent.mm.plugin.sns.ad.helper.AdQrClickHelper");
        return "AdQrClickHelper";
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0166 A[Catch: Exception -> 0x016c, TRY_LEAVE, TryCatch #0 {Exception -> 0x016c, blocks: (B:36:0x0114, B:39:0x0122, B:43:0x012f, B:47:0x0160, B:49:0x0166), top: B:55:0x0114 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e(nr3.h3 r24) throws org.json.JSONException, java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instructions count: 406
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: nr3.n3.e(nr3.h3):void");
    }

    public final int f(int i16) {
        SnsMethodCalculate.markStartTimeMs("toScene", "com.tencent.mm.plugin.sns.ad.helper.AdQrClickHelper");
        int i17 = 2;
        if (i16 != 1 && i16 != 2) {
            i17 = 1;
        }
        SnsMethodCalculate.markEndTimeMs("toScene", "com.tencent.mm.plugin.sns.ad.helper.AdQrClickHelper");
        return i17;
    }
}

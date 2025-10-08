package qu3;

import android.content.Context;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes4.dex */
public abstract class x {
    public static final boolean a(Context context, uq3.o0 o0Var) {
        Object objM311constructorimpl;
        SnsMethodCalculate.markStartTimeMs("jumpLiteApp", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdJumpLiteAppHelper");
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.y(1612, 172);
        if (context != null && o0Var != null) {
            SnsMethodCalculate.markStartTimeMs("isValid", "com.tencent.mm.plugin.sns.ad.adxml.AdLiteAppInfo");
            String str = o0Var.f374996a;
            boolean z16 = !(str == null || str.length() == 0);
            SnsMethodCalculate.markEndTimeMs("isValid", "com.tencent.mm.plugin.sns.ad.adxml.AdLiteAppInfo");
            if (z16) {
                SnsMethodCalculate.markStartTimeMs("getAppId", "com.tencent.mm.plugin.sns.ad.adxml.AdLiteAppInfo");
                SnsMethodCalculate.markEndTimeMs("getAppId", "com.tencent.mm.plugin.sns.ad.adxml.AdLiteAppInfo");
                SnsMethodCalculate.markStartTimeMs("getPage", "com.tencent.mm.plugin.sns.ad.adxml.AdLiteAppInfo");
                SnsMethodCalculate.markEndTimeMs("getPage", "com.tencent.mm.plugin.sns.ad.adxml.AdLiteAppInfo");
                String str2 = o0Var.f374997b;
                SnsMethodCalculate.markStartTimeMs("getQuery", "com.tencent.mm.plugin.sns.ad.adxml.AdLiteAppInfo");
                SnsMethodCalculate.markEndTimeMs("getQuery", "com.tencent.mm.plugin.sns.ad.adxml.AdLiteAppInfo");
                String str3 = o0Var.f374998c;
                SnsMethodCalculate.markStartTimeMs("getMinVersion", "com.tencent.mm.plugin.sns.ad.adxml.AdLiteAppInfo");
                SnsMethodCalculate.markEndTimeMs("getMinVersion", "com.tencent.mm.plugin.sns.ad.adxml.AdLiteAppInfo");
                String str4 = o0Var.f374999d;
                SnsMethodCalculate.markStartTimeMs("jumpLiteApp", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdJumpLiteAppHelper");
                if (str == null || str.length() == 0) {
                    g0Var.y(1612, e41.t.CTRL_INDEX);
                    SnsMethodCalculate.markEndTimeMs("jumpLiteApp", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdJumpLiteAppHelper");
                } else {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        oh5.f0 f0Var = null;
                        m2.j("AdJumpLiteAppHelper", "openLiteApp() called with: appId = " + str + ", page = " + str2 + ", query = " + str3 + ", minVersion= " + str4, null);
                        i40.g0 g0Var2 = (i40.g0) bv4.n0.c(i40.g0.class);
                        if (g0Var2 != null) {
                            i40.d0 d0Var = new i40.d0();
                            d0Var.f266620a = str;
                            if (str2 == null) {
                                str2 = "";
                            }
                            d0Var.f266621b = str2;
                            if (str3 == null) {
                                str3 = "";
                            }
                            d0Var.f266622c = str3;
                            if (str4 == null) {
                                str4 = "";
                            }
                            d0Var.f266625f = str4;
                            ((com.tencent.mm.feature.lite.i) g0Var2).de(context, d0Var, new w());
                            f0Var = oh5.f0.f319900a;
                        }
                        objM311constructorimpl = Result.m311constructorimpl(f0Var);
                    } catch (Throwable th6) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
                    }
                    if (Result.m317isFailureimpl(objM311constructorimpl)) {
                        pw3.p.c("catching_tag", Result.m314exceptionOrNullimpl(objM311constructorimpl));
                    }
                    Result.m317isFailureimpl(objM311constructorimpl);
                    SnsMethodCalculate.markEndTimeMs("jumpLiteApp", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdJumpLiteAppHelper");
                }
                SnsMethodCalculate.markEndTimeMs("jumpLiteApp", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdJumpLiteAppHelper");
                return true;
            }
        }
        g0Var.y(1612, e41.t.CTRL_INDEX);
        SnsMethodCalculate.markEndTimeMs("jumpLiteApp", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdJumpLiteAppHelper");
        return false;
    }
}

package qu3;

import android.app.Activity;
import com.tencent.mm.modelsns.SnsAdClick;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI;
import com.tencent.mm.plugin.sns.ui.SnsTimeLineUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public abstract class p0 {
    public static boolean a(boolean z16, int i16) {
        SnsMethodCalculate.markStartTimeMs("checkAdTagClickable", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdTagClickableHelper");
        if (!z16) {
            SnsMethodCalculate.markEndTimeMs("checkAdTagClickable", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdTagClickableHelper");
            return false;
        }
        boolean z17 = i16 == 2 || i16 == 3 || i16 == 4 || i16 == 5 || i16 == 9 || i16 == 19 || i16 == 45;
        SnsMethodCalculate.markEndTimeMs("checkAdTagClickable", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdTagClickableHelper");
        return z17;
    }

    public static void b(int i16, SnsInfo snsInfo, int i17, mt3.a1 a1Var) {
        SnsMethodCalculate.markStartTimeMs("doAdTagReport", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdTagClickableHelper");
        SnsAdClick snsAdClick = new SnsAdClick(i16, i16 == 0 ? 1 : 2, snsInfo.field_snsId, i17, 45);
        pw3.l0.e(snsAdClick, a1Var, snsInfo, i17);
        pw3.x0.x0(snsAdClick);
        SnsMethodCalculate.markEndTimeMs("doAdTagReport", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdTagClickableHelper");
    }

    public static void c(Activity activity, int i16, SnsInfo snsInfo, int i17) {
        mt3.a1 a1VarT7;
        SnsMethodCalculate.markStartTimeMs("doAdTagReport", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdTagClickableHelper");
        SnsMethodCalculate.markStartTimeMs("getSnsAdStatistic", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdTagClickableHelper");
        mt3.a1 a1Var = null;
        try {
        } catch (Throwable th6) {
            m2.e("AdTagClickableHelper", th6.toString(), null);
        }
        if (!(activity instanceof SnsTimeLineUI)) {
            if (activity instanceof SnsCommentDetailUI) {
                SnsCommentDetailUI snsCommentDetailUI = (SnsCommentDetailUI) activity;
                snsCommentDetailUI.getClass();
                SnsMethodCalculate.markStartTimeMs("getSnsAdStatistic", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
                a1VarT7 = snsCommentDetailUI.f157133p0;
                SnsMethodCalculate.markEndTimeMs("getSnsAdStatistic", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            }
            SnsMethodCalculate.markEndTimeMs("getSnsAdStatistic", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdTagClickableHelper");
            b(i16, snsInfo, i17, a1Var);
            SnsMethodCalculate.markEndTimeMs("doAdTagReport", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdTagClickableHelper");
        }
        a1VarT7 = ((SnsTimeLineUI) activity).t7();
        a1Var = a1VarT7;
        SnsMethodCalculate.markEndTimeMs("getSnsAdStatistic", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdTagClickableHelper");
        b(i16, snsInfo, i17, a1Var);
        SnsMethodCalculate.markEndTimeMs("doAdTagReport", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdTagClickableHelper");
    }
}

package bv3;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public abstract class v0 {
    public static final void a(Context context, View view, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("scaleWithText", "com.tencent.mm.plugin.sns.ad.utils.SnsAdViewUtils");
        if (context == null) {
            SnsMethodCalculate.markEndTimeMs("scaleWithText", "com.tencent.mm.plugin.sns.ad.utils.SnsAdViewUtils");
            return;
        }
        if (view == null) {
            SnsMethodCalculate.markEndTimeMs("scaleWithText", "com.tencent.mm.plugin.sns.ad.utils.SnsAdViewUtils");
            return;
        }
        if (view.getLayoutParams() == null) {
            SnsMethodCalculate.markEndTimeMs("scaleWithText", "com.tencent.mm.plugin.sns.ad.utils.SnsAdViewUtils");
            return;
        }
        float fB = is4.a.b(context, i16) * is4.a.q(context);
        float fB2 = is4.a.b(context, i17) * is4.a.q(context);
        view.getLayoutParams().width = (int) fB;
        view.getLayoutParams().height = (int) fB2;
        SnsMethodCalculate.markEndTimeMs("scaleWithText", "com.tencent.mm.plugin.sns.ad.utils.SnsAdViewUtils");
    }
}

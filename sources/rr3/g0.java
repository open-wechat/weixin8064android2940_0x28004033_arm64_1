package rr3;

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ o0 f348779d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(o0 o0Var) {
        super(0);
        this.f348779d = o0Var;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.TimelineRandomPickLayoutCtrl$checkPlayAllDonePagAnim$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.TimelineRandomPickLayoutCtrl$checkPlayAllDonePagAnim$1");
        m2.j("TimelineRandomPickLayoutCtrl", "checkPlayAllDonePagAnim, delay", null);
        SnsMethodCalculate.markStartTimeMs("access$getMPagContainer$p", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.TimelineRandomPickLayoutCtrl");
        o0 o0Var = this.f348779d;
        FrameLayout frameLayout = o0Var.f348807i;
        SnsMethodCalculate.markEndTimeMs("access$getMPagContainer$p", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.TimelineRandomPickLayoutCtrl");
        if (frameLayout != null && frameLayout.isAttachedToWindow()) {
            SnsMethodCalculate.markStartTimeMs("getMContext", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.TimelineRandomPickLayoutCtrl");
            SnsMethodCalculate.markEndTimeMs("getMContext", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.TimelineRandomPickLayoutCtrl");
            Context context = o0Var.f348799a;
            Activity activity = context instanceof Activity ? (Activity) context : null;
            if (!(activity != null && activity.isFinishing())) {
                m2.j("TimelineRandomPickLayoutCtrl", "checkPlayAllDonePagAnim, delay start", null);
                SnsMethodCalculate.markStartTimeMs("access$doPlayAllDonePagAnim", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.TimelineRandomPickLayoutCtrl");
                o0Var.c();
                SnsMethodCalculate.markEndTimeMs("access$doPlayAllDonePagAnim", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.TimelineRandomPickLayoutCtrl");
            }
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.TimelineRandomPickLayoutCtrl$checkPlayAllDonePagAnim$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.TimelineRandomPickLayoutCtrl$checkPlayAllDonePagAnim$1");
        return f0Var;
    }
}

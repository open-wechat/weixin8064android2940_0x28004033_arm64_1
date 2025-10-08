package rv3;

import com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.MMPAGView;

/* loaded from: classes4.dex */
public final class w1 implements s65.v1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsAdInteractionTagView f350219d;

    public w1(SnsAdInteractionTagView snsAdInteractionTagView) {
        this.f350219d = snsAdInteractionTagView;
    }

    @Override // s65.v1
    public void a(MMPAGView mMPAGView) {
        SnsMethodCalculate.markStartTimeMs("onAnimationCancel", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView$mPAGViewListener$1");
        SnsMethodCalculate.markEndTimeMs("onAnimationCancel", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView$mPAGViewListener$1");
    }

    @Override // s65.v1
    public void b(MMPAGView mMPAGView) {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView$mPAGViewListener$1");
        if (mMPAGView != null) {
            int i16 = SnsAdInteractionTagView.A;
            SnsMethodCalculate.markStartTimeMs("access$getMPAGFlushListener$p", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView");
            v1 v1Var = this.f350219d.f153832x;
            SnsMethodCalculate.markEndTimeMs("access$getMPAGFlushListener$p", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView");
            mMPAGView.b(v1Var);
        }
        m2.j("SnsAdInteractionTagView", "PAG onAnimationStart", null);
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView$mPAGViewListener$1");
    }

    @Override // s65.v1
    public void c(MMPAGView mMPAGView) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView$mPAGViewListener$1");
        m2.j("SnsAdInteractionTagView", "PAG onAnimationEnd", null);
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView$mPAGViewListener$1");
    }

    @Override // s65.v1
    public void e(MMPAGView mMPAGView) {
        SnsMethodCalculate.markStartTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView$mPAGViewListener$1");
        SnsMethodCalculate.markEndTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView$mPAGViewListener$1");
    }
}

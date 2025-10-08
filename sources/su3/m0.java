package su3;

import android.widget.FrameLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.MMPAGView;
import s65.v1;

/* loaded from: classes4.dex */
public final class m0 implements v1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s0 f359117d;

    public m0(s0 s0Var) {
        this.f359117d = s0Var;
    }

    @Override // s65.v1
    public void a(MMPAGView mMPAGView) {
        SnsMethodCalculate.markStartTimeMs("onAnimationCancel", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl$mPagViewListener$1");
        SnsMethodCalculate.markEndTimeMs("onAnimationCancel", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl$mPagViewListener$1");
    }

    @Override // s65.v1
    public void b(MMPAGView mMPAGView) {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl$mPagViewListener$1");
        if (mMPAGView != null) {
            SnsMethodCalculate.markStartTimeMs("access$getMPagFlushListener$p", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl");
            l0 l0Var = this.f359117d.C;
            SnsMethodCalculate.markEndTimeMs("access$getMPagFlushListener$p", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl");
            mMPAGView.b(l0Var);
        }
        m2.j("SlideFullCardBreakFrameUICtrl", "PAG onAnimationStart", null);
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl$mPagViewListener$1");
    }

    @Override // s65.v1
    public void c(MMPAGView mMPAGView) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl$mPagViewListener$1");
        m2.j("SlideFullCardBreakFrameUICtrl", "PAG onAnimationEnd", null);
        s0 s0Var = this.f359117d;
        s0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("setMPagPlayFinish", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl");
        s0Var.f359154w = true;
        SnsMethodCalculate.markEndTimeMs("setMPagPlayFinish", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl");
        FrameLayout frameLayoutE = s0.e(s0Var);
        if (frameLayoutE != null) {
            frameLayoutE.setVisibility(8);
        }
        t tVarC = s0.c(s0Var);
        if (tVarC != null) {
            tVarC.y(1.0f);
        }
        t tVarC2 = s0.c(s0Var);
        if (tVarC2 != null) {
            tVarC2.n(0);
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl$mPagViewListener$1");
    }

    @Override // s65.v1
    public void e(MMPAGView mMPAGView) {
        SnsMethodCalculate.markStartTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl$mPagViewListener$1");
        SnsMethodCalculate.markEndTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl$mPagViewListener$1");
    }
}

package wu3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.view.MMPAGView;
import s65.v1;

/* loaded from: classes4.dex */
public final class m0 implements v1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s0 f417457d;

    public m0(s0 s0Var) {
        this.f417457d = s0Var;
    }

    @Override // s65.v1
    public void d(MMPAGView mMPAGView) {
        SnsMethodCalculate.markStartTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic$addThemePagView$pagView$1$1");
        double progress = mMPAGView != null ? mMPAGView.getProgress() : 0.0d;
        SnsMethodCalculate.markStartTimeMs("access$setMThemePagPlayProgress$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic");
        this.f417457d.f417487k = progress;
        SnsMethodCalculate.markEndTimeMs("access$setMThemePagPlayProgress$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic");
        SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookPagAnimLogic$addThemePagView$pagView$1$1");
    }
}

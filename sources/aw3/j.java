package aw3;

import android.animation.Animator;
import com.tencent.mm.plugin.sns.ad.widget.twistad.GLTwistRoateCardsView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes4.dex */
public class j extends cv3.f {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ GLTwistRoateCardsView f10175e;

    public j(GLTwistRoateCardsView gLTwistRoateCardsView) {
        this.f10175e = gLTwistRoateCardsView;
    }

    @Override // cv3.f, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.widget.twistad.GLTwistRoateCardsView$3");
        int i16 = GLTwistRoateCardsView.K;
        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ad.widget.twistad.GLTwistRoateCardsView");
        GLTwistRoateCardsView gLTwistRoateCardsView = this.f10175e;
        gLTwistRoateCardsView.getClass();
        SnsMethodCalculate.markStartTimeMs("onRoateEnd", "com.tencent.mm.plugin.sns.ad.widget.twistad.GLTwistRoateCardsView");
        x3.h(new l(gLTwistRoateCardsView));
        gLTwistRoateCardsView.postDelayed(new n(gLTwistRoateCardsView), 20L);
        SnsMethodCalculate.markEndTimeMs("onRoateEnd", "com.tencent.mm.plugin.sns.ad.widget.twistad.GLTwistRoateCardsView");
        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ad.widget.twistad.GLTwistRoateCardsView");
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.widget.twistad.GLTwistRoateCardsView$3");
    }
}

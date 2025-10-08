package aw3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.tencent.mm.plugin.sns.ad.widget.twistad.GLTwistRoateCardsView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes4.dex */
public class p extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ GLTwistRoateCardsView f10181d;

    public p(GLTwistRoateCardsView gLTwistRoateCardsView) {
        this.f10181d = gLTwistRoateCardsView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.widget.twistad.GLTwistRoateCardsView$7");
        if (GLTwistRoateCardsView.h(this.f10181d) != null) {
            x3.i(new o(this), 800L);
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.widget.twistad.GLTwistRoateCardsView$7");
    }
}

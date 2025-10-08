package aw3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.HashMap;

/* loaded from: classes4.dex */
public class a0 extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ TwistRoateCardsView f10163d;

    public a0(TwistRoateCardsView twistRoateCardsView) {
        this.f10163d = twistRoateCardsView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView$3");
        HashMap map = TwistRoateCardsView.f154163y;
        SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView");
        TwistRoateCardsView twistRoateCardsView = this.f10163d;
        twistRoateCardsView.getClass();
        SnsMethodCalculate.markStartTimeMs("onRoateEnd", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView");
        f0 f0Var = twistRoateCardsView.f154181x;
        if (f0Var != null) {
            f0Var.b();
        }
        twistRoateCardsView.postDelayed(new c0(twistRoateCardsView), 20L);
        SnsMethodCalculate.markEndTimeMs("onRoateEnd", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView");
        SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView");
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView$3");
    }
}

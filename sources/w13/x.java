package w13;

import android.animation.Animator;
import com.tencent.mm.plugin.luckymoney.f2f.ui.LuckyMoneyF2FReceiveUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class x implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ LuckyMoneyF2FReceiveUI f388400d;

    public x(LuckyMoneyF2FReceiveUI luckyMoneyF2FReceiveUI) {
        this.f388400d = luckyMoneyF2FReceiveUI;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        m2.j("LuckyMoneyF2FReceiveUI", "packet top in animator end", null);
        this.f388400d.f136446x.start();
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
    }
}

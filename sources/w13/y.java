package w13;

import android.animation.Animator;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.luckymoney.f2f.ui.LuckyMoneyF2FReceiveUI;
import com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBeforeDetailUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class y implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ LuckyMoneyF2FReceiveUI f388401d;

    public y(LuckyMoneyF2FReceiveUI luckyMoneyF2FReceiveUI) {
        this.f388401d = luckyMoneyF2FReceiveUI;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        m2.j("LuckyMoneyF2FReceiveUI", "packet exit animator end", null);
        LuckyMoneyF2FReceiveUI luckyMoneyF2FReceiveUI = this.f388401d;
        Intent intent = luckyMoneyF2FReceiveUI.f136447y;
        if (intent != null) {
            luckyMoneyF2FReceiveUI.startActivity(LuckyMoneyBeforeDetailUI.class, intent);
        }
        luckyMoneyF2FReceiveUI.setResult(-1, null);
        luckyMoneyF2FReceiveUI.finish();
        if (luckyMoneyF2FReceiveUI.f136447y != null) {
            luckyMoneyF2FReceiveUI.overridePendingTransition(R.anim.d1, R.anim.d6);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
    }
}

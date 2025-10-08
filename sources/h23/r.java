package h23;

import android.animation.Animator;
import android.animation.ValueAnimator;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public final class r implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ ValueAnimator f258511d;

    /* renamed from: e */
    public final /* synthetic */ List f258512e;

    /* renamed from: f */
    public final /* synthetic */ s f258513f;

    public r(ValueAnimator valueAnimator, List list, s sVar) {
        this.f258511d = valueAnimator;
        this.f258512e = list;
        this.f258513f = sVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f258511d.hashCode());
        sb6.append(" stopAll doOnEnd size:");
        List list = this.f258512e;
        sb6.append(list.size());
        m2.j("MicroMsg.WalletTextAnimator", sb6.toString(), null);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            this.f258513f.b((k) it.next());
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
    }
}

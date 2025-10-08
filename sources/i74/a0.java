package i74;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class a0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f268076d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f268077e;

    public a0(c0 c0Var, View view) {
        this.f268076d = c0Var;
        this.f268077e = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m2.j("MicroMsg.TingAudioPush.TipsManager", "show banner!!", null);
        View view = this.f268077e;
        int measuredHeight = view.getMeasuredHeight();
        c0 c0Var = this.f268076d;
        c0Var.f268086f = measuredHeight;
        Animator animator = c0Var.f268083c;
        if (animator != null) {
            animator.cancel();
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(-c0Var.f268086f, 0);
        View view2 = c0Var.f268082b;
        if (view2 != null) {
            valueAnimatorOfInt.addUpdateListener(new y(view2, c0Var));
        }
        valueAnimatorOfInt.addListener(new z(view, c0Var));
        valueAnimatorOfInt.setDuration(200L);
        valueAnimatorOfInt.start();
        c0Var.f268083c = valueAnimatorOfInt;
    }
}

package a55;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import com.tencent.mm.ui.kk;

/* loaded from: classes3.dex */
public final class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f1319d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f1320e;

    public l(n nVar, View view) {
        this.f1319d = nVar;
        this.f1320e = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kk.c("PushBanner", "show banner!!", new Object[0]);
        View view = this.f1320e;
        int measuredHeight = view.getMeasuredHeight();
        n nVar = this.f1319d;
        nVar.f1327f = measuredHeight;
        Animator animator = nVar.f1330i;
        if (animator != null) {
            animator.cancel();
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(-nVar.f1327f, 0);
        View view2 = nVar.f1323b;
        if (view2 != null) {
            valueAnimatorOfInt.addUpdateListener(new j(view2, nVar));
        }
        valueAnimatorOfInt.addListener(new k(view, nVar));
        valueAnimatorOfInt.setDuration(200L);
        valueAnimatorOfInt.start();
        nVar.f1330i = valueAnimatorOfInt;
    }
}

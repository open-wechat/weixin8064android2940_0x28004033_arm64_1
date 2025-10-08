package t42;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class y2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ z2 f361383d;

    /* renamed from: e */
    public final /* synthetic */ int f361384e;

    public y2(z2 z2Var, int i16) {
        this.f361383d = z2Var;
        this.f361384e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorTranslationY;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        ViewPropertyAnimator viewPropertyAnimatorTranslationY2;
        ViewPropertyAnimator duration2;
        ViewPropertyAnimator viewPropertyAnimatorAnimate3;
        ViewPropertyAnimator viewPropertyAnimatorTranslationY3;
        ViewPropertyAnimator duration3;
        ViewPropertyAnimator listener;
        float f16 = this.f361384e;
        z2 z2Var = this.f361383d;
        c75.s0 s0Var = z2Var.f12659h;
        View viewN = s0Var != null ? s0Var.n(R.id.ee3) : null;
        c75.s0 s0Var2 = z2Var.f12659h;
        View viewN2 = s0Var2 != null ? s0Var2.n(R.id.g1y) : null;
        StringBuilder sb6 = new StringBuilder("height=");
        sb6.append(f16);
        sb6.append(", before 1=");
        ViewGroup viewGroup = z2Var.f361396w;
        sb6.append(viewGroup != null ? Float.valueOf(viewGroup.getTranslationY()) : null);
        sb6.append(" 2=");
        sb6.append(viewN != null ? Float.valueOf(viewN.getTranslationY()) : null);
        sb6.append(" 3=");
        sb6.append(viewN2 != null ? Float.valueOf(viewN2.getTranslationY()) : null);
        com.tencent.mm.sdk.platformtools.m2.j(z2Var.f361395v, sb6.toString(), null);
        ViewGroup viewGroup2 = z2Var.f361396w;
        if (viewGroup2 != null && (viewPropertyAnimatorAnimate3 = viewGroup2.animate()) != null && (viewPropertyAnimatorTranslationY3 = viewPropertyAnimatorAnimate3.translationY(f16)) != null && (duration3 = viewPropertyAnimatorTranslationY3.setDuration(300L)) != null && (listener = duration3.setListener(new w2(z2Var, f16, viewN, viewN2))) != null) {
            listener.start();
        }
        if (viewN != null && (viewPropertyAnimatorAnimate2 = viewN.animate()) != null && (viewPropertyAnimatorTranslationY2 = viewPropertyAnimatorAnimate2.translationY(f16)) != null && (duration2 = viewPropertyAnimatorTranslationY2.setDuration(300L)) != null) {
            duration2.start();
        }
        if (viewN2 == null || (viewPropertyAnimatorAnimate = viewN2.animate()) == null || (viewPropertyAnimatorTranslationY = viewPropertyAnimatorAnimate.translationY(f16)) == null || (duration = viewPropertyAnimatorTranslationY.setDuration(300L)) == null) {
            return;
        }
        duration.start();
    }
}

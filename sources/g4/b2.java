package g4;

import android.animation.ValueAnimator;
import android.view.View;
import java.lang.ref.WeakReference;

/* loaded from: classes12.dex */
public final class b2 {

    /* renamed from: a */
    public final WeakReference f235874a;

    public b2(View view) {
        this.f235874a = new WeakReference(view);
    }

    public b2 a(float f16) {
        View view = (View) this.f235874a.get();
        if (view != null) {
            view.animate().alpha(f16);
        }
        return this;
    }

    public void b() {
        View view = (View) this.f235874a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    public b2 c(long j16) {
        View view = (View) this.f235874a.get();
        if (view != null) {
            view.animate().setDuration(j16);
        }
        return this;
    }

    public b2 d(e2 e2Var) {
        View view = (View) this.f235874a.get();
        if (view != null) {
            if (e2Var != null) {
                view.animate().setListener(new c2(this, e2Var, view));
            } else {
                view.animate().setListener(null);
            }
        }
        return this;
    }

    public b2 e(final g2 g2Var) {
        final View view = (View) this.f235874a.get();
        if (view != null) {
            d2.a(view.animate(), g2Var != null ? new ValueAnimator.AnimatorUpdateListener() { // from class: g4.b2$$a
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    g2Var.a(view);
                }
            } : null);
        }
        return this;
    }

    public void f() {
        View view = (View) this.f235874a.get();
        if (view != null) {
            view.animate().start();
        }
    }

    public b2 g(float f16) {
        View view = (View) this.f235874a.get();
        if (view != null) {
            view.animate().translationY(f16);
        }
        return this;
    }
}

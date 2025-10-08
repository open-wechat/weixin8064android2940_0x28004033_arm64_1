package gw4;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.Interpolator;
import java.lang.ref.WeakReference;

/* loaded from: classes9.dex */
public class j extends b {

    /* renamed from: g, reason: collision with root package name */
    public final WeakReference f256665g;

    /* renamed from: h, reason: collision with root package name */
    public Animator.AnimatorListener f256666h;

    /* renamed from: i, reason: collision with root package name */
    public Interpolator f256667i;

    public j(View view) {
        this.f256665g = new WeakReference(view.animate());
    }

    @Override // gw4.b
    public b a(float f16) {
        ViewPropertyAnimator viewPropertyAnimator = (ViewPropertyAnimator) this.f256665g.get();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.alpha(f16);
        }
        return this;
    }

    @Override // gw4.b
    public b c(float f16) {
        ViewPropertyAnimator viewPropertyAnimator = (ViewPropertyAnimator) this.f256665g.get();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.rotation(f16);
        }
        return this;
    }

    @Override // gw4.b
    public b d(float f16) {
        ViewPropertyAnimator viewPropertyAnimator = (ViewPropertyAnimator) this.f256665g.get();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.scaleX(f16);
        }
        return this;
    }

    @Override // gw4.b
    public b e(float f16) {
        ViewPropertyAnimator viewPropertyAnimator = (ViewPropertyAnimator) this.f256665g.get();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.scaleY(f16);
        }
        return this;
    }

    @Override // gw4.b
    public b f(long j16) {
        ViewPropertyAnimator viewPropertyAnimator = (ViewPropertyAnimator) this.f256665g.get();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.setDuration(j16);
        }
        return this;
    }

    @Override // gw4.b
    public b g(Interpolator interpolator) {
        ViewPropertyAnimator viewPropertyAnimator = (ViewPropertyAnimator) this.f256665g.get();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.setInterpolator(interpolator);
            this.f256667i = interpolator;
        }
        return this;
    }

    @Override // gw4.b
    public b h(Animator.AnimatorListener animatorListener) {
        if (((ViewPropertyAnimator) this.f256665g.get()) != null) {
            this.f256666h = animatorListener;
        }
        return this;
    }

    @Override // gw4.b
    public b i(long j16) {
        ViewPropertyAnimator viewPropertyAnimator = (ViewPropertyAnimator) this.f256665g.get();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.setStartDelay(j16);
        }
        return this;
    }

    @Override // gw4.b
    public void k() {
        System.currentTimeMillis();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f);
        WeakReference weakReference = this.f256665g;
        ViewPropertyAnimator viewPropertyAnimator = (ViewPropertyAnimator) weakReference.get();
        Runnable runnable = this.f256640c;
        if (runnable != null) {
            this.f256638a.put(valueAnimatorOfFloat, runnable);
            this.f256640c = null;
        }
        Runnable runnable2 = this.f256641d;
        if (runnable2 != null) {
            this.f256639b.put(valueAnimatorOfFloat, runnable2);
            this.f256641d = null;
        }
        viewPropertyAnimator.setListener(new h(this, valueAnimatorOfFloat));
        if (this.f256642e != null) {
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            ViewPropertyAnimator viewPropertyAnimator2 = (ViewPropertyAnimator) weakReference.get();
            valueAnimatorOfFloat2.setDuration(viewPropertyAnimator2 != null ? viewPropertyAnimator2.getDuration() : -1L);
            Interpolator interpolator = this.f256667i;
            if (interpolator != null) {
                valueAnimatorOfFloat2.setInterpolator(interpolator);
            }
            valueAnimatorOfFloat2.setStartDelay(viewPropertyAnimator.getStartDelay());
            valueAnimatorOfFloat2.addUpdateListener(new i(this));
            valueAnimatorOfFloat2.start();
        }
        viewPropertyAnimator.start();
    }

    @Override // gw4.b
    public b l(float f16) {
        ViewPropertyAnimator viewPropertyAnimator = (ViewPropertyAnimator) this.f256665g.get();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.translationX(f16);
        }
        return this;
    }

    @Override // gw4.b
    public b m(float f16) {
        ViewPropertyAnimator viewPropertyAnimator = (ViewPropertyAnimator) this.f256665g.get();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.translationY(f16);
        }
        return this;
    }

    @Override // gw4.b
    public b n(Runnable runnable) {
        ViewPropertyAnimator viewPropertyAnimator = (ViewPropertyAnimator) this.f256665g.get();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.withEndAction(runnable);
        }
        return this;
    }

    @Override // gw4.b
    public b o(Runnable runnable) {
        ViewPropertyAnimator viewPropertyAnimator = (ViewPropertyAnimator) this.f256665g.get();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.withStartAction(runnable);
        }
        return this;
    }
}

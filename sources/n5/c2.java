package n5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import androidx.transition.Transition;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes11.dex */
public class c2 extends AnimatorListenerAdapter implements b1 {

    /* renamed from: d */
    public final View f308754d;

    /* renamed from: e */
    public final int f308755e;

    /* renamed from: f */
    public final ViewGroup f308756f;

    /* renamed from: g */
    public final boolean f308757g;

    /* renamed from: h */
    public boolean f308758h;

    /* renamed from: i */
    public boolean f308759i = false;

    public c2(View view, int i16, boolean z16) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        this.f308754d = view;
        this.f308755e = i16;
        this.f308756f = (ViewGroup) view.getParent();
        this.f308757g = z16;
        e(true);
    }

    @Override // n5.b1
    public void a(Transition transition) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        e(true);
    }

    @Override // n5.b1
    public void b(Transition transition) {
    }

    @Override // n5.b1
    public void c(Transition transition) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        e(false);
    }

    @Override // n5.b1
    public void d(Transition transition) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (!this.f308759i) {
            w1.d(this.f308754d, this.f308755e);
            ViewGroup viewGroup = this.f308756f;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
        e(false);
        transition.D(this);
    }

    public final void e(boolean z16) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        ViewGroup viewGroup;
        if (!this.f308757g || this.f308758h == z16 || (viewGroup = this.f308756f) == null) {
            return;
        }
        this.f308758h = z16;
        s1.a(viewGroup, z16);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        this.f308759i = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (!this.f308759i) {
            w1.d(this.f308754d, this.f308755e);
            ViewGroup viewGroup = this.f308756f;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
        e(false);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public void onAnimationPause(Animator animator) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (this.f308759i) {
            return;
        }
        w1.d(this.f308754d, this.f308755e);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public void onAnimationResume(Animator animator) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (this.f308759i) {
            return;
        }
        w1.d(this.f308754d, 0);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
    }
}

package n5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public class o1 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final View f308825d;

    /* renamed from: e, reason: collision with root package name */
    public final View f308826e;

    /* renamed from: f, reason: collision with root package name */
    public final int f308827f;

    /* renamed from: g, reason: collision with root package name */
    public final int f308828g;

    /* renamed from: h, reason: collision with root package name */
    public int[] f308829h;

    /* renamed from: i, reason: collision with root package name */
    public float f308830i;

    /* renamed from: m, reason: collision with root package name */
    public float f308831m;

    /* renamed from: n, reason: collision with root package name */
    public final float f308832n;

    /* renamed from: o, reason: collision with root package name */
    public final float f308833o;

    public o1(View view, View view2, int i16, int i17, float f16, float f17) {
        this.f308826e = view;
        this.f308825d = view2;
        this.f308827f = i16 - Math.round(view.getTranslationX());
        this.f308828g = i17 - Math.round(view.getTranslationY());
        this.f308832n = f16;
        this.f308833o = f17;
        int[] iArr = (int[]) view2.getTag(R.id.oj7);
        this.f308829h = iArr;
        if (iArr != null) {
            view2.setTag(R.id.oj7, null);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        if (this.f308829h == null) {
            this.f308829h = new int[2];
        }
        int[] iArr = this.f308829h;
        float f16 = this.f308827f;
        View view = this.f308826e;
        iArr[0] = Math.round(f16 + view.getTranslationX());
        this.f308829h[1] = Math.round(this.f308828g + view.getTranslationY());
        this.f308825d.setTag(R.id.oj7, this.f308829h);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        float f16 = this.f308832n;
        View view = this.f308826e;
        view.setTranslationX(f16);
        view.setTranslationY(this.f308833o);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public void onAnimationPause(Animator animator) {
        View view = this.f308826e;
        this.f308830i = view.getTranslationX();
        this.f308831m = view.getTranslationY();
        view.setTranslationX(this.f308832n);
        view.setTranslationY(this.f308833o);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public void onAnimationResume(Animator animator) {
        float f16 = this.f308830i;
        View view = this.f308826e;
        view.setTranslationX(f16);
        view.setTranslationY(this.f308831m);
    }
}

package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.ValueAnimator;

/* loaded from: classes14.dex */
public abstract class c1 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final float f7668d;

    /* renamed from: e, reason: collision with root package name */
    public final float f7669e;

    /* renamed from: f, reason: collision with root package name */
    public final float f7670f;

    /* renamed from: g, reason: collision with root package name */
    public final float f7671g;

    /* renamed from: h, reason: collision with root package name */
    public final h3 f7672h;

    /* renamed from: i, reason: collision with root package name */
    public final int f7673i;

    /* renamed from: m, reason: collision with root package name */
    public final ValueAnimator f7674m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f7675n;

    /* renamed from: o, reason: collision with root package name */
    public float f7676o;

    /* renamed from: p, reason: collision with root package name */
    public float f7677p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f7678q = false;

    /* renamed from: r, reason: collision with root package name */
    public boolean f7679r = false;

    /* renamed from: s, reason: collision with root package name */
    public float f7680s;

    public c1(h3 h3Var, int i16, int i17, float f16, float f17, float f18, float f19) {
        this.f7673i = i17;
        this.f7672h = h3Var;
        this.f7668d = f16;
        this.f7669e = f17;
        this.f7670f = f18;
        this.f7671g = f19;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f7674m = valueAnimatorOfFloat;
        valueAnimatorOfFloat.addUpdateListener(new b1(this));
        valueAnimatorOfFloat.setTarget(h3Var.itemView);
        valueAnimatorOfFloat.addListener(this);
        this.f7680s = 0.0f;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        this.f7680s = 1.0f;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        if (!this.f7679r) {
            this.f7672h.setIsRecyclable(true);
        }
        this.f7679r = true;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
    }
}

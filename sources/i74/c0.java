package i74;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.View;
import android.view.ViewManager;

/* loaded from: classes3.dex */
public final class c0 {

    /* renamed from: a, reason: collision with root package name */
    public ViewManager f268081a;

    /* renamed from: b, reason: collision with root package name */
    public View f268082b;

    /* renamed from: c, reason: collision with root package name */
    public Animator f268083c;

    /* renamed from: d, reason: collision with root package name */
    public GestureDetector f268084d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f268085e;

    /* renamed from: f, reason: collision with root package name */
    public int f268086f;

    /* renamed from: g, reason: collision with root package name */
    public int f268087g;

    /* renamed from: h, reason: collision with root package name */
    public float f268088h;

    /* renamed from: i, reason: collision with root package name */
    public final GestureDetector.SimpleOnGestureListener f268089i = new s(this);

    public final void a(boolean z16) {
        View view = this.f268082b;
        if (view != null) {
            if (z16) {
                ViewManager viewManager = this.f268081a;
                if (viewManager != null) {
                    viewManager.removeView(view);
                }
                this.f268081a = null;
                return;
            }
            Animator animator = this.f268083c;
            if (animator != null) {
                animator.cancel();
            }
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, -this.f268086f);
            valueAnimatorOfInt.addUpdateListener(new o(this));
            valueAnimatorOfInt.addListener(new p(view, this));
            valueAnimatorOfInt.setDuration(400L);
            valueAnimatorOfInt.start();
            this.f268083c = valueAnimatorOfInt;
        }
    }
}

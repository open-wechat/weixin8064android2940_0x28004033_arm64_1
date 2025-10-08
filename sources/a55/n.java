package a55;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewManager;

/* loaded from: classes3.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public ViewManager f1322a;

    /* renamed from: b, reason: collision with root package name */
    public View f1323b;

    /* renamed from: c, reason: collision with root package name */
    public ViewGroup f1324c;

    /* renamed from: d, reason: collision with root package name */
    public View f1325d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f1326e;

    /* renamed from: f, reason: collision with root package name */
    public int f1327f;

    /* renamed from: g, reason: collision with root package name */
    public int f1328g;

    /* renamed from: h, reason: collision with root package name */
    public float f1329h;

    /* renamed from: i, reason: collision with root package name */
    public Animator f1330i;

    /* renamed from: j, reason: collision with root package name */
    public GestureDetector f1331j;

    /* renamed from: k, reason: collision with root package name */
    public final GestureDetector.SimpleOnGestureListener f1332k = new e(this);

    public void a(boolean z16) {
        ViewGroup viewGroup;
        View view = this.f1323b;
        if (view != null) {
            if (z16) {
                View view2 = this.f1325d;
                if (view2 != null && (viewGroup = this.f1324c) != null) {
                    if (viewGroup != null) {
                        viewGroup.removeView(view2);
                    }
                    this.f1325d = null;
                }
                ViewManager viewManager = this.f1322a;
                if (viewManager != null) {
                    viewManager.removeView(view);
                }
                this.f1322a = null;
                return;
            }
            Animator animator = this.f1330i;
            if (animator != null) {
                animator.cancel();
            }
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, -this.f1327f);
            valueAnimatorOfInt.addUpdateListener(new g(this));
            valueAnimatorOfInt.setDuration(200L);
            valueAnimatorOfInt.start();
            valueAnimatorOfInt.addListener(new b(view, this));
            valueAnimatorOfInt.setDuration(200L);
            valueAnimatorOfInt.start();
            this.f1330i = valueAnimatorOfInt;
        }
    }

    public final int b(float f16) {
        return this.f1328g + ((int) (f16 - this.f1329h));
    }
}

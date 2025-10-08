package kw4;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.Interpolator;

/* loaded from: classes10.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    public h f294417a;

    /* renamed from: b, reason: collision with root package name */
    public k f294418b;

    /* renamed from: c, reason: collision with root package name */
    public q f294419c;

    /* renamed from: d, reason: collision with root package name */
    public View f294420d;

    public abstract void a();

    public void b() {
        k kVar;
        float measuredWidth = this.f294420d != null ? r0.getMeasuredWidth() : 0.0f;
        float measuredHeight = this.f294420d != null ? r2.getMeasuredHeight() : 0.0f;
        View view = this.f294420d;
        if (view == null || (kVar = this.f294418b) == null) {
            return;
        }
        m mVar = m.f294428a;
        p pVar = kVar.f294426d;
        if (kotlin.jvm.internal.o.b(pVar, mVar)) {
            float f16 = 2;
            view.setPivotX(measuredWidth / f16);
            view.setPivotY(measuredHeight / f16);
        } else if (kotlin.jvm.internal.o.b(pVar, l.f294427a)) {
            view.setPivotX(measuredWidth / 2);
            view.setPivotY(measuredHeight);
        } else if (kotlin.jvm.internal.o.b(pVar, n.f294429a)) {
            view.setPivotX(measuredWidth / 2);
            view.setPivotY(0.0f);
        }
    }

    public Interpolator c() {
        return lw4.h.f301234a.a();
    }

    public abstract void d(ViewPropertyAnimator viewPropertyAnimator);

    public void e(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }
}

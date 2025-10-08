package kw4;

import android.animation.ValueAnimator;
import android.view.View;

/* loaded from: classes10.dex */
public final class y extends b {

    /* renamed from: f, reason: collision with root package name */
    public final f0 f294439f;

    public y(f0 direction) {
        kotlin.jvm.internal.o.g(direction, "direction");
        this.f294439f = direction;
        this.f294419c = kotlin.jvm.internal.o.b(direction, r.f294432a) ? new q(s.f294433d, t.f294434d, null, 4, null) : new q(u.f294435d, v.f294436d, null, 4, null);
    }

    @Override // kw4.b, kw4.g
    public void b() {
        super.b();
        View view = this.f294420d;
        if (view != null) {
            view.setClipToOutline(true);
        }
        View view2 = this.f294420d;
        if (view2 == null) {
            return;
        }
        view2.setOutlineProvider(new w());
    }

    @Override // kw4.g
    public void e(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        boolean zB = kotlin.jvm.internal.o.b(this.f294439f, r.f294432a);
        float animatedFraction = animation.getAnimatedFraction();
        View view = this.f294420d;
        if (view == null) {
            return;
        }
        view.setOutlineProvider(new x(zB, animatedFraction));
    }

    @Override // kw4.b
    public boolean g() {
        View view = this.f294420d;
        return view != null && view.getVisibility() == 0;
    }
}

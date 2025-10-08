package kw4;

import android.animation.ValueAnimator;
import android.view.View;

/* loaded from: classes10.dex */
public final class e0 extends c {

    /* renamed from: f, reason: collision with root package name */
    public final f0 f294413f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(f0 direction) {
        super(0, 1, null);
        kotlin.jvm.internal.o.g(direction, "direction");
        this.f294413f = direction;
        this.f294419c = kotlin.jvm.internal.o.b(direction, r.f294432a) ? new q(z.f294440d, a0.f294402d, null, 4, null) : new q(b0.f294404d, c0.f294406d, null, 4, null);
    }

    @Override // kw4.g
    public void e(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        boolean zB = kotlin.jvm.internal.o.b(this.f294413f, r.f294432a);
        float animatedFraction = animation.getAnimatedFraction();
        View view = this.f294420d;
        if (view == null) {
            return;
        }
        view.setOutlineProvider(new d0(zB, animatedFraction));
    }
}

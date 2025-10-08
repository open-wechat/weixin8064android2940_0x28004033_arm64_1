package u0;

import j1.d5;
import v0.b2;

/* loaded from: classes12.dex */
public final class m1 extends f1 {

    /* renamed from: d, reason: collision with root package name */
    public final b2 f368624d;

    /* renamed from: e, reason: collision with root package name */
    public final d5 f368625e;

    /* renamed from: f, reason: collision with root package name */
    public final d5 f368626f;

    /* renamed from: g, reason: collision with root package name */
    public final di5.l f368627g;

    public m1(b2 lazyAnimation, d5 slideIn, d5 slideOut) {
        kotlin.jvm.internal.o.g(lazyAnimation, "lazyAnimation");
        kotlin.jvm.internal.o.g(slideIn, "slideIn");
        kotlin.jvm.internal.o.g(slideOut, "slideOut");
        this.f368624d = lazyAnimation;
        this.f368625e = slideIn;
        this.f368626f = slideOut;
        this.f368627g = new l1(this);
    }

    @Override // o2.h0
    public o2.t0 q(o2.w0 measure, o2.q0 measurable, long j16) {
        kotlin.jvm.internal.o.g(measure, "$this$measure");
        kotlin.jvm.internal.o.g(measurable, "measurable");
        o2.m1 m1VarP = measurable.p(j16);
        return o2.u0.b(measure, m1VarP.f316012d, m1VarP.f316013e, null, new k1(this, m1VarP, i3.r.a(m1VarP.f316012d, m1VarP.f316013e)), 4, null);
    }
}

package u0;

import j1.d5;
import v0.a2;
import v0.b2;

/* loaded from: classes12.dex */
public final class a1 extends f1 {

    /* renamed from: d, reason: collision with root package name */
    public final b2 f368552d;

    /* renamed from: e, reason: collision with root package name */
    public final b2 f368553e;

    /* renamed from: f, reason: collision with root package name */
    public final d5 f368554f;

    /* renamed from: g, reason: collision with root package name */
    public final d5 f368555g;

    /* renamed from: h, reason: collision with root package name */
    public final d5 f368556h;

    /* renamed from: i, reason: collision with root package name */
    public v1.d f368557i;

    /* renamed from: m, reason: collision with root package name */
    public final di5.l f368558m;

    public a1(b2 sizeAnimation, b2 offsetAnimation, d5 expand, d5 shrink, d5 alignment) {
        kotlin.jvm.internal.o.g(sizeAnimation, "sizeAnimation");
        kotlin.jvm.internal.o.g(offsetAnimation, "offsetAnimation");
        kotlin.jvm.internal.o.g(expand, "expand");
        kotlin.jvm.internal.o.g(shrink, "shrink");
        kotlin.jvm.internal.o.g(alignment, "alignment");
        this.f368552d = sizeAnimation;
        this.f368553e = offsetAnimation;
        this.f368554f = expand;
        this.f368555g = shrink;
        this.f368556h = alignment;
        this.f368558m = new z0(this);
    }

    @Override // o2.h0
    public o2.t0 q(o2.w0 measure, o2.q0 measurable, long j16) {
        long jA;
        kotlin.jvm.internal.o.g(measure, "$this$measure");
        kotlin.jvm.internal.o.g(measurable, "measurable");
        o2.m1 m1VarP = measurable.p(j16);
        long jA2 = i3.r.a(m1VarP.f316012d, m1VarP.f316013e);
        long j17 = ((i3.q) ((a2) this.f368552d.a(this.f368558m, new w0(this, jA2))).getValue()).f266512a;
        long j18 = ((i3.m) ((a2) this.f368553e.a(x0.f368676d, new y0(this, jA2))).getValue()).f266507a;
        v1.d dVar = this.f368557i;
        if (dVar != null) {
            jA = ((v1.g) dVar).a(jA2, j17, i3.s.Ltr);
        } else {
            int i16 = i3.m.f266506c;
            jA = i3.m.f266505b;
        }
        return o2.u0.b(measure, (int) (j17 >> 32), i3.q.b(j17), null, new v0(m1VarP, jA, j18), 4, null);
    }
}

package x0;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class h implements c1.m, o2.h1, o2.g1 {

    /* renamed from: d, reason: collision with root package name */
    public final kotlinx.coroutines.x0 f418738d;

    /* renamed from: e, reason: collision with root package name */
    public final y1 f418739e;

    /* renamed from: f, reason: collision with root package name */
    public final f3 f418740f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f418741g;

    /* renamed from: h, reason: collision with root package name */
    public o2.z f418742h;

    /* renamed from: i, reason: collision with root package name */
    public o2.z f418743i;

    /* renamed from: m, reason: collision with root package name */
    public i3.q f418744m;

    /* renamed from: n, reason: collision with root package name */
    public final v1.t f418745n;

    public h(kotlinx.coroutines.x0 scope, y1 orientation, f3 scrollableState, boolean z16) {
        kotlin.jvm.internal.o.g(scope, "scope");
        kotlin.jvm.internal.o.g(orientation, "orientation");
        kotlin.jvm.internal.o.g(scrollableState, "scrollableState");
        this.f418738d = scope;
        this.f418739e = orientation;
        this.f418740f = scrollableState;
        this.f418741g = z16;
        f fVar = new f(this);
        p2.f fVar2 = w0.b1.f387835a;
        boolean z17 = androidx.compose.ui.platform.f3.f6243a;
        androidx.compose.ui.platform.e3 e3Var = androidx.compose.ui.platform.e3.f6234d;
        v1.t tVarA = v1.m.a(this, e3Var, new w0.a1(fVar));
        kotlin.jvm.internal.o.g(tVarA, "<this>");
        this.f418745n = v1.m.a(tVarA, e3Var, new c1.n(this));
    }

    @Override // o2.h1
    public void C(long j16) {
        o2.z zVar;
        o2.z zVar2 = this.f418743i;
        i3.q qVar = this.f418744m;
        if (qVar != null) {
            long j17 = qVar.f266512a;
            if (!i3.q.a(j17, j16)) {
                if (zVar2 != null && ((q2.c1) zVar2).m0()) {
                    if ((this.f418739e != y1.Horizontal ? i3.q.b(((q2.c1) zVar2).f316014f) < i3.q.b(j17) : ((int) (((q2.c1) zVar2).f316014f >> 32)) < ((int) (j17 >> 32))) && (zVar = this.f418742h) != null) {
                        q2.c1 c1Var = (q2.c1) zVar2;
                        z1.g gVarO0 = c1Var.o0(zVar, false);
                        z1.g gVarA = z1.h.a(z1.e.f441007b, i3.r.b(j17));
                        z1.g gVarA2 = a(gVarO0, c1Var.f316014f);
                        boolean zB = gVarA.b(gVarO0);
                        boolean z16 = !kotlin.jvm.internal.o.b(gVarA2, gVarO0);
                        if (zB && z16) {
                            kotlinx.coroutines.l.d(this.f418738d, null, null, new g(this, gVarO0, gVarA2, null), 3, null);
                        }
                    }
                }
            }
        }
        this.f418744m = new i3.q(j16);
    }

    public final z1.g a(z1.g gVar, long j16) {
        long jB = i3.r.b(j16);
        int iOrdinal = this.f418739e.ordinal();
        if (iOrdinal == 0) {
            return gVar.c(0.0f, c(gVar.f441014b, gVar.f441016d, z1.k.b(jB)));
        }
        if (iOrdinal != 1) {
            throw new oh5.j();
        }
        return gVar.c(c(gVar.f441013a, gVar.f441015c, z1.k.d(jB)), 0.0f);
    }

    public final Object b(z1.g gVar, z1.g gVar2, Continuation continuation) {
        float f16;
        float f17;
        int iOrdinal = this.f418739e.ordinal();
        if (iOrdinal == 0) {
            f16 = gVar.f441014b;
            f17 = gVar2.f441014b;
        } else {
            if (iOrdinal != 1) {
                throw new oh5.j();
            }
            f16 = gVar.f441013a;
            f17 = gVar2.f441013a;
        }
        float f18 = f16 - f17;
        if (this.f418741g) {
            f18 = -f18;
        }
        Object objB = o2.b(this.f418740f, f18, null, continuation, 2, null);
        return objB == uh5.a.f373049d ? objB : oh5.f0.f319900a;
    }

    public final float c(float f16, float f17, float f18) {
        if ((f16 >= 0.0f && f17 <= f18) || (f16 < 0.0f && f17 > f18)) {
            return 0.0f;
        }
        float f19 = f17 - f18;
        return Math.abs(f16) < Math.abs(f19) ? f16 : f19;
    }

    @Override // o2.g1
    public void h(o2.z coordinates) {
        kotlin.jvm.internal.o.g(coordinates, "coordinates");
        this.f418743i = coordinates;
    }

    @Override // v1.t
    public boolean m(di5.l predicate) {
        kotlin.jvm.internal.o.g(predicate, "predicate");
        return v1.r.a(this, predicate);
    }

    @Override // v1.t
    public v1.t p(v1.t other) {
        kotlin.jvm.internal.o.g(other, "other");
        return v1.q.a(this, other);
    }

    @Override // v1.t
    public Object w(Object obj, di5.p operation) {
        kotlin.jvm.internal.o.g(operation, "operation");
        return operation.invoke(this, obj);
    }

    @Override // v1.t
    public Object x(Object obj, di5.p operation) {
        kotlin.jvm.internal.o.g(operation, "operation");
        return operation.invoke(obj, this);
    }
}

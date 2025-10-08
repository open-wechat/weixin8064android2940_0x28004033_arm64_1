package u0;

import j1.r4;
import j1.u2;
import v0.p3;
import v0.v2;

/* loaded from: classes12.dex */
public abstract class q0 {

    /* renamed from: a, reason: collision with root package name */
    public static final v2 f368648a = p3.a(e0.f368582d, f0.f368585d);

    /* renamed from: b, reason: collision with root package name */
    public static final u2 f368649b = r4.c(Float.valueOf(1.0f), null, 2, null);

    /* renamed from: c, reason: collision with root package name */
    public static final v0.o1 f368650c = v0.p.c(0.0f, 400.0f, null, 5, null);

    /* renamed from: d, reason: collision with root package name */
    public static final v0.o1 f368651d;

    /* renamed from: e, reason: collision with root package name */
    public static final v0.o1 f368652e;

    static {
        int i16 = i3.m.f266506c;
        f368651d = v0.p.c(0.0f, 400.0f, new i3.m(i3.n.a(1, 1)), 1, null);
        f368652e = v0.p.c(0.0f, 400.0f, new i3.q(i3.r.a(1, 1)), 1, null);
    }

    public static r0 a(v0.j0 animationSpec, float f16, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            animationSpec = v0.p.c(0.0f, 400.0f, null, 5, null);
        }
        if ((i16 & 2) != 0) {
            f16 = 0.0f;
        }
        kotlin.jvm.internal.o.g(animationSpec, "animationSpec");
        return new s0(new p1(new b1(f16, animationSpec), null, null, null, 14, null));
    }

    public static t0 b(v0.j0 animationSpec, float f16, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            animationSpec = v0.p.c(0.0f, 400.0f, null, 5, null);
        }
        if ((i16 & 2) != 0) {
            f16 = 0.0f;
        }
        kotlin.jvm.internal.o.g(animationSpec, "animationSpec");
        return new u0(new p1(new b1(f16, animationSpec), null, null, null, 14, null));
    }

    public static final r0 c(v0.j0 animationSpec, di5.l initialOffsetY) {
        kotlin.jvm.internal.o.g(animationSpec, "animationSpec");
        kotlin.jvm.internal.o.g(initialOffsetY, "initialOffsetY");
        return new s0(new p1(null, new i1(new o0(initialOffsetY), animationSpec), null, null, 13, null));
    }

    public static final t0 d(v0.j0 animationSpec, di5.l targetOffsetY) {
        kotlin.jvm.internal.o.g(animationSpec, "animationSpec");
        kotlin.jvm.internal.o.g(targetOffsetY, "targetOffsetY");
        return new u0(new p1(null, new i1(new p0(targetOffsetY), animationSpec), null, null, 13, null));
    }
}

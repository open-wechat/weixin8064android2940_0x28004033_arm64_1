package au0;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Set;
import java.util.Vector;
import rg0.j1;

/* loaded from: classes10.dex */
public final class x {

    /* renamed from: c */
    public static oh5.l f9262c;

    /* renamed from: a */
    public static final x f9260a = new x();

    /* renamed from: b */
    public static final oh5.g f9261b = oh5.h.b(oh5.i.f319903d, w.f9259d);

    /* renamed from: d */
    public static final oh5.g f9263d = oh5.h.a(t.f9251d);

    /* renamed from: e */
    public static final oh5.g f9264e = oh5.h.a(v.f9257d);

    public final Vector a() {
        if (!e()) {
            return new Vector();
        }
        v0 v0Var = new v0();
        u observer = (u) ((oh5.n) f9264e).getValue();
        kotlin.jvm.internal.o.g(observer, "observer");
        ArrayList arrayList = (ArrayList) v0Var.f9258d;
        if (arrayList.contains(observer)) {
            return v0Var;
        }
        arrayList.add(observer);
        return v0Var;
    }

    public final void b() {
        c(((kl0.k0) ((j0) bv4.n0.c(j0.class))).fa().size(), ((kl0.k0) ((j0) bv4.n0.c(j0.class))).ga().size());
    }

    public final void c(int i16, int i17) {
        long jLongValue;
        boolean z16 = i16 >= j1.d().f66671f && i17 > 0;
        oh5.l lVar = f9262c;
        if (lVar == null || ((Boolean) lVar.f319907d).booleanValue() != z16) {
            synchronized (this) {
                oh5.l lVar2 = f9262c;
                if (lVar2 == null || ((Boolean) lVar2.f319907d).booleanValue() != z16) {
                    Boolean boolValueOf = Boolean.valueOf(z16);
                    Long lValueOf = Long.valueOf(System.currentTimeMillis());
                    oh5.l lVar3 = new oh5.l(boolValueOf, lValueOf);
                    if (f9262c == null) {
                        jLongValue = -1;
                    } else {
                        long jLongValue2 = lValueOf.longValue();
                        oh5.l lVar4 = f9262c;
                        kotlin.jvm.internal.o.d(lVar4);
                        jLongValue = jLongValue2 - ((Number) lVar4.f319908e).longValue();
                    }
                    long j16 = jLongValue;
                    f9262c = lVar3;
                    if (j16 <= 0) {
                        return;
                    }
                    m2.s("MicroMsg.NetSceneQueueTracker", "dispatchWaitingChanged: jam=" + z16 + ", durationMs=" + j16, null);
                    if (j16 <= 10000) {
                        return;
                    }
                    Throwable th6 = new Throwable();
                    m2.s("MicroMsg.NetSceneQueueTracker", "NetSceneInspect jam report task - clear & post", null);
                    ((rd5.t0) rd5.t0.f344539d).A("MicroMsg.NetSceneQueueTracker.Jamming");
                    ((rd5.t0) rd5.t0.f344539d).A("MicroMsg.NetSceneQueueTracker.JammingRestore");
                    ((rd5.t0) rd5.t0.f344539d).k(new s(z16, j16, th6, i16, i17), z16 ? 5000L : 0L, "MicroMsg.NetSceneQueueTracker.Jamming");
                }
            }
        }
    }

    public final Set d() {
        return (Set) ((oh5.n) f9263d).getValue();
    }

    public final boolean e() {
        return ((Boolean) f9261b.getValue()).booleanValue();
    }
}

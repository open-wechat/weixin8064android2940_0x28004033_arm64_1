package g1;

import f1.d5;
import java.util.List;

/* loaded from: classes12.dex */
public final class p0 extends j {

    /* renamed from: h, reason: collision with root package name */
    public final c3.e0 f234875h;

    /* renamed from: i, reason: collision with root package name */
    public final d5 f234876i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(c3.e0 currentValue, c3.v offsetMapping, d5 d5Var, i1 state) {
        super(currentValue.f19282a, currentValue.f19283b, d5Var != null ? d5Var.f225005a : null, offsetMapping, state, null);
        kotlin.jvm.internal.o.g(currentValue, "currentValue");
        kotlin.jvm.internal.o.g(offsetMapping, "offsetMapping");
        kotlin.jvm.internal.o.g(state, "state");
        this.f234875h = currentValue;
        this.f234876i = d5Var;
    }

    public final List x(di5.l or5) {
        kotlin.jvm.internal.o.g(or5, "or");
        if (!w2.m1.b(this.f234851f)) {
            return ph5.c0.i(new c3.a("", 0), new c3.b0(w2.m1.f(this.f234851f), w2.m1.f(this.f234851f)));
        }
        c3.d dVar = (c3.d) or5.invoke(this);
        if (dVar != null) {
            return ph5.b0.c(dVar);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int y(f1.d5 r6, int r7) {
        /*
            r5 = this;
            o2.z r0 = r6.f225006b
            if (r0 == 0) goto L11
            o2.z r1 = r6.f225007c
            r2 = 0
            if (r1 == 0) goto Lf
            r3 = 0
            r4 = 2
            z1.g r2 = o2.y.a(r1, r0, r3, r4, r2)
        Lf:
            if (r2 != 0) goto L13
        L11:
            z1.g r2 = z1.g.f441012e
        L13:
            c3.e0 r0 = r5.f234875h
            long r0 = r0.f19283b
            int r0 = w2.m1.c(r0)
            c3.v r1 = r5.f234849d
            c3.t r1 = (c3.t) r1
            r1.getClass()
            w2.k1 r6 = r6.f225005a
            z1.g r0 = r6.c(r0)
            float r3 = r2.f441015c
            float r4 = r2.f441013a
            float r3 = r3 - r4
            float r4 = r2.f441016d
            float r2 = r2.f441014b
            float r4 = r4 - r2
            long r2 = z1.l.a(r3, r4)
            float r2 = z1.k.b(r2)
            float r7 = (float) r7
            float r2 = r2 * r7
            float r7 = r0.f441014b
            float r7 = r7 + r2
            float r0 = r0.f441013a
            long r2 = z1.f.a(r0, r7)
            int r6 = r6.l(r2)
            r1.getClass()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: g1.p0.y(f1.d5, int):int");
    }
}

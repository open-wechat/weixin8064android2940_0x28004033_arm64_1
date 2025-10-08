package x1;

import a2.z;
import androidx.compose.ui.platform.i3;
import o2.h0;
import o2.m1;
import o2.q0;
import o2.t;
import o2.t0;
import o2.u;
import o2.u0;
import o2.w0;

/* loaded from: classes12.dex */
public final class o extends i3 implements h0, h {

    /* renamed from: d, reason: collision with root package name */
    public final d2.c f419348d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f419349e;

    /* renamed from: f, reason: collision with root package name */
    public final v1.d f419350f;

    /* renamed from: g, reason: collision with root package name */
    public final o2.p f419351g;

    /* renamed from: h, reason: collision with root package name */
    public final float f419352h;

    /* renamed from: i, reason: collision with root package name */
    public final z f419353i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(d2.c painter, boolean z16, v1.d alignment, o2.p contentScale, float f16, z zVar, di5.l inspectorInfo) {
        super(inspectorInfo);
        kotlin.jvm.internal.o.g(painter, "painter");
        kotlin.jvm.internal.o.g(alignment, "alignment");
        kotlin.jvm.internal.o.g(contentScale, "contentScale");
        kotlin.jvm.internal.o.g(inspectorInfo, "inspectorInfo");
        this.f419348d = painter;
        this.f419349e = z16;
        this.f419350f = alignment;
        this.f419351g = contentScale;
        this.f419352h = f16;
        this.f419353i = zVar;
    }

    @Override // o2.h0
    public int B(u uVar, t measurable, int i16) {
        kotlin.jvm.internal.o.g(uVar, "<this>");
        kotlin.jvm.internal.o.g(measurable, "measurable");
        if (!a()) {
            return measurable.m(i16);
        }
        long jD = d(i3.d.b(0, 0, 0, i16, 7, null));
        return Math.max(i3.c.j(jD), measurable.m(i16));
    }

    @Override // o2.h0
    public int L(u uVar, t measurable, int i16) {
        kotlin.jvm.internal.o.g(uVar, "<this>");
        kotlin.jvm.internal.o.g(measurable, "measurable");
        if (!a()) {
            return measurable.o(i16);
        }
        long jD = d(i3.d.b(0, 0, 0, i16, 7, null));
        return Math.max(i3.c.j(jD), measurable.o(i16));
    }

    public final boolean a() {
        if (!this.f419349e) {
            return false;
        }
        long jH = this.f419348d.h();
        int i16 = z1.k.f441027d;
        return (jH > z1.k.f441026c ? 1 : (jH == z1.k.f441026c ? 0 : -1)) != 0;
    }

    public final boolean b(long j16) {
        int i16 = z1.k.f441027d;
        if (z1.k.a(j16, z1.k.f441026c)) {
            return false;
        }
        float fB = z1.k.b(j16);
        return !Float.isInfinite(fB) && !Float.isNaN(fB);
    }

    public final boolean c(long j16) {
        int i16 = z1.k.f441027d;
        if (z1.k.a(j16, z1.k.f441026c)) {
            return false;
        }
        float fD = z1.k.d(j16);
        return !Float.isInfinite(fD) && !Float.isNaN(fD);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long d(long r14) {
        /*
            r13 = this;
            boolean r0 = i3.c.d(r14)
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L10
            boolean r0 = i3.c.c(r14)
            if (r0 == 0) goto L10
            r0 = r1
            goto L11
        L10:
            r0 = r2
        L11:
            boolean r3 = i3.c.f(r14)
            if (r3 == 0) goto L1f
            boolean r3 = i3.c.e(r14)
            if (r3 == 0) goto L1f
            r3 = r1
            goto L20
        L1f:
            r3 = r2
        L20:
            boolean r4 = r13.a()
            if (r4 != 0) goto L28
            if (r0 != 0) goto L2a
        L28:
            if (r3 == 0) goto L3d
        L2a:
            int r7 = i3.c.h(r14)
            r8 = 0
            int r9 = i3.c.g(r14)
            r10 = 0
            r11 = 10
            r12 = 0
            r5 = r14
            long r14 = i3.c.a(r5, r7, r8, r9, r10, r11, r12)
            return r14
        L3d:
            d2.c r0 = r13.f419348d
            long r3 = r0.h()
            boolean r5 = r13.c(r3)
            if (r5 == 0) goto L52
            float r5 = z1.k.d(r3)
            int r5 = fi5.d.b(r5)
            goto L56
        L52:
            int r5 = i3.c.j(r14)
        L56:
            boolean r6 = r13.b(r3)
            if (r6 == 0) goto L65
            float r3 = z1.k.b(r3)
            int r3 = fi5.d.b(r3)
            goto L69
        L65:
            int r3 = i3.c.i(r14)
        L69:
            int r4 = i3.d.e(r14, r5)
            int r3 = i3.d.d(r14, r3)
            float r4 = (float) r4
            float r3 = (float) r3
            long r3 = z1.l.a(r4, r3)
            boolean r5 = r13.a()
            if (r5 != 0) goto L7e
            goto Ld7
        L7e:
            long r5 = r0.h()
            boolean r5 = r13.c(r5)
            if (r5 != 0) goto L8d
            float r5 = z1.k.d(r3)
            goto L95
        L8d:
            long r5 = r0.h()
            float r5 = z1.k.d(r5)
        L95:
            long r6 = r0.h()
            boolean r6 = r13.b(r6)
            if (r6 != 0) goto La4
            float r0 = z1.k.b(r3)
            goto Lac
        La4:
            long r6 = r0.h()
            float r0 = z1.k.b(r6)
        Lac:
            long r5 = z1.l.a(r5, r0)
            float r0 = z1.k.d(r3)
            r7 = 0
            int r0 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r0 != 0) goto Lbb
            r0 = r1
            goto Lbc
        Lbb:
            r0 = r2
        Lbc:
            if (r0 != 0) goto Ld5
            float r0 = z1.k.b(r3)
            int r0 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r0 != 0) goto Lc7
            goto Lc8
        Lc7:
            r1 = r2
        Lc8:
            if (r1 != 0) goto Ld5
            o2.p r0 = r13.f419351g
            long r0 = r0.a(r5, r3)
            long r3 = o2.w1.b(r5, r0)
            goto Ld7
        Ld5:
            long r3 = z1.k.f441025b
        Ld7:
            float r0 = z1.k.d(r3)
            int r0 = fi5.d.b(r0)
            int r7 = i3.d.e(r14, r0)
            float r0 = z1.k.b(r3)
            int r0 = fi5.d.b(r0)
            int r9 = i3.d.d(r14, r0)
            r8 = 0
            r10 = 0
            r11 = 10
            r12 = 0
            r5 = r14
            long r14 = i3.c.a(r5, r7, r8, r9, r10, r11, r12)
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: x1.o.d(long):long");
    }

    @Override // o2.h0
    public int e(u uVar, t measurable, int i16) {
        kotlin.jvm.internal.o.g(uVar, "<this>");
        kotlin.jvm.internal.o.g(measurable, "measurable");
        if (!a()) {
            return measurable.h(i16);
        }
        long jD = d(i3.d.b(0, i16, 0, 0, 13, null));
        return Math.max(i3.c.i(jD), measurable.h(i16));
    }

    public boolean equals(Object obj) {
        o oVar = obj instanceof o ? (o) obj : null;
        if (oVar != null && kotlin.jvm.internal.o.b(this.f419348d, oVar.f419348d) && this.f419349e == oVar.f419349e && kotlin.jvm.internal.o.b(this.f419350f, oVar.f419350f) && kotlin.jvm.internal.o.b(this.f419351g, oVar.f419351g)) {
            return ((this.f419352h > oVar.f419352h ? 1 : (this.f419352h == oVar.f419352h ? 0 : -1)) == 0) && kotlin.jvm.internal.o.b(this.f419353i, oVar.f419353i);
        }
        return false;
    }

    @Override // o2.h0
    public int g(u uVar, t measurable, int i16) {
        kotlin.jvm.internal.o.g(uVar, "<this>");
        kotlin.jvm.internal.o.g(measurable, "measurable");
        if (!a()) {
            return measurable.j(i16);
        }
        long jD = d(i3.d.b(0, i16, 0, 0, 13, null));
        return Math.max(i3.c.i(jD), measurable.j(i16));
    }

    public int hashCode() {
        int iHashCode = ((((((((this.f419348d.hashCode() * 31) + Boolean.hashCode(this.f419349e)) * 31) + this.f419350f.hashCode()) * 31) + this.f419351g.hashCode()) * 31) + Float.hashCode(this.f419352h)) * 31;
        z zVar = this.f419353i;
        return iHashCode + (zVar != null ? zVar.hashCode() : 0);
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

    @Override // o2.h0
    public t0 q(w0 measure, q0 measurable, long j16) {
        kotlin.jvm.internal.o.g(measure, "$this$measure");
        kotlin.jvm.internal.o.g(measurable, "measurable");
        m1 m1VarP = measurable.p(d(j16));
        return u0.b(measure, m1VarP.f316012d, m1VarP.f316013e, null, new n(m1VarP), 4, null);
    }

    public String toString() {
        return "PainterModifier(painter=" + this.f419348d + ", sizeToIntrinsics=" + this.f419349e + ", alignment=" + this.f419350f + ", alpha=" + this.f419352h + ", colorFilter=" + this.f419353i + ')';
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

    /* JADX WARN: Removed duplicated region for block: B:21:0x0071  */
    @Override // x1.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void y(c2.f r14) {
        /*
            r13 = this;
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.o.g(r14, r0)
            d2.c r0 = r13.f419348d
            long r0 = r0.h()
            boolean r2 = r13.c(r0)
            if (r2 == 0) goto L16
            float r2 = z1.k.d(r0)
            goto L21
        L16:
            r2 = r14
            q2.o0 r2 = (q2.o0) r2
            long r2 = r2.a()
            float r2 = z1.k.d(r2)
        L21:
            boolean r3 = r13.b(r0)
            if (r3 == 0) goto L2c
            float r0 = z1.k.b(r0)
            goto L37
        L2c:
            r0 = r14
            q2.o0 r0 = (q2.o0) r0
            long r0 = r0.a()
            float r0 = z1.k.b(r0)
        L37:
            long r0 = z1.l.a(r2, r0)
            r2 = r14
            q2.o0 r2 = (q2.o0) r2
            long r3 = r2.a()
            float r3 = z1.k.d(r3)
            r4 = 0
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            r5 = 1
            r6 = 0
            if (r3 != 0) goto L4f
            r3 = r5
            goto L50
        L4f:
            r3 = r6
        L50:
            if (r3 != 0) goto L71
            long r7 = r2.a()
            float r3 = z1.k.b(r7)
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 != 0) goto L5f
            goto L60
        L5f:
            r5 = r6
        L60:
            if (r5 != 0) goto L71
            o2.p r3 = r13.f419351g
            long r4 = r2.a()
            long r3 = r3.a(r0, r4)
            long r0 = o2.w1.b(r0, r3)
            goto L75
        L71:
            int r0 = z1.k.f441027d
            long r0 = z1.k.f441025b
        L75:
            r5 = r0
            float r0 = z1.k.d(r5)
            int r0 = fi5.d.b(r0)
            float r1 = z1.k.b(r5)
            int r1 = fi5.d.b(r1)
            long r8 = i3.r.a(r0, r1)
            long r0 = r2.a()
            float r0 = z1.k.d(r0)
            int r0 = fi5.d.b(r0)
            long r3 = r2.a()
            float r1 = z1.k.b(r3)
            int r1 = fi5.d.b(r1)
            long r10 = i3.r.a(r0, r1)
            i3.s r12 = r2.getLayoutDirection()
            v1.d r0 = r13.f419350f
            r7 = r0
            v1.g r7 = (v1.g) r7
            long r0 = r7.a(r8, r10, r12)
            r3 = 32
            long r3 = r0 >> r3
            int r3 = (int) r3
            float r9 = (float) r3
            int r0 = i3.m.b(r0)
            float r0 = (float) r0
            c2.g r1 = r14.u()
            c2.b r1 = (c2.b) r1
            c2.k r1 = r1.f19071a
            c2.d r1 = (c2.d) r1
            r1.d(r9, r0)
            d2.c r3 = r13.f419348d
            float r7 = r13.f419352h
            a2.z r8 = r13.f419353i
            r4 = r14
            r3.g(r4, r5, r7, r8)
            c2.g r14 = r14.u()
            c2.b r14 = (c2.b) r14
            c2.k r14 = r14.f19071a
            float r1 = -r9
            float r0 = -r0
            c2.d r14 = (c2.d) r14
            r14.d(r1, r0)
            r2.b()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: x1.o.y(c2.f):void");
    }
}

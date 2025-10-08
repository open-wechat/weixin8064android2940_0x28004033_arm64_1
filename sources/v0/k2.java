package v0;

import j1.d5;
import j1.p4;
import j1.r4;
import java.util.ListIterator;

/* loaded from: classes12.dex */
public final class k2 {

    /* renamed from: a, reason: collision with root package name */
    public final d1 f377492a;

    /* renamed from: b, reason: collision with root package name */
    public final String f377493b;

    /* renamed from: c, reason: collision with root package name */
    public final j1.u2 f377494c;

    /* renamed from: d, reason: collision with root package name */
    public final j1.u2 f377495d;

    /* renamed from: e, reason: collision with root package name */
    public final j1.u2 f377496e;

    /* renamed from: f, reason: collision with root package name */
    public final j1.u2 f377497f;

    /* renamed from: g, reason: collision with root package name */
    public final j1.u2 f377498g;

    /* renamed from: h, reason: collision with root package name */
    public final t1.i0 f377499h;

    /* renamed from: i, reason: collision with root package name */
    public final t1.i0 f377500i;

    /* renamed from: j, reason: collision with root package name */
    public final j1.u2 f377501j;

    /* renamed from: k, reason: collision with root package name */
    public long f377502k;

    /* renamed from: l, reason: collision with root package name */
    public final d5 f377503l;

    public k2(d1 transitionState, String str) {
        kotlin.jvm.internal.o.g(transitionState, "transitionState");
        this.f377492a = transitionState;
        this.f377493b = str;
        this.f377494c = r4.c(b(), null, 2, null);
        this.f377495d = r4.c(new d2(b(), b()), null, 2, null);
        this.f377496e = r4.c(0L, null, 2, null);
        this.f377497f = r4.c(Long.MIN_VALUE, null, 2, null);
        this.f377498g = r4.c(Boolean.TRUE, null, 2, null);
        this.f377499h = new t1.i0();
        this.f377500i = new t1.i0();
        this.f377501j = r4.c(Boolean.FALSE, null, 2, null);
        this.f377503l = r4.a(new i2(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(java.lang.Object r8, j1.o r9, int r10) {
        /*
            r7 = this;
            java.lang.Object r0 = j1.e1.f275590a
            j1.y0 r9 = (j1.y0) r9
            r0 = -1493585151(0xffffffffa6f9b301, float:-1.7326365E-15)
            r9.V(r0)
            r0 = r10 & 14
            if (r0 != 0) goto L19
            boolean r0 = r9.e(r8)
            if (r0 == 0) goto L16
            r0 = 4
            goto L17
        L16:
            r0 = 2
        L17:
            r0 = r0 | r10
            goto L1a
        L19:
            r0 = r10
        L1a:
            r1 = r10 & 112(0x70, float:1.57E-43)
            if (r1 != 0) goto L2a
            boolean r1 = r9.e(r7)
            if (r1 == 0) goto L27
            r1 = 32
            goto L29
        L27:
            r1 = 16
        L29:
            r0 = r0 | r1
        L2a:
            r1 = r0 & 91
            r2 = 18
            if (r1 != r2) goto L3b
            boolean r1 = r9.v()
            if (r1 != 0) goto L37
            goto L3b
        L37:
            r9.O()
            goto La6
        L3b:
            boolean r1 = r7.e()
            if (r1 != 0) goto La6
            r1 = r0 & 14
            r2 = r0 & 112(0x70, float:1.57E-43)
            r1 = r1 | r2
            r7.h(r8, r9, r1)
            java.lang.Object r1 = r7.b()
            boolean r1 = kotlin.jvm.internal.o.b(r8, r1)
            r2 = 0
            if (r1 == 0) goto L7d
            j1.u2 r1 = r7.f377497f
            j1.p4 r1 = (j1.p4) r1
            java.lang.Object r1 = r1.getValue()
            java.lang.Number r1 = (java.lang.Number) r1
            long r3 = r1.longValue()
            r5 = -9223372036854775808
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 == 0) goto L6a
            r1 = 1
            goto L6b
        L6a:
            r1 = r2
        L6b:
            if (r1 != 0) goto L7d
            j1.u2 r1 = r7.f377498g
            j1.p4 r1 = (j1.p4) r1
            java.lang.Object r1 = r1.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto La6
        L7d:
            int r0 = r0 >> 3
            r0 = r0 & 14
            r1 = 1157296644(0x44faf204, float:2007.563)
            r9.U(r1)
            boolean r1 = r9.e(r7)
            java.lang.Object r3 = r9.y()
            if (r1 != 0) goto L95
            java.lang.Object r1 = j1.n.f275719a
            if (r3 != r1) goto L9e
        L95:
            v0.g2 r3 = new v0.g2
            r1 = 0
            r3.<init>(r7, r1)
            r9.g0(r3)
        L9e:
            r9.o(r2)
            di5.p r3 = (di5.p) r3
            j1.c2.c(r7, r3, r9, r0)
        La6:
            j1.e4 r9 = r9.q()
            if (r9 != 0) goto Lad
            goto Lb6
        Lad:
            v0.h2 r0 = new v0.h2
            r0.<init>(r7, r8, r10)
            j1.k3 r9 = (j1.k3) r9
            r9.f275697d = r0
        Lb6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: v0.k2.a(java.lang.Object, j1.o, int):void");
    }

    public final Object b() {
        return ((p4) this.f377492a.f377413a).getValue();
    }

    public final c2 c() {
        return (c2) this.f377495d.getValue();
    }

    public final Object d() {
        return this.f377494c.getValue();
    }

    public final boolean e() {
        return ((Boolean) this.f377501j.getValue()).booleanValue();
    }

    public final void f(long j16, float f16) {
        j1.u2 u2Var = this.f377497f;
        long jLongValue = ((Number) ((p4) u2Var).getValue()).longValue();
        d1 d1Var = this.f377492a;
        if (jLongValue == Long.MIN_VALUE) {
            ((p4) u2Var).setValue(Long.valueOf(j16));
            ((p4) d1Var.f377414b).setValue(Boolean.TRUE);
        }
        ((p4) this.f377498g).setValue(Boolean.FALSE);
        long jLongValue2 = j16 - ((Number) ((p4) u2Var).getValue()).longValue();
        j1.u2 u2Var2 = this.f377496e;
        ((p4) u2Var2).setValue(Long.valueOf(jLongValue2));
        ListIterator listIterator = this.f377499h.listIterator();
        boolean z16 = true;
        while (true) {
            t1.s0 s0Var = (t1.s0) listIterator;
            if (!s0Var.hasNext()) {
                break;
            }
            e2 e2Var = (e2) s0Var.next();
            boolean zBooleanValue = ((Boolean) ((p4) e2Var.f377427h).getValue()).booleanValue();
            j1.u2 u2Var3 = e2Var.f377427h;
            if (!zBooleanValue) {
                long jLongValue3 = ((Number) ((p4) u2Var2).getValue()).longValue();
                boolean z17 = f16 == 0.0f;
                j1.u2 u2Var4 = e2Var.f377428i;
                long jLongValue4 = z17 ? e2Var.b().f377667h : (long) ((jLongValue3 - ((Number) ((p4) u2Var4).getValue()).longValue()) / f16);
                ((p4) e2Var.f377430n).setValue(e2Var.b().e(jLongValue4));
                e2Var.f377431o = e2Var.b().g(jLongValue4);
                z1 z1VarB = e2Var.b();
                z1VarB.getClass();
                if (j.a(z1VarB, jLongValue4)) {
                    ((p4) u2Var3).setValue(Boolean.TRUE);
                    ((p4) u2Var4).setValue(0L);
                }
            }
            if (!((Boolean) ((p4) u2Var3).getValue()).booleanValue()) {
                z16 = false;
            }
        }
        ListIterator listIterator2 = this.f377500i.listIterator();
        while (true) {
            t1.s0 s0Var2 = (t1.s0) listIterator2;
            if (!s0Var2.hasNext()) {
                break;
            }
            k2 k2Var = (k2) s0Var2.next();
            if (!kotlin.jvm.internal.o.b(k2Var.d(), k2Var.b())) {
                k2Var.f(((Number) ((p4) u2Var2).getValue()).longValue(), f16);
            }
            if (!kotlin.jvm.internal.o.b(k2Var.d(), k2Var.b())) {
                z16 = false;
            }
        }
        if (z16) {
            ((p4) u2Var).setValue(Long.MIN_VALUE);
            ((p4) d1Var.f377413a).setValue(d());
            ((p4) u2Var2).setValue(0L);
            ((p4) d1Var.f377414b).setValue(Boolean.FALSE);
        }
    }

    public final void g(Object obj, Object obj2, long j16) {
        ((p4) this.f377497f).setValue(Long.MIN_VALUE);
        d1 d1Var = this.f377492a;
        ((p4) d1Var.f377414b).setValue(Boolean.FALSE);
        if (!e() || !kotlin.jvm.internal.o.b(b(), obj) || !kotlin.jvm.internal.o.b(d(), obj2)) {
            ((p4) d1Var.f377413a).setValue(obj);
            ((p4) this.f377494c).setValue(obj2);
            ((p4) this.f377501j).setValue(Boolean.TRUE);
            ((p4) this.f377495d).setValue(new d2(obj, obj2));
        }
        ListIterator listIterator = this.f377500i.listIterator();
        while (true) {
            t1.s0 s0Var = (t1.s0) listIterator;
            if (!s0Var.hasNext()) {
                break;
            }
            k2 k2Var = (k2) s0Var.next();
            if (k2Var.e()) {
                k2Var.g(k2Var.b(), k2Var.d(), j16);
            }
        }
        ListIterator listIterator2 = this.f377499h.listIterator();
        while (true) {
            t1.s0 s0Var2 = (t1.s0) listIterator2;
            if (!s0Var2.hasNext()) {
                this.f377502k = j16;
                return;
            }
            e2 e2Var = (e2) s0Var2.next();
            ((p4) e2Var.f377430n).setValue(e2Var.b().e(j16));
            e2Var.f377431o = e2Var.b().g(j16);
        }
    }

    public final void h(Object obj, j1.o oVar, int i16) {
        int i17;
        Object obj2 = j1.e1.f275590a;
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(-583974681);
        if ((i16 & 14) == 0) {
            i17 = (y0Var.e(obj) ? 4 : 2) | i16;
        } else {
            i17 = i16;
        }
        if ((i16 & 112) == 0) {
            i17 |= y0Var.e(this) ? 32 : 16;
        }
        if ((i17 & 91) == 18 && y0Var.v()) {
            y0Var.O();
        } else if (!e() && !kotlin.jvm.internal.o.b(d(), obj)) {
            ((p4) this.f377495d).setValue(new d2(d(), obj));
            ((p4) this.f377492a.f377413a).setValue(d());
            ((p4) this.f377494c).setValue(obj);
            if (!(((Number) ((p4) this.f377497f).getValue()).longValue() != Long.MIN_VALUE)) {
                ((p4) this.f377498g).setValue(Boolean.TRUE);
            }
            ListIterator listIterator = this.f377499h.listIterator();
            while (true) {
                t1.s0 s0Var = (t1.s0) listIterator;
                if (!s0Var.hasNext()) {
                    break;
                } else {
                    ((p4) ((e2) s0Var.next()).f377429m).setValue(Boolean.TRUE);
                }
            }
        }
        j1.e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((j1.k3) e4VarQ).f275697d = new j2(this, obj, i16);
        }
        Object obj3 = j1.e1.f275590a;
    }
}

package es0;

import j1.d5;
import j1.u2;

/* loaded from: classes12.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f223429d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a1 f223430e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ft0.c f223431f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ a1.f1 f223432g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f223433h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ u2 f223434i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ d5 f223435m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ b1 f223436n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ d5 f223437o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(long j16, a1 a1Var, ft0.c cVar, a1.f1 f1Var, float f16, u2 u2Var, d5 d5Var, b1 b1Var, d5 d5Var2) {
        super(2);
        this.f223429d = j16;
        this.f223430e = a1Var;
        this.f223431f = cVar;
        this.f223432g = f1Var;
        this.f223433h = f16;
        this.f223434i = u2Var;
        this.f223435m = d5Var;
        this.f223436n = b1Var;
        this.f223437o = d5Var2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // di5.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke(java.lang.Object r24, java.lang.Object r25) {
        /*
            r23 = this;
            r0 = r23
            r1 = r24
            j1.o r1 = (j1.o) r1
            r2 = r25
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r2 = r2 & 11
            r3 = 2
            if (r2 != r3) goto L22
            r2 = r1
            j1.y0 r2 = (j1.y0) r2
            boolean r4 = r2.v()
            if (r4 != 0) goto L1d
            goto L22
        L1d:
            r2.O()
            goto Lc4
        L22:
            java.lang.Object r2 = j1.e1.f275590a
            long r4 = r0.f223429d
            int r2 = i3.c.h(r4)
            r15 = r1
            j1.y0 r15 = (j1.y0) r15
            r1 = -412133169(0xffffffffe76f58cf, float:-1.1302838E24)
            r15.U(r1)
            boolean r1 = r15.c(r2)
            java.lang.Object r2 = r15.y()
            es0.a1 r6 = r0.f223430e
            if (r1 != 0) goto L45
            int r1 = j1.o.f275753a
            java.lang.Object r1 = j1.n.f275719a
            if (r2 != r1) goto L5a
        L45:
            int r1 = i3.c.h(r4)
            float r1 = (float) r1
            float r2 = r0.f223433h
            float r1 = r1 / r2
            float r2 = r6.f223341g
            float r4 = (float) r3
            float r2 = r2 * r4
            float r1 = r1 - r2
            i3.h r2 = new i3.h
            r2.<init>(r1)
            r15.g0(r2)
        L5a:
            i3.h r2 = (i3.h) r2
            float r1 = r2.f266497d
            r2 = 0
            r15.o(r2)
            j1.g3 r2 = es0.z0.f223601a
            i3.h r2 = new i3.h
            r2.<init>(r1)
            j1.u2 r1 = r0.f223434i
            r1.setValue(r2)
            float r2 = r6.f223341g
            r4 = 0
            r5 = 0
            z0.d2 r2 = z0.a2.b(r2, r4, r3, r5)
            z0.p r7 = z0.p.f440844a
            float r6 = r6.f223342h
            z0.e r13 = r7.g(r6)
            int r6 = v1.t.f377779a1
            v1.p r6 = v1.p.f377778d
            r7 = 1
            v1.t r16 = z0.a3.f(r6, r4, r7, r5)
            r17 = 0
            float r3 = (float) r3
            r4 = 8
            float r4 = (float) r4
            float r18 = r3 * r4
            r19 = 0
            r20 = 0
            r21 = 13
            r22 = 0
            v1.t r3 = z0.a2.i(r16, r17, r18, r19, r20, r21, r22)
            ft0.c r6 = r0.f223431f
            r7 = 0
            r8 = 0
            es0.h0 r9 = es0.h0.f223403d
            r11 = 3072(0xc00, float:4.305E-42)
            r12 = 6
            r10 = r15
            ft0.n r12 = ft0.q.a(r6, r7, r8, r9, r10, r11, r12)
            a1.f1 r7 = r0.f223432g
            r9 = 0
            r11 = 0
            r4 = 0
            es0.k0 r14 = new es0.k0
            j1.d5 r5 = r0.f223437o
            j1.d5 r6 = r0.f223435m
            es0.b1 r8 = r0.f223436n
            r14.<init>(r6, r8, r1, r5)
            r16 = 6
            r17 = 168(0xa8, float:2.35E-43)
            r6 = r3
            r8 = r2
            r10 = r13
            r13 = r4
            a1.f.b(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
        Lc4:
            oh5.f0 r1 = oh5.f0.f319900a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: es0.l0.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}

package w0;

import j1.r4;

/* loaded from: classes12.dex */
public final class l1 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y0.o f387965d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f387966e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(y0.o oVar, boolean z16) {
        super(3);
        this.f387965d = oVar;
        this.f387966e = z16;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(y0.o r4, j1.u2 r5, kotlin.coroutines.Continuation r6) {
        /*
            boolean r0 = r6 instanceof w0.j1
            if (r0 == 0) goto L13
            r0 = r6
            w0.j1 r0 = (w0.j1) r0
            int r1 = r0.f387941g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f387941g = r1
            goto L18
        L13:
            w0.j1 r0 = new w0.j1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f387940f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f387941g
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r4 = r0.f387939e
            y0.i r4 = (y0.i) r4
            java.lang.Object r5 = r0.f387938d
            j1.u2 r5 = (j1.u2) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L57
        L2f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L37:
            kotlin.ResultKt.throwOnFailure(r6)
            java.lang.Object r6 = r5.getValue()
            y0.i r6 = (y0.i) r6
            if (r6 != 0) goto L5a
            y0.i r6 = new y0.i
            r6.<init>()
            r0.f387938d = r5
            r0.f387939e = r6
            r0.f387941g = r3
            y0.p r4 = (y0.p) r4
            java.lang.Object r4 = r4.a(r6, r0)
            if (r4 != r1) goto L56
            goto L5c
        L56:
            r4 = r6
        L57:
            r5.setValue(r4)
        L5a:
            oh5.f0 r1 = oh5.f0.f319900a
        L5c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: w0.l1.a(y0.o, j1.u2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object d(j1.u2 r4, y0.o r5, kotlin.coroutines.Continuation r6) {
        /*
            boolean r0 = r6 instanceof w0.k1
            if (r0 == 0) goto L13
            r0 = r6
            w0.k1 r0 = (w0.k1) r0
            int r1 = r0.f387953f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f387953f = r1
            goto L18
        L13:
            w0.k1 r0 = new w0.k1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f387952e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f387953f
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r4 = r0.f387951d
            j1.u2 r4 = (j1.u2) r4
            kotlin.ResultKt.throwOnFailure(r6)
            goto L50
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            kotlin.ResultKt.throwOnFailure(r6)
            java.lang.Object r6 = r4.getValue()
            y0.i r6 = (y0.i) r6
            if (r6 == 0) goto L54
            y0.j r2 = new y0.j
            r2.<init>(r6)
            r0.f387951d = r4
            r0.f387953f = r3
            y0.p r5 = (y0.p) r5
            java.lang.Object r5 = r5.a(r2, r0)
            if (r5 != r1) goto L50
            goto L56
        L50:
            r5 = 0
            r4.setValue(r5)
        L54:
            oh5.f0 r1 = oh5.f0.f319900a
        L56:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: w0.l1.d(j1.u2, y0.o, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        v1.t composed = (v1.t) obj;
        ((Number) obj3).intValue();
        kotlin.jvm.internal.o.g(composed, "$this$composed");
        j1.y0 y0Var = (j1.y0) ((j1.o) obj2);
        y0Var.U(1294013553);
        y0Var.U(-492369756);
        Object objY = y0Var.y();
        int i16 = j1.o.f275753a;
        if (objY == j1.n.f275719a) {
            objY = r4.c(null, null, 2, null);
            y0Var.g0(objY);
        }
        y0Var.o(false);
        j1.u2 u2Var = (j1.u2) objY;
        y0.o oVar = this.f387965d;
        j1.c2.a(oVar, new f1(u2Var, oVar), y0Var, 0);
        boolean z16 = this.f387966e;
        j1.c2.c(Boolean.valueOf(z16), new g1(z16, u2Var, oVar, null), y0Var, 0);
        v1.t tVarA = v1.p.f377778d;
        if (z16) {
            int i17 = v1.t.f377779a1;
            tVarA = l2.x0.a(tVarA, oVar, new i1(oVar, u2Var, null));
        } else {
            int i18 = v1.t.f377779a1;
        }
        y0Var.o(false);
        return tVarA;
    }
}

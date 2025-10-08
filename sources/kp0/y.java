package kp0;

import androidx.lifecycle.b1;
import rq0.n5;

/* loaded from: classes6.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    public final n5 f293467a;

    /* renamed from: b, reason: collision with root package name */
    public final androidx.lifecycle.j0 f293468b;

    /* renamed from: c, reason: collision with root package name */
    public final androidx.lifecycle.g0 f293469c;

    public y(n5 materialService) {
        kotlin.jvm.internal.o.g(materialService, "materialService");
        this.f293467a = materialService;
        androidx.lifecycle.j0 j0Var = new androidx.lifecycle.j0(new lo0.h(new h0(null, null, null, 7, null)));
        this.f293468b = j0Var;
        this.f293469c = b1.a(j0Var, new x());
    }

    public final lo0.h a(qo0.d dVar) {
        lo0.h hVar;
        return (s.f293445a[dVar.ordinal()] != 1 || (hVar = (lo0.h) this.f293468b.getValue()) == null) ? new lo0.h(new h0(null, null, null, 7, null)) : hVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(int r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof kp0.t
            if (r0 == 0) goto L13
            r0 = r6
            kp0.t r0 = (kp0.t) r0
            int r1 = r0.f293448f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f293448f = r1
            goto L18
        L13:
            kp0.t r0 = new kp0.t
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f293446d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f293448f
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            kotlin.ResultKt.throwOnFailure(r6)
            goto L3d
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2f:
            kotlin.ResultKt.throwOnFailure(r6)
            r0.f293448f = r3
            rq0.n5 r6 = r4.f293467a
            java.lang.Object r6 = r6.R3(r5, r0)
            if (r6 != r1) goto L3d
            return r1
        L3d:
            com.tencent.maas.material.MJMaterialPack r6 = (com.tencent.maas.material.MJMaterialPack) r6
            if (r6 == 0) goto L53
            java.util.List r5 = r6.a()
            r6 = 0
            java.lang.Object r5 = ph5.n0.Y(r5, r6)
            com.tencent.maas.material.MJMaterialCategory r5 = (com.tencent.maas.material.MJMaterialCategory) r5
            if (r5 == 0) goto L53
            java.util.List r5 = r5.a()
            goto L54
        L53:
            r5 = 0
        L54:
            if (r5 != 0) goto L58
            ph5.p0 r5 = ph5.p0.f327427d
        L58:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: kp0.y.b(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(java.lang.String r8, kotlin.coroutines.Continuation r9) {
        /*
            Method dump skipped, instructions count: 212
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kp0.y.c(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d(qo0.d r6, java.lang.String r7, kotlin.coroutines.Continuation r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof kp0.v
            if (r0 == 0) goto L13
            r0 = r8
            kp0.v r0 = (kp0.v) r0
            int r1 = r0.f293458h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f293458h = r1
            goto L18
        L13:
            kp0.v r0 = new kp0.v
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.f293456f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f293458h
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r6 = r0.f293455e
            r7 = r6
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r6 = r0.f293454d
            kp0.y r6 = (kp0.y) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto L4b
        L30:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L38:
            kotlin.ResultKt.throwOnFailure(r8)
            int r6 = r6.f338341d
            r0.f293454d = r5
            r0.f293455e = r7
            r0.f293458h = r3
            java.lang.Object r8 = r5.b(r6, r0)
            if (r8 != r1) goto L4a
            return r1
        L4a:
            r6 = r5
        L4b:
            java.util.Collection r8 = (java.util.Collection) r8
            java.util.List r8 = ph5.n0.T0(r8)
            kp0.r r0 = kp0.r.f293441d
            kp0.r r0 = kp0.r.f293441d
            com.tencent.maas.material.MJMaterialInfo r0 = r0.f293442a
            r1 = r8
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            r2 = 0
            r1.add(r2, r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 10
            int r1 = ph5.d0.q(r8, r1)
            r0.<init>(r1)
            java.util.Iterator r8 = r8.iterator()
        L6d:
            boolean r1 = r8.hasNext()
            if (r1 == 0) goto L9c
            java.lang.Object r1 = r8.next()
            com.tencent.maas.material.MJMaterialInfo r1 = (com.tencent.maas.material.MJMaterialInfo) r1
            java.lang.String r2 = r1.f29674b
            boolean r2 = kotlin.jvm.internal.o.b(r2, r7)
            java.lang.String r3 = "getMaterialID(...)"
            java.lang.String r4 = r1.f29674b
            kotlin.jvm.internal.o.f(r4, r3)
            rq0.n5 r3 = r6.f293467a
            boolean r3 = r3.Q3(r4)
            if (r3 == 0) goto L91
            lo0.i r3 = lo0.i.f298887f
            goto L93
        L91:
            lo0.i r3 = lo0.i.f298885d
        L93:
            kp0.r r4 = new kp0.r
            r4.<init>(r1, r3, r2)
            r0.add(r4)
            goto L6d
        L9c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kp0.y.d(qo0.d, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object e(kp0.r r36, pq0.a0 r37, pq0.j0 r38, kotlin.coroutines.Continuation r39) {
        /*
            Method dump skipped, instructions count: 980
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kp0.y.e(kp0.r, pq0.a0, pq0.j0, kotlin.coroutines.Continuation):java.lang.Object");
    }
}

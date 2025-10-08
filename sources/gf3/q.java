package gf3;

import java.util.concurrent.ConcurrentLinkedDeque;

/* loaded from: classes7.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final oh5.g f238052a = oh5.h.a(p.f238051d);

    /* renamed from: b, reason: collision with root package name */
    public final kotlinx.coroutines.sync.d f238053b = kotlinx.coroutines.sync.l.a(false, 1, null);

    /* renamed from: c, reason: collision with root package name */
    public hf3.i f238054c;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r8v10, types: [kotlinx.coroutines.sync.d] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(hf3.i r8, kotlin.coroutines.Continuation r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof gf3.k
            if (r0 == 0) goto L13
            r0 = r9
            gf3.k r0 = (gf3.k) r0
            int r1 = r0.f238028m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f238028m = r1
            goto L18
        L13:
            gf3.k r0 = new gf3.k
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.f238026h
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f238028m
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L48
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            boolean r8 = r0.f238025g
            kotlin.ResultKt.throwOnFailure(r9)
            goto Lac
        L2e:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L36:
            java.lang.Object r8 = r0.f238024f
            kotlinx.coroutines.sync.d r8 = (kotlinx.coroutines.sync.d) r8
            java.lang.Object r2 = r0.f238023e
            hf3.i r2 = (hf3.i) r2
            java.lang.Object r6 = r0.f238022d
            gf3.q r6 = (gf3.q) r6
            kotlin.ResultKt.throwOnFailure(r9)
            r9 = r8
            r8 = r2
            goto L5f
        L48:
            kotlin.ResultKt.throwOnFailure(r9)
            kotlinx.coroutines.sync.d r9 = r7.f238053b
            r0.f238022d = r7
            r0.f238023e = r8
            r0.f238024f = r9
            r0.f238028m = r4
            kotlinx.coroutines.sync.k r9 = (kotlinx.coroutines.sync.k) r9
            java.lang.Object r2 = r9.b(r5, r0)
            if (r2 != r1) goto L5e
            return r1
        L5e:
            r6 = r7
        L5f:
            java.util.concurrent.ConcurrentLinkedDeque r2 = r6.c()     // Catch: java.lang.Throwable -> Lb1
            boolean r2 = r2.contains(r8)     // Catch: java.lang.Throwable -> Lb1
            if (r2 == 0) goto L6b
            r4 = 0
            goto L72
        L6b:
            java.util.concurrent.ConcurrentLinkedDeque r2 = r6.c()     // Catch: java.lang.Throwable -> Lb1
            r2.push(r8)     // Catch: java.lang.Throwable -> Lb1
        L72:
            kotlinx.coroutines.sync.k r9 = (kotlinx.coroutines.sync.k) r9
            r9.d(r5)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "c2c pre download now task add result:"
            r8.<init>(r9)
            r8.append(r4)
            java.lang.String r9 = ", list size: "
            r8.append(r9)
            java.util.concurrent.ConcurrentLinkedDeque r9 = r6.c()
            int r9 = r9.size()
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            java.lang.String r9 = "MicroMsg.PreloadTaskController"
            com.tencent.mm.sdk.platformtools.m2.j(r9, r8, r5)
            r0.f238022d = r5
            r0.f238023e = r5
            r0.f238024f = r5
            r0.f238025g = r4
            r0.f238028m = r3
            java.lang.Object r8 = r6.e(r0)
            if (r8 != r1) goto Lab
            return r1
        Lab:
            r8 = r4
        Lac:
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
            return r8
        Lb1:
            r8 = move-exception
            kotlinx.coroutines.sync.k r9 = (kotlinx.coroutines.sync.k) r9
            r9.d(r5)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: gf3.q.a(hf3.i, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r7v7, types: [kotlinx.coroutines.sync.d] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(java.lang.String r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof gf3.m
            if (r0 == 0) goto L13
            r0 = r8
            gf3.m r0 = (gf3.m) r0
            int r1 = r0.f238040i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f238040i = r1
            goto L18
        L13:
            gf3.m r0 = new gf3.m
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f238038g
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f238040i
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L45
            if (r2 == r4) goto L33
            if (r2 != r3) goto L2b
            kotlin.ResultKt.throwOnFailure(r8)
            goto L82
        L2b:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L33:
            java.lang.Object r7 = r0.f238037f
            kotlinx.coroutines.sync.d r7 = (kotlinx.coroutines.sync.d) r7
            java.lang.Object r2 = r0.f238036e
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r4 = r0.f238035d
            gf3.q r4 = (gf3.q) r4
            kotlin.ResultKt.throwOnFailure(r8)
            r8 = r7
            r7 = r2
            goto L5c
        L45:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.sync.d r8 = r6.f238053b
            r0.f238035d = r6
            r0.f238036e = r7
            r0.f238037f = r8
            r0.f238040i = r4
            kotlinx.coroutines.sync.k r8 = (kotlinx.coroutines.sync.k) r8
            java.lang.Object r2 = r8.b(r5, r0)
            if (r2 != r1) goto L5b
            return r1
        L5b:
            r4 = r6
        L5c:
            hf3.i r2 = r4.f238054c     // Catch: java.lang.Throwable -> L85
            if (r2 == 0) goto L6e
            jf3.a r2 = r2.f261272e     // Catch: java.lang.Throwable -> L85
            java.lang.String r2 = r2.J0()     // Catch: java.lang.Throwable -> L85
            boolean r7 = kotlin.jvm.internal.o.b(r2, r7)     // Catch: java.lang.Throwable -> L85
            if (r7 == 0) goto L6e
            r4.f238054c = r5     // Catch: java.lang.Throwable -> L85
        L6e:
            kotlinx.coroutines.sync.k r8 = (kotlinx.coroutines.sync.k) r8
            r8.d(r5)
            r0.f238035d = r5
            r0.f238036e = r5
            r0.f238037f = r5
            r0.f238040i = r3
            java.lang.Object r7 = r4.e(r0)
            if (r7 != r1) goto L82
            return r1
        L82:
            oh5.f0 r7 = oh5.f0.f319900a
            return r7
        L85:
            r7 = move-exception
            kotlinx.coroutines.sync.k r8 = (kotlinx.coroutines.sync.k) r8
            r8.d(r5)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: gf3.q.b(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final ConcurrentLinkedDeque c() {
        return (ConcurrentLinkedDeque) ((oh5.n) this.f238052a).getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof gf3.n
            if (r0 == 0) goto L13
            r0 = r6
            gf3.n r0 = (gf3.n) r0
            int r1 = r0.f238045h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f238045h = r1
            goto L18
        L13:
            gf3.n r0 = new gf3.n
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f238043f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f238045h
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 != r4) goto L30
            java.lang.Object r1 = r0.f238042e
            kotlinx.coroutines.sync.d r1 = (kotlinx.coroutines.sync.d) r1
            java.lang.Object r0 = r0.f238041d
            gf3.q r0 = (gf3.q) r0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4e
        L30:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L38:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlinx.coroutines.sync.d r6 = r5.f238053b
            r0.f238041d = r5
            r0.f238042e = r6
            r0.f238045h = r4
            kotlinx.coroutines.sync.k r6 = (kotlinx.coroutines.sync.k) r6
            java.lang.Object r0 = r6.b(r3, r0)
            if (r0 != r1) goto L4c
            return r1
        L4c:
            r0 = r5
            r1 = r6
        L4e:
            hf3.i r6 = r0.f238054c     // Catch: java.lang.Throwable -> L5e
            if (r6 == 0) goto L53
            goto L54
        L53:
            r4 = 0
        L54:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r4)     // Catch: java.lang.Throwable -> L5e
            kotlinx.coroutines.sync.k r1 = (kotlinx.coroutines.sync.k) r1
            r1.d(r3)
            return r6
        L5e:
            r6 = move-exception
            kotlinx.coroutines.sync.k r1 = (kotlinx.coroutines.sync.k) r1
            r1.d(r3)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: gf3.q.d(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object e(kotlin.coroutines.Continuation r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof gf3.o
            if (r0 == 0) goto L13
            r0 = r7
            gf3.o r0 = (gf3.o) r0
            int r1 = r0.f238050h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f238050h = r1
            goto L18
        L13:
            gf3.o r0 = new gf3.o
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.f238048f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f238050h
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L43
            if (r2 == r5) goto L3b
            if (r2 != r4) goto L33
            java.lang.Object r1 = r0.f238047e
            kotlinx.coroutines.sync.d r1 = (kotlinx.coroutines.sync.d) r1
            java.lang.Object r0 = r0.f238046d
            gf3.q r0 = (gf3.q) r0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L78
        L33:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L3b:
            java.lang.Object r2 = r0.f238046d
            gf3.q r2 = (gf3.q) r2
            kotlin.ResultKt.throwOnFailure(r7)
            goto L5d
        L43:
            kotlin.ResultKt.throwOnFailure(r7)
            java.util.concurrent.ConcurrentLinkedDeque r7 = r6.c()
            boolean r7 = r7.isEmpty()
            r7 = r7 ^ r5
            if (r7 == 0) goto La1
            r0.f238046d = r6
            r0.f238050h = r5
            java.lang.Object r7 = r6.d(r0)
            if (r7 != r1) goto L5c
            return r1
        L5c:
            r2 = r6
        L5d:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 != 0) goto Lb1
            kotlinx.coroutines.sync.d r7 = r2.f238053b
            r0.f238046d = r2
            r0.f238047e = r7
            r0.f238050h = r4
            kotlinx.coroutines.sync.k r7 = (kotlinx.coroutines.sync.k) r7
            java.lang.Object r0 = r7.b(r3, r0)
            if (r0 != r1) goto L76
            return r1
        L76:
            r1 = r7
            r0 = r2
        L78:
            java.util.concurrent.ConcurrentLinkedDeque r7 = r0.c()     // Catch: java.lang.Throwable -> L9a
            java.lang.Object r7 = r7.getLast()     // Catch: java.lang.Throwable -> L9a
            hf3.i r7 = (hf3.i) r7     // Catch: java.lang.Throwable -> L9a
            r0.f238054c = r7     // Catch: java.lang.Throwable -> L9a
            java.util.concurrent.ConcurrentLinkedDeque r7 = r0.c()     // Catch: java.lang.Throwable -> L9a
            hf3.i r2 = r0.f238054c     // Catch: java.lang.Throwable -> L9a
            r7.remove(r2)     // Catch: java.lang.Throwable -> L9a
            kotlinx.coroutines.sync.k r1 = (kotlinx.coroutines.sync.k) r1
            r1.d(r3)
            hf3.i r7 = r0.f238054c
            if (r7 == 0) goto Lb1
            r7.c()
            goto Lb1
        L9a:
            r7 = move-exception
            kotlinx.coroutines.sync.k r1 = (kotlinx.coroutines.sync.k) r1
            r1.d(r3)
            throw r7
        La1:
            java.lang.Class<we3.n> r7 = we3.n.class
            bv4.m r7 = bv4.n0.c(r7)
            we3.n r7 = (we3.n) r7
            r7.requireAccountInitialized()
            gf3.j r7 = r7.B
            r7.g()
        Lb1:
            oh5.f0 r7 = oh5.f0.f319900a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: gf3.q.e(kotlin.coroutines.Continuation):java.lang.Object");
    }
}

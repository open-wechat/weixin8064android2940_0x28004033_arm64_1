package j1;

/* loaded from: classes12.dex */
public final class a3 implements q2 {

    /* renamed from: d, reason: collision with root package name */
    public final q2 f275530d;

    /* renamed from: e, reason: collision with root package name */
    public final m2 f275531e;

    public a3(q2 frameClock) {
        kotlin.jvm.internal.o.g(frameClock, "frameClock");
        this.f275530d = frameClock;
        this.f275531e = new m2();
    }

    @Override // th5.l
    public Object fold(Object obj, di5.p operation) {
        kotlin.jvm.internal.o.g(operation, "operation");
        return operation.invoke(obj, this);
    }

    @Override // th5.l
    public th5.i get(th5.j key) {
        kotlin.jvm.internal.o.g(key, "key");
        return th5.h.a(this, key);
    }

    @Override // th5.i
    public th5.j getKey() {
        return p2.f275762d;
    }

    @Override // th5.l
    public th5.l minusKey(th5.j key) {
        kotlin.jvm.internal.o.g(key, "key");
        return th5.h.b(this, key);
    }

    @Override // th5.l
    public th5.l plus(th5.l context) {
        kotlin.jvm.internal.o.g(context, "context");
        return th5.g.a(this, context);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // j1.q2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object q(di5.l r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof j1.z2
            if (r0 == 0) goto L13
            r0 = r8
            j1.z2 r0 = (j1.z2) r0
            int r1 = r0.f275902h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f275902h = r1
            goto L18
        L13:
            j1.z2 r0 = new j1.z2
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f275900f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f275902h
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3e
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r8)
            goto L8e
        L2a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L32:
            java.lang.Object r7 = r0.f275899e
            di5.l r7 = (di5.l) r7
            java.lang.Object r2 = r0.f275898d
            j1.a3 r2 = (j1.a3) r2
            kotlin.ResultKt.throwOnFailure(r8)
            goto L7e
        L3e:
            kotlin.ResultKt.throwOnFailure(r8)
            j1.m2 r8 = r6.f275531e
            r0.f275898d = r6
            r0.f275899e = r7
            r0.f275902h = r4
            java.lang.Object r2 = r8.f275712a
            monitor-enter(r2)
            boolean r5 = r8.f275715d     // Catch: java.lang.Throwable -> L92
            monitor-exit(r2)
            if (r5 == 0) goto L54
            oh5.f0 r8 = oh5.f0.f319900a
            goto L7a
        L54:
            kotlinx.coroutines.r r2 = new kotlinx.coroutines.r
            kotlin.coroutines.Continuation r5 = uh5.f.b(r0)
            r2.<init>(r5, r4)
            r2.j()
            java.lang.Object r4 = r8.f275712a
            monitor-enter(r4)
            java.util.List r5 = r8.f275713b     // Catch: java.lang.Throwable -> L8f
            r5.add(r2)     // Catch: java.lang.Throwable -> L8f
            monitor-exit(r4)
            j1.l2 r4 = new j1.l2
            r4.<init>(r8, r2)
            r2.l(r4)
            java.lang.Object r8 = r2.i()
            if (r8 != r1) goto L78
            goto L7a
        L78:
            oh5.f0 r8 = oh5.f0.f319900a
        L7a:
            if (r8 != r1) goto L7d
            return r1
        L7d:
            r2 = r6
        L7e:
            j1.q2 r8 = r2.f275530d
            r2 = 0
            r0.f275898d = r2
            r0.f275899e = r2
            r0.f275902h = r3
            java.lang.Object r8 = r8.q(r7, r0)
            if (r8 != r1) goto L8e
            return r1
        L8e:
            return r8
        L8f:
            r7 = move-exception
            monitor-exit(r4)
            throw r7
        L92:
            r7 = move-exception
            monitor-exit(r2)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: j1.a3.q(di5.l, kotlin.coroutines.Continuation):java.lang.Object");
    }
}

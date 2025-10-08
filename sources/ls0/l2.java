package ls0;

/* loaded from: classes6.dex */
public final class l2 {

    /* renamed from: a */
    public static final l2 f299782a = new l2();

    /* renamed from: b */
    public static final kotlinx.coroutines.x0 f299783b;

    /* renamed from: c */
    public static kotlinx.coroutines.q2 f299784c;

    /* renamed from: d */
    public static final oh5.g f299785d;

    static {
        ((my2.v) ((y20.r) bv4.n0.c(y20.r.class))).sa();
        f299783b = kotlinx.coroutines.y0.b();
        f299785d = oh5.h.a(k2.f299740d);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(kotlin.coroutines.Continuation r11) {
        /*
            r10 = this;
            boolean r0 = r11 instanceof ls0.g2
            if (r0 == 0) goto L13
            r0 = r11
            ls0.g2 r0 = (ls0.g2) r0
            int r1 = r0.f299612f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f299612f = r1
            goto L18
        L13:
            ls0.g2 r0 = new ls0.g2
            r0.<init>(r10, r11)
        L18:
            java.lang.Object r11 = r0.f299610d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f299612f
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            kotlin.ResultKt.throwOnFailure(r11)
            goto L59
        L27:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L2f:
            kotlin.ResultKt.throwOnFailure(r11)
            kotlinx.coroutines.q2 r11 = ls0.l2.f299784c
            r2 = 0
            if (r11 != 0) goto L49
            kotlinx.coroutines.x0 r4 = ls0.l2.f299783b
            kotlinx.coroutines.o0 r5 = kotlinx.coroutines.p1.f293216c
            r6 = 0
            ls0.h2 r7 = new ls0.h2
            r7.<init>(r2)
            r8 = 2
            r9 = 0
            kotlinx.coroutines.q2 r11 = kotlinx.coroutines.l.d(r4, r5, r6, r7, r8, r9)
            ls0.l2.f299784c = r11
        L49:
            kotlinx.coroutines.o0 r11 = kotlinx.coroutines.p1.f293216c
            ls0.i2 r4 = new ls0.i2
            r4.<init>(r2)
            r0.f299612f = r3
            java.lang.Object r11 = kotlinx.coroutines.l.g(r11, r4, r0)
            if (r11 != r1) goto L59
            return r1
        L59:
            ns0.t r11 = ns0.t.f313988a
            java.util.concurrent.locks.ReentrantLock r0 = ns0.t.f313992e
            r0.lock()
            boolean r11 = r11.h()     // Catch: java.lang.Throwable -> L6c
            r0.unlock()
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r11)
            return r11
        L6c:
            r11 = move-exception
            r0.unlock()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: ls0.l2.a(kotlin.coroutines.Continuation):java.lang.Object");
    }
}

package bd0;

/* loaded from: classes8.dex */
public abstract class t0 {
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(java.lang.String r4, di5.l r5, kotlin.coroutines.Continuation r6) {
        /*
            boolean r0 = r6 instanceof bd0.s0
            if (r0 == 0) goto L13
            r0 = r6
            bd0.s0 r0 = (bd0.s0) r0
            int r1 = r0.f14431e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f14431e = r1
            goto L18
        L13:
            bd0.s0 r0 = new bd0.s0
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f14430d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f14431e
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Throwable -> L27
            goto L4f
        L27:
            r4 = move-exception
            goto L52
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            int r6 = bd0.u1.f14439a     // Catch: java.lang.Throwable -> L27
            int r6 = r4.length()     // Catch: java.lang.Throwable -> L27
            r2 = 127(0x7f, float:1.78E-43)
            if (r6 <= r2) goto L46
            int r6 = r4.length()     // Catch: java.lang.Throwable -> L27
            int r6 = r6 - r2
            r4.substring(r6)     // Catch: java.lang.Throwable -> L27
        L46:
            r0.f14431e = r3     // Catch: java.lang.Throwable -> L27
            java.lang.Object r6 = r5.invoke(r0)     // Catch: java.lang.Throwable -> L27
            if (r6 != r1) goto L4f
            return r1
        L4f:
            int r4 = bd0.u1.f14439a
            return r6
        L52:
            int r5 = bd0.u1.f14439a
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: bd0.t0.a(java.lang.String, di5.l, kotlin.coroutines.Continuation):java.lang.Object");
    }
}

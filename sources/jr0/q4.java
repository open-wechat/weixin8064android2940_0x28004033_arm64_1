package jr0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class q4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z7 f282851d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f282852e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q4(z7 z7Var, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f282851d = z7Var;
        this.f282852e = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q4(this.f282851d, this.f282852e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        q4 q4Var = (q4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        q4Var.invokeSuspend(f0Var);
        return f0Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008f A[Catch: all -> 0x00c8, TryCatch #0 {all -> 0x00c8, blocks: (B:3:0x0026, B:15:0x004a, B:16:0x0053, B:17:0x0059, B:18:0x0062, B:19:0x006b, B:20:0x0074, B:21:0x007d, B:22:0x0086, B:29:0x00a9, B:31:0x00ae, B:30:0x00ac, B:23:0x008f, B:24:0x0098), top: B:38:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a9 A[Catch: all -> 0x00c8, TRY_ENTER, TryCatch #0 {all -> 0x00c8, blocks: (B:3:0x0026, B:15:0x004a, B:16:0x0053, B:17:0x0059, B:18:0x0062, B:19:0x006b, B:20:0x0074, B:21:0x007d, B:22:0x0086, B:29:0x00a9, B:31:0x00ae, B:30:0x00ac, B:23:0x008f, B:24:0x0098), top: B:38:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ac A[Catch: all -> 0x00c8, TryCatch #0 {all -> 0x00c8, blocks: (B:3:0x0026, B:15:0x004a, B:16:0x0053, B:17:0x0059, B:18:0x0062, B:19:0x006b, B:20:0x0074, B:21:0x007d, B:22:0x0086, B:29:0x00a9, B:31:0x00ae, B:30:0x00ac, B:23:0x008f, B:24:0x0098), top: B:38:0x0026 }] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            uh5.a r0 = uh5.a.f373049d
            kotlin.ResultKt.throwOnFailure(r11)
            jr0.z7 r11 = r10.f282851d
            boolean r0 = r10.f282852e
            java.util.concurrent.locks.ReentrantLock r1 = jr0.z7.P1
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "doReleaseCore. state: "
            r1.<init>(r2)
            jr0.v r2 = r11.f283111s
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "MicroMsg.ShootComposingCorePlugin"
            r3 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r2, r1, r3)
            java.util.concurrent.locks.ReentrantLock r1 = r11.f283113t
            r1.lock()
            jr0.v r2 = r11.f283111s     // Catch: java.lang.Throwable -> Lc8
            int r2 = r2.ordinal()     // Catch: java.lang.Throwable -> Lc8
            if (r2 == 0) goto La1
            r4 = 1
            if (r2 == r4) goto L98
            r5 = 3
            if (r2 == r5) goto L8f
            switch(r2) {
                case 5: goto L8f;
                case 6: goto L86;
                case 7: goto L7d;
                case 8: goto L74;
                case 9: goto L6b;
                case 10: goto L62;
                case 11: goto L59;
                case 12: goto L53;
                case 13: goto L8f;
                case 14: goto L43;
                case 15: goto L3e;
                case 16: goto L39;
                default: goto L37;
            }
        L37:
            goto La7
        L39:
            r1.unlock()
            goto Lc5
        L3e:
            r1.unlock()
            goto Lc5
        L43:
            if (r0 != 0) goto L4a
            r1.unlock()
            goto Lc5
        L4a:
            jr0.n1 r2 = new jr0.n1     // Catch: java.lang.Throwable -> Lc8
            r2.<init>(r11, r3)     // Catch: java.lang.Throwable -> Lc8
            kotlinx.coroutines.l.f(r3, r2, r4, r3)     // Catch: java.lang.Throwable -> Lc8
            goto La7
        L53:
            java.lang.String r2 = "APP_MaasCoreRelease"
            r11.Q(r2, r4)     // Catch: java.lang.Throwable -> Lc8
            goto La7
        L59:
            jr0.m1 r2 = new jr0.m1     // Catch: java.lang.Throwable -> Lc8
            r2.<init>(r11, r3)     // Catch: java.lang.Throwable -> Lc8
            kotlinx.coroutines.l.f(r3, r2, r4, r3)     // Catch: java.lang.Throwable -> Lc8
            goto La7
        L62:
            jr0.l1 r2 = new jr0.l1     // Catch: java.lang.Throwable -> Lc8
            r2.<init>(r11, r3)     // Catch: java.lang.Throwable -> Lc8
            kotlinx.coroutines.l.f(r3, r2, r4, r3)     // Catch: java.lang.Throwable -> Lc8
            goto La7
        L6b:
            jr0.k1 r2 = new jr0.k1     // Catch: java.lang.Throwable -> Lc8
            r2.<init>(r11, r3)     // Catch: java.lang.Throwable -> Lc8
            kotlinx.coroutines.l.f(r3, r2, r4, r3)     // Catch: java.lang.Throwable -> Lc8
            goto La7
        L74:
            jr0.j1 r2 = new jr0.j1     // Catch: java.lang.Throwable -> Lc8
            r2.<init>(r11, r3)     // Catch: java.lang.Throwable -> Lc8
            kotlinx.coroutines.l.f(r3, r2, r4, r3)     // Catch: java.lang.Throwable -> Lc8
            goto La7
        L7d:
            jr0.h1 r2 = new jr0.h1     // Catch: java.lang.Throwable -> Lc8
            r2.<init>(r11, r3)     // Catch: java.lang.Throwable -> Lc8
            kotlinx.coroutines.l.f(r3, r2, r4, r3)     // Catch: java.lang.Throwable -> Lc8
            goto La7
        L86:
            jr0.i1 r2 = new jr0.i1     // Catch: java.lang.Throwable -> Lc8
            r2.<init>(r11, r3)     // Catch: java.lang.Throwable -> Lc8
            kotlinx.coroutines.l.f(r3, r2, r4, r3)     // Catch: java.lang.Throwable -> Lc8
            goto La7
        L8f:
            jr0.g1 r2 = new jr0.g1     // Catch: java.lang.Throwable -> Lc8
            r2.<init>(r11, r3)     // Catch: java.lang.Throwable -> Lc8
            kotlinx.coroutines.l.f(r3, r2, r4, r3)     // Catch: java.lang.Throwable -> Lc8
            goto La7
        L98:
            jr0.f1 r2 = new jr0.f1     // Catch: java.lang.Throwable -> Lc8
            r2.<init>(r11, r3)     // Catch: java.lang.Throwable -> Lc8
            kotlinx.coroutines.l.f(r3, r2, r4, r3)     // Catch: java.lang.Throwable -> Lc8
            goto La7
        La1:
            if (r0 != 0) goto La7
            r1.unlock()
            goto Lc5
        La7:
            if (r0 == 0) goto Lac
            jr0.v r2 = jr0.v.f282957v     // Catch: java.lang.Throwable -> Lc8
            goto Lae
        Lac:
            jr0.v r2 = jr0.v.f282956u     // Catch: java.lang.Throwable -> Lc8
        Lae:
            r11.j0(r2)     // Catch: java.lang.Throwable -> Lc8
            kotlinx.coroutines.x0 r4 = r11.I     // Catch: java.lang.Throwable -> Lc8
            r5 = 0
            r6 = 0
            jr0.e1 r7 = new jr0.e1     // Catch: java.lang.Throwable -> Lc8
            r7.<init>(r11, r0, r3)     // Catch: java.lang.Throwable -> Lc8
            r8 = 3
            r9 = 0
            kotlinx.coroutines.q2 r0 = kotlinx.coroutines.l.d(r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> Lc8
            r11.f283115u = r0     // Catch: java.lang.Throwable -> Lc8
            r1.unlock()
        Lc5:
            oh5.f0 r11 = oh5.f0.f319900a
            return r11
        Lc8:
            r11 = move-exception
            r1.unlock()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: jr0.q4.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

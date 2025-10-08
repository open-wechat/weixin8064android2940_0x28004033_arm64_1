package androidx.compose.ui.platform;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class x2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f6503d;

    /* renamed from: e, reason: collision with root package name */
    public Object f6504e;

    /* renamed from: f, reason: collision with root package name */
    public int f6505f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ zk5.w f6506g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x2(zk5.w wVar, Continuation continuation) {
        super(2, continuation);
        this.f6506g = wVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x2(this.f6506g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((x2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0037 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0045 A[Catch: all -> 0x007a, TryCatch #1 {all -> 0x007a, blocks: (B:16:0x003d, B:18:0x0045, B:19:0x0050, B:27:0x0067, B:29:0x006a, B:32:0x0071, B:33:0x0072, B:20:0x0051, B:22:0x005d), top: B:45:0x003d, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0073  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0038 -> B:45:0x003d). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r7.f6505f
            r2 = 1
            if (r1 == 0) goto L1f
            if (r1 != r2) goto L17
            java.lang.Object r1 = r7.f6504e
            zk5.y r1 = (zk5.y) r1
            java.lang.Object r3 = r7.f6503d
            zk5.t0 r3 = (zk5.t0) r3
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L7d
            r4 = r3
            r3 = r7
            goto L3d
        L17:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1f:
            kotlin.ResultKt.throwOnFailure(r8)
            zk5.w r3 = r7.f6506g
            zk5.y r8 = r3.iterator()     // Catch: java.lang.Throwable -> L7d
            r1 = r7
        L29:
            r1.f6503d = r3     // Catch: java.lang.Throwable -> L7d
            r1.f6504e = r8     // Catch: java.lang.Throwable -> L7d
            r1.f6505f = r2     // Catch: java.lang.Throwable -> L7d
            zk5.a r8 = (zk5.a) r8     // Catch: java.lang.Throwable -> L7d
            java.lang.Object r4 = r8.a(r1)     // Catch: java.lang.Throwable -> L7d
            if (r4 != r0) goto L38
            return r0
        L38:
            r6 = r1
            r1 = r8
            r8 = r4
            r4 = r3
            r3 = r6
        L3d:
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch: java.lang.Throwable -> L7a
            boolean r8 = r8.booleanValue()     // Catch: java.lang.Throwable -> L7a
            if (r8 == 0) goto L73
            r8 = r1
            zk5.a r8 = (zk5.a) r8     // Catch: java.lang.Throwable -> L7a
            java.lang.Object r1 = r8.b()     // Catch: java.lang.Throwable -> L7a
            oh5.f0 r1 = (oh5.f0) r1     // Catch: java.lang.Throwable -> L7a
            java.lang.Object r1 = t1.z.f360214b     // Catch: java.lang.Throwable -> L7a
            monitor-enter(r1)     // Catch: java.lang.Throwable -> L7a
            java.util.concurrent.atomic.AtomicReference r5 = t1.z.f360220h     // Catch: java.lang.Throwable -> L70
            java.lang.Object r5 = r5.get()     // Catch: java.lang.Throwable -> L70
            t1.d r5 = (t1.d) r5     // Catch: java.lang.Throwable -> L70
            java.util.Set r5 = r5.f360128h     // Catch: java.lang.Throwable -> L70
            if (r5 == 0) goto L66
            boolean r5 = r5.isEmpty()     // Catch: java.lang.Throwable -> L70
            r5 = r5 ^ r2
            if (r5 != r2) goto L66
            r5 = r2
            goto L67
        L66:
            r5 = 0
        L67:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L7a
            if (r5 == 0) goto L6d
            t1.z.a()     // Catch: java.lang.Throwable -> L7a
        L6d:
            r1 = r3
            r3 = r4
            goto L29
        L70:
            r8 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L7a
            throw r8     // Catch: java.lang.Throwable -> L7a
        L73:
            r8 = 0
            zk5.d0.a(r4, r8)
            oh5.f0 r8 = oh5.f0.f319900a
            return r8
        L7a:
            r8 = move-exception
            r3 = r4
            goto L7e
        L7d:
            r8 = move-exception
        L7e:
            throw r8     // Catch: java.lang.Throwable -> L7f
        L7f:
            r0 = move-exception
            zk5.d0.a(r3, r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.x2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

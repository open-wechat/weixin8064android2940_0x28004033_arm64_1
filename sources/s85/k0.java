package s85;

import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class k0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f353912d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f353913e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p0 f353914f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(p0 p0Var, Continuation continuation) {
        super(2, continuation);
        this.f353914f = p0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        k0 k0Var = new k0(this.f353914f, continuation);
        k0Var.f353913e = obj;
        return k0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:18:0x0040, B:23:0x0048], limit reached: 36 */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002c A[Catch: all -> 0x0046, CancellationException -> 0x005a, TryCatch #1 {CancellationException -> 0x005a, blocks: (B:6:0x0010, B:16:0x003a, B:18:0x0040, B:11:0x0026, B:13:0x002c, B:25:0x004b), top: B:35:0x0010, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004b A[Catch: all -> 0x0046, CancellationException -> 0x005a, TRY_LEAVE, TryCatch #1 {CancellationException -> 0x005a, blocks: (B:6:0x0010, B:16:0x003a, B:18:0x0040, B:11:0x0026, B:13:0x002c, B:25:0x004b), top: B:35:0x0010, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0056  */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [kotlinx.coroutines.x0] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [kotlinx.coroutines.x0] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object, kotlinx.coroutines.x0] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7, types: [kotlinx.coroutines.x0] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0037 -> B:16:0x003a). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r8.f353912d
            r2 = 0
            java.lang.String r3 = "MicroMsg.VoIPMP.CoreV2"
            r4 = 1
            if (r1 == 0) goto L1d
            if (r1 != r4) goto L15
            java.lang.Object r1 = r8.f353913e
            kotlinx.coroutines.x0 r1 = (kotlinx.coroutines.x0) r1
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L46 java.util.concurrent.CancellationException -> L5a
            r9 = r8
            goto L3a
        L15:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L1d:
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.Object r9 = r8.f353913e
            kotlinx.coroutines.x0 r9 = (kotlinx.coroutines.x0) r9
            r1 = r9
            r9 = r8
        L26:
            boolean r5 = kotlinx.coroutines.y0.h(r1)     // Catch: java.lang.Throwable -> L46 java.util.concurrent.CancellationException -> L5a
            if (r5 == 0) goto L56
            r9.f353913e = r1     // Catch: java.lang.Throwable -> L46 java.util.concurrent.CancellationException -> L5a
            r9.f353912d = r4     // Catch: java.lang.Throwable -> L46 java.util.concurrent.CancellationException -> L5a
            r5 = 300000(0x493e0, double:1.482197E-318)
            java.lang.Object r5 = kotlinx.coroutines.j1.b(r5, r9)     // Catch: java.lang.Throwable -> L46 java.util.concurrent.CancellationException -> L5a
            if (r5 != r0) goto L3a
            return r0
        L3a:
            s85.p0 r5 = r9.f353914f     // Catch: java.lang.Throwable -> L46 java.util.concurrent.CancellationException -> L5a
            de4.n r6 = r5.f353945e     // Catch: java.lang.Throwable -> L46 java.util.concurrent.CancellationException -> L5a
            if (r6 == 0) goto L48
            de4.n r7 = de4.n.MAIN_UI_CALL_END     // Catch: java.lang.Throwable -> L46 java.util.concurrent.CancellationException -> L5a
            if (r6 == r7) goto L48
            r6 = r4
            goto L49
        L46:
            r9 = move-exception
            goto L65
        L48:
            r6 = 0
        L49:
            if (r6 != 0) goto L26
            java.lang.String r6 = "Start cleaning up resources..."
            com.tencent.mm.sdk.platformtools.m2.j(r3, r6, r2)     // Catch: java.lang.Throwable -> L46 java.util.concurrent.CancellationException -> L5a
            de4.j r6 = de4.j.VOIPMP_FINISH_REASON_UNKNOWN     // Catch: java.lang.Throwable -> L46 java.util.concurrent.CancellationException -> L5a
            r5.e(r6)     // Catch: java.lang.Throwable -> L46 java.util.concurrent.CancellationException -> L5a
            goto L26
        L56:
            kotlinx.coroutines.y0.c(r1, r2)
            goto L62
        L5a:
            java.lang.String r9 = "Cleanup job canceled."
            com.tencent.mm.sdk.platformtools.m2.j(r3, r9, r2)     // Catch: java.lang.Throwable -> L46
            kotlinx.coroutines.y0.e(r1, r2, r4, r2)
        L62:
            oh5.f0 r9 = oh5.f0.f319900a
            return r9
        L65:
            kotlinx.coroutines.y0.e(r1, r2, r4, r2)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: s85.k0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

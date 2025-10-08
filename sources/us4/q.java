package us4;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import zk5.w;

/* loaded from: classes11.dex */
public final class q extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f375438d;

    /* renamed from: e, reason: collision with root package name */
    public Object f375439e;

    /* renamed from: f, reason: collision with root package name */
    public int f375440f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ w f375441g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(w wVar, Continuation continuation) {
        super(2, continuation);
        this.f375441g = wVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q(this.f375441g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0047 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0055 A[Catch: all -> 0x0077, TRY_LEAVE, TryCatch #0 {all -> 0x0077, blocks: (B:21:0x004d, B:23:0x0055), top: B:36:0x004d }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0070  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x006c -> B:17:0x0039). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r7.f375440f
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L2f
            if (r1 == r3) goto L21
            if (r1 != r2) goto L19
            java.lang.Object r1 = r7.f375439e
            zk5.y r1 = (zk5.y) r1
            java.lang.Object r4 = r7.f375438d
            zk5.t0 r4 = (zk5.t0) r4
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L7a
            r8 = r1
            goto L38
        L19:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L21:
            java.lang.Object r1 = r7.f375439e
            zk5.y r1 = (zk5.y) r1
            java.lang.Object r4 = r7.f375438d
            zk5.t0 r4 = (zk5.t0) r4
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L7a
            r5 = r4
            r4 = r7
            goto L4d
        L2f:
            kotlin.ResultKt.throwOnFailure(r8)
            zk5.w r4 = r7.f375441g
            zk5.y r8 = r4.iterator()     // Catch: java.lang.Throwable -> L7a
        L38:
            r1 = r7
        L39:
            r1.f375438d = r4     // Catch: java.lang.Throwable -> L7a
            r1.f375439e = r8     // Catch: java.lang.Throwable -> L7a
            r1.f375440f = r3     // Catch: java.lang.Throwable -> L7a
            zk5.a r8 = (zk5.a) r8     // Catch: java.lang.Throwable -> L7a
            java.lang.Object r5 = r8.a(r1)     // Catch: java.lang.Throwable -> L7a
            if (r5 != r0) goto L48
            return r0
        L48:
            r6 = r1
            r1 = r8
            r8 = r5
            r5 = r4
            r4 = r6
        L4d:
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch: java.lang.Throwable -> L77
            boolean r8 = r8.booleanValue()     // Catch: java.lang.Throwable -> L77
            if (r8 == 0) goto L70
            zk5.a r1 = (zk5.a) r1     // Catch: java.lang.Throwable -> L77
            java.lang.Object r8 = r1.b()     // Catch: java.lang.Throwable -> L77
            kotlinx.coroutines.q2 r8 = (kotlinx.coroutines.q2) r8     // Catch: java.lang.Throwable -> L77
            r4.f375438d = r5     // Catch: java.lang.Throwable -> L77
            r4.f375439e = r1     // Catch: java.lang.Throwable -> L77
            r4.f375440f = r2     // Catch: java.lang.Throwable -> L77
            kotlinx.coroutines.b3 r8 = (kotlinx.coroutines.b3) r8     // Catch: java.lang.Throwable -> L77
            java.lang.Object r8 = r8.S(r4)     // Catch: java.lang.Throwable -> L77
            if (r8 != r0) goto L6c
            return r0
        L6c:
            r8 = r1
            r1 = r4
            r4 = r5
            goto L39
        L70:
            r8 = 0
            zk5.d0.a(r5, r8)
            oh5.f0 r8 = oh5.f0.f319900a
            return r8
        L77:
            r8 = move-exception
            r4 = r5
            goto L7b
        L7a:
            r8 = move-exception
        L7b:
            throw r8     // Catch: java.lang.Throwable -> L7c
        L7c:
            r0 = move-exception
            zk5.d0.a(r4, r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: us4.q.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

package tl1;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes4.dex */
public final class q extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f365414d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zk5.w f365415e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(zk5.w wVar, Continuation continuation) {
        super(2, continuation);
        this.f365415e = wVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q(this.f365415e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:0|2|(2:29|(1:(1:6)(2:8|9))(5:10|11|30|20|(1:22)(4:28|32|16|(1:18)(4:19|30|20|(0)(0)))))(1:14)|15|32|16|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004a, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004b, code lost:
    
        r7 = r0;
        r0 = r9;
        r9 = r1;
        r1 = r7;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0038 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0047 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0058  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r8.f365414d
            java.lang.String r2 = "MicroMsg.ReliableSync.Service"
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L24
            if (r1 == r4) goto L1a
            if (r1 != r3) goto L12
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L20
            goto L2d
        L12:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L1a:
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L20
            r1 = r0
            r0 = r8
            goto L3d
        L20:
            r9 = move-exception
            r1 = r0
            r0 = r8
            goto L4f
        L24:
            kotlin.ResultKt.throwOnFailure(r9)
            r9 = 0
            java.lang.String r1 = "ReliableSync channel start receive"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r1, r9)
        L2d:
            r9 = r8
        L2e:
            zk5.w r1 = r9.f365415e     // Catch: java.lang.Throwable -> L4a
            r9.f365414d = r4     // Catch: java.lang.Throwable -> L4a
            java.lang.Object r1 = r1.n(r9)     // Catch: java.lang.Throwable -> L4a
            if (r1 != r0) goto L39
            return r0
        L39:
            r7 = r0
            r0 = r9
            r9 = r1
            r1 = r7
        L3d:
            tl1.z r9 = (tl1.z) r9     // Catch: java.lang.Throwable -> L48
            r0.f365414d = r3     // Catch: java.lang.Throwable -> L48
            java.lang.Object r9 = r9.a(r0)     // Catch: java.lang.Throwable -> L48
            if (r9 != r1) goto L58
            return r1
        L48:
            r9 = move-exception
            goto L4f
        L4a:
            r1 = move-exception
            r7 = r0
            r0 = r9
            r9 = r1
            r1 = r7
        L4f:
            r5 = 0
            java.lang.Object[] r5 = new java.lang.Object[r5]
            java.lang.String r6 = "taskChannel receive err"
            com.tencent.mm.sdk.platformtools.m2.n(r2, r9, r6, r5)
        L58:
            r9 = r0
            r0 = r1
            goto L2e
        */
        throw new UnsupportedOperationException("Method not decompiled: tl1.q.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

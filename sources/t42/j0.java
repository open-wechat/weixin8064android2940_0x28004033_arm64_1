package t42;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class j0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public long f361000d;

    /* renamed from: e, reason: collision with root package name */
    public int f361001e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f361002f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f361003g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(long j16, Continuation continuation) {
        super(2, continuation);
        this.f361003g = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        j0 j0Var = new j0(this.f361003g, continuation);
        j0Var.f361002f = obj;
        return j0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j0) create((kotlinx.coroutines.flow.k) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0061 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0066  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x005f -> B:20:0x0062). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r8.f361001e
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L2c
            if (r1 == r3) goto L20
            if (r1 != r2) goto L18
            long r4 = r8.f361000d
            java.lang.Object r1 = r8.f361002f
            kotlinx.coroutines.flow.k r1 = (kotlinx.coroutines.flow.k) r1
            kotlin.ResultKt.throwOnFailure(r9)
            r9 = r1
            r1 = r8
            goto L62
        L18:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L20:
            long r4 = r8.f361000d
            java.lang.Object r1 = r8.f361002f
            kotlinx.coroutines.flow.k r1 = (kotlinx.coroutines.flow.k) r1
            kotlin.ResultKt.throwOnFailure(r9)
            r9 = r1
            r1 = r8
            goto L53
        L2c:
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.Object r9 = r8.f361002f
            kotlinx.coroutines.flow.k r9 = (kotlinx.coroutines.flow.k) r9
            r1 = 1000(0x3e8, float:1.401E-42)
            long r4 = (long) r1
            long r6 = r8.f361003g
            long r6 = r6 / r4
            r1 = r8
        L3a:
            r4 = 0
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 >= 0) goto L66
            java.lang.Long r4 = new java.lang.Long
            r4.<init>(r6)
            r1.f361002f = r9
            r1.f361000d = r6
            r1.f361001e = r3
            java.lang.Object r4 = r9.emit(r4, r1)
            if (r4 != r0) goto L52
            return r0
        L52:
            r4 = r6
        L53:
            r1.f361002f = r9
            r1.f361000d = r4
            r1.f361001e = r2
            r6 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r6 = kotlinx.coroutines.j1.b(r6, r1)
            if (r6 != r0) goto L62
            return r0
        L62:
            r6 = -1
            long r6 = r6 + r4
            goto L3a
        L66:
            oh5.f0 r9 = oh5.f0.f319900a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: t42.j0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

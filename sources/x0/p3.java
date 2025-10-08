package x0;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class p3 extends vh5.k implements di5.p {

    /* renamed from: e, reason: collision with root package name */
    public long f418907e;

    /* renamed from: f, reason: collision with root package name */
    public int f418908f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f418909g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ l2.s f418910h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p3(l2.s sVar, Continuation continuation) {
        super(2, continuation);
        this.f418910h = sVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        p3 p3Var = new p3(this.f418910h, continuation);
        p3Var.f418909g = obj;
        return p3Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p3) create((l2.c) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0048 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0057 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0058  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0049 -> B:13:0x004f). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r9.f418908f
            r2 = 1
            if (r1 == 0) goto L1f
            if (r1 != r2) goto L17
            long r3 = r9.f418907e
            java.lang.Object r1 = r9.f418909g
            l2.c r1 = (l2.c) r1
            kotlin.ResultKt.throwOnFailure(r10)
            r4 = r3
            r3 = r1
            r1 = r0
            r0 = r9
            goto L4f
        L17:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L1f:
            kotlin.ResultKt.throwOnFailure(r10)
            java.lang.Object r10 = r9.f418909g
            l2.c r10 = (l2.c) r10
            l2.s r1 = r9.f418910h
            long r3 = r1.f295238b
            r1 = r10
            l2.o0 r1 = (l2.o0) r1
            l2.q0 r1 = r1.f295222i
            androidx.compose.ui.platform.q4 r1 = r1.f295224f
            long r5 = r1.a()
            long r3 = r3 + r5
            r1 = r10
            r10 = r9
        L38:
            r10.f418909g = r1
            r10.f418907e = r3
            r10.f418908f = r2
            di5.q r5 = x0.d4.f418702a
            l2.n r5 = l2.n.Main
            java.lang.Object r5 = x0.d4.b(r1, r5, r2, r10)
            if (r5 != r0) goto L49
            return r0
        L49:
            r8 = r0
            r0 = r10
            r10 = r5
            r4 = r3
            r3 = r1
            r1 = r8
        L4f:
            l2.s r10 = (l2.s) r10
            long r6 = r10.f295238b
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r6 < 0) goto L58
            return r10
        L58:
            r10 = r0
            r0 = r1
            r1 = r3
            r3 = r4
            goto L38
        */
        throw new UnsupportedOperationException("Method not decompiled: x0.p3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

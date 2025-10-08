package vi3;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class w3 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f382753d;

    /* renamed from: e */
    public int f382754e;

    /* renamed from: f */
    public /* synthetic */ Object f382755f;

    /* renamed from: g */
    public final /* synthetic */ y3 f382756g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w3(y3 y3Var, Continuation continuation) {
        super(2, continuation);
        this.f382756g = y3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        w3 w3Var = new w3(this.f382756g, continuation);
        w3Var.f382755f = obj;
        return w3Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0075 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x0073 -> B:45:0x0076). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r9.f382754e
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L30
            if (r1 == r3) goto L22
            if (r1 != r2) goto L1a
            java.lang.Object r1 = r9.f382753d
            kotlin.jvm.internal.f0 r1 = (kotlin.jvm.internal.f0) r1
            java.lang.Object r4 = r9.f382755f
            kotlinx.coroutines.x0 r4 = (kotlinx.coroutines.x0) r4
            kotlin.ResultKt.throwOnFailure(r10)
            r10 = r4
            r4 = r9
            goto L76
        L1a:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L22:
            java.lang.Object r1 = r9.f382753d
            kotlin.jvm.internal.f0 r1 = (kotlin.jvm.internal.f0) r1
            java.lang.Object r4 = r9.f382755f
            kotlinx.coroutines.x0 r4 = (kotlinx.coroutines.x0) r4
            kotlin.ResultKt.throwOnFailure(r10)
            r10 = r4
            r4 = r9
            goto L5d
        L30:
            kotlin.ResultKt.throwOnFailure(r10)
            java.lang.Object r10 = r9.f382755f
            kotlinx.coroutines.x0 r10 = (kotlinx.coroutines.x0) r10
            kotlin.jvm.internal.f0 r1 = new kotlin.jvm.internal.f0
            r1.<init>()
            vi3.y3 r4 = r9.f382756g
            int r4 = r4.B
            int r4 = r4 - r3
            r1.f292775d = r4
            r4 = r9
        L44:
            boolean r5 = kotlinx.coroutines.y0.h(r10)
            if (r5 == 0) goto L7d
            int r5 = r1.f292775d
            if (r5 < 0) goto L7d
            r4.f382755f = r10
            r4.f382753d = r1
            r4.f382754e = r3
            r5 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r5 = kotlinx.coroutines.j1.b(r5, r4)
            if (r5 != r0) goto L5d
            return r0
        L5d:
            kotlinx.coroutines.o0 r5 = kotlinx.coroutines.p1.f293214a
            kotlinx.coroutines.f3 r5 = kotlinx.coroutines.internal.b0.f293133a
            vi3.v3 r6 = new vi3.v3
            vi3.y3 r7 = r4.f382756g
            r8 = 0
            r6.<init>(r7, r1, r8)
            r4.f382755f = r10
            r4.f382753d = r1
            r4.f382754e = r2
            java.lang.Object r5 = kotlinx.coroutines.l.g(r5, r6, r4)
            if (r5 != r0) goto L76
            return r0
        L76:
            int r5 = r1.f292775d
            int r5 = r5 + (-1)
            r1.f292775d = r5
            goto L44
        L7d:
            oh5.f0 r10 = oh5.f0.f319900a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: vi3.w3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

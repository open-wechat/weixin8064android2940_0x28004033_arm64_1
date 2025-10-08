package f73;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class n1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f226463d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f226464e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o1 f226465f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(o1 o1Var, Continuation continuation) {
        super(2, continuation);
        this.f226465f = o1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        n1 n1Var = new n1(this.f226465f, continuation);
        n1Var.f226464e = obj;
        return n1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0065 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0066  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0063 -> B:12:0x002f). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r8.f226463d
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L27
            if (r1 == r3) goto L1d
            if (r1 != r2) goto L15
            java.lang.Object r1 = r8.f226464e
            kotlinx.coroutines.x0 r1 = (kotlinx.coroutines.x0) r1
            kotlin.ResultKt.throwOnFailure(r9)
            r9 = r1
            goto L2e
        L15:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L1d:
            java.lang.Object r1 = r8.f226464e
            kotlinx.coroutines.x0 r1 = (kotlinx.coroutines.x0) r1
            kotlin.ResultKt.throwOnFailure(r9)
            r9 = r1
            r1 = r8
            goto L59
        L27:
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.Object r9 = r8.f226464e
            kotlinx.coroutines.x0 r9 = (kotlinx.coroutines.x0) r9
        L2e:
            r1 = r8
        L2f:
            boolean r4 = kotlinx.coroutines.y0.h(r9)
            if (r4 == 0) goto L66
            kotlinx.coroutines.o0 r4 = kotlinx.coroutines.p1.f293216c
            java.lang.String r5 = "$this$logDisabled"
            kotlin.jvm.internal.o.h(r4, r5)
            sd5.f r5 = new sd5.f
            r6 = 0
            r5.<init>(r6)
            th5.l r4 = r4.plus(r5)
            f73.m1 r5 = new f73.m1
            f73.o1 r6 = r1.f226465f
            r7 = 0
            r5.<init>(r6, r7)
            r1.f226464e = r9
            r1.f226463d = r3
            java.lang.Object r4 = kotlinx.coroutines.l.g(r4, r5, r1)
            if (r4 != r0) goto L59
            return r0
        L59:
            r1.f226464e = r9
            r1.f226463d = r2
            r4 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r4 = kotlinx.coroutines.j1.b(r4, r1)
            if (r4 != r0) goto L2f
            return r0
        L66:
            oh5.f0 r9 = oh5.f0.f319900a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: f73.n1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

package kotlinx.coroutines;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class a3 extends vh5.k implements di5.p {

    /* renamed from: e, reason: collision with root package name */
    public Object f292790e;

    /* renamed from: f, reason: collision with root package name */
    public Object f292791f;

    /* renamed from: g, reason: collision with root package name */
    public int f292792g;

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f292793h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ b3 f292794i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a3(b3 b3Var, Continuation continuation) {
        super(2, continuation);
        this.f292794i = b3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        a3 a3Var = new a3(this.f292794i, continuation);
        a3Var.f292793h = obj;
        return a3Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a3) create((vk5.n) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0061  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0063 -> B:26:0x007a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0077 -> B:26:0x007a). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r7.f292792g
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L29
            if (r1 == r3) goto L25
            if (r1 != r2) goto L1d
            java.lang.Object r1 = r7.f292791f
            kotlinx.coroutines.internal.t r1 = (kotlinx.coroutines.internal.t) r1
            java.lang.Object r3 = r7.f292790e
            kotlinx.coroutines.internal.m r3 = (kotlinx.coroutines.internal.m) r3
            java.lang.Object r4 = r7.f292793h
            vk5.n r4 = (vk5.n) r4
            kotlin.ResultKt.throwOnFailure(r8)
            r8 = r7
            goto L7a
        L1d:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L25:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L7f
        L29:
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.Object r8 = r7.f292793h
            vk5.n r8 = (vk5.n) r8
            kotlinx.coroutines.b3 r1 = r7.f292794i
            java.lang.Object r1 = r1.J()
            boolean r4 = r1 instanceof kotlinx.coroutines.x
            if (r4 == 0) goto L44
            kotlinx.coroutines.x r1 = (kotlinx.coroutines.x) r1
            kotlinx.coroutines.y r1 = r1.f293345h
            r7.f292792g = r3
            r8.b(r1, r7)
            return r0
        L44:
            boolean r3 = r1 instanceof kotlinx.coroutines.j2
            if (r3 == 0) goto L7f
            kotlinx.coroutines.j2 r1 = (kotlinx.coroutines.j2) r1
            kotlinx.coroutines.g3 r1 = r1.d()
            if (r1 == 0) goto L7f
            java.lang.Object r3 = r1.l()
            kotlinx.coroutines.internal.t r3 = (kotlinx.coroutines.internal.t) r3
            r4 = r8
            r8 = r7
            r6 = r3
            r3 = r1
            r1 = r6
        L5b:
            boolean r5 = kotlin.jvm.internal.o.b(r1, r3)
            if (r5 != 0) goto L7f
            boolean r5 = r1 instanceof kotlinx.coroutines.x
            if (r5 == 0) goto L7a
            r5 = r1
            kotlinx.coroutines.x r5 = (kotlinx.coroutines.x) r5
            kotlinx.coroutines.y r5 = r5.f293345h
            r8.f292793h = r4
            r8.f292790e = r3
            r8.f292791f = r1
            r8.f292792g = r2
            r4.b(r5, r8)
            uh5.a r5 = uh5.a.f373049d
            if (r5 != r0) goto L7a
            return r0
        L7a:
            kotlinx.coroutines.internal.t r1 = r1.m()
            goto L5b
        L7f:
            oh5.f0 r8 = oh5.f0.f319900a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.a3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

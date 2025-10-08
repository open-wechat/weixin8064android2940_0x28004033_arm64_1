package com.tencent.mm.mj_template.sns.compose.widget;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class e7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f65839d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l7 f65840e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l5 f65841f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e7(l7 l7Var, l5 l5Var, Continuation continuation) {
        super(2, continuation);
        this.f65840e = l7Var;
        this.f65841f = l5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e7(this.f65840e, this.f65841f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0072 A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r8.f65839d
            oh5.f0 r2 = oh5.f0.f319900a
            com.tencent.mm.mj_template.sns.compose.widget.l5 r3 = r8.f65841f
            r4 = 1
            com.tencent.mm.mj_template.sns.compose.widget.l7 r5 = r8.f65840e
            if (r1 == 0) goto L1b
            if (r1 != r4) goto L13
            kotlin.ResultKt.throwOnFailure(r9)
            goto L73
        L13:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L1b:
            kotlin.ResultKt.throwOnFailure(r9)
            ls0.d r9 = r5.f65972l
            if (r9 == 0) goto L29
            java.lang.String r1 = r3.f65955a
            os0.k0 r9 = (os0.k0) r9
            r9.d(r1)
        L29:
            ls0.d r9 = r5.f65972l
            if (r9 == 0) goto L73
            java.lang.String r1 = r3.f65955a
            r8.f65839d = r4
            os0.k0 r9 = (os0.k0) r9
            kotlinx.coroutines.q2 r6 = r9.f321928b
            if (r6 == 0) goto L6f
            r7 = r6
            kotlinx.coroutines.a r7 = (kotlinx.coroutines.a) r7
            boolean r7 = r7.a()
            if (r7 == 0) goto L49
            java.lang.String r7 = r9.f321931e
            boolean r1 = kotlin.jvm.internal.o.b(r1, r7)
            if (r1 == 0) goto L49
            goto L4a
        L49:
            r4 = 0
        L4a:
            r1 = 0
            if (r4 == 0) goto L4e
            goto L4f
        L4e:
            r6 = r1
        L4f:
            if (r6 == 0) goto L6f
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r7 = "awaitActiveSelectTemplateJob "
            r4.<init>(r7)
            java.lang.String r9 = r9.f321931e
            r4.append(r9)
            java.lang.String r9 = r4.toString()
            java.lang.String r4 = "MaasMultiTemplate.MaasSdkUIC"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r9, r1)
            kotlinx.coroutines.b3 r6 = (kotlinx.coroutines.b3) r6
            java.lang.Object r9 = r6.S(r8)
            if (r9 != r0) goto L6f
            goto L70
        L6f:
            r9 = r2
        L70:
            if (r9 != r0) goto L73
            return r0
        L73:
            com.tencent.mm.mj_template.sns.compose.widget.a7 r9 = r5.f65979s
            if (r9 == 0) goto L7c
            java.lang.String r0 = r3.f65955a
            r9.d(r0)
        L7c:
            di5.l r9 = r5.f65970j
            java.lang.String r0 = r5.a()
            r9.invoke(r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.mj_template.sns.compose.widget.e7.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

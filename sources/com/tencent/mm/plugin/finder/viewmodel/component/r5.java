package com.tencent.mm.plugin.finder.viewmodel.component;

import kotlin.coroutines.Continuation;
import wq4.au0;

/* loaded from: classes9.dex */
public final class r5 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f127609d;

    /* renamed from: e */
    public int f127610e;

    /* renamed from: f */
    public final /* synthetic */ String f127611f;

    /* renamed from: g */
    public final /* synthetic */ au0 f127612g;

    /* renamed from: h */
    public final /* synthetic */ au0 f127613h;

    /* renamed from: i */
    public final /* synthetic */ kotlin.jvm.internal.f0 f127614i;

    /* renamed from: m */
    public final /* synthetic */ kotlin.jvm.internal.f0 f127615m;

    /* renamed from: n */
    public final /* synthetic */ s5 f127616n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r5(String str, au0 au0Var, au0 au0Var2, kotlin.jvm.internal.f0 f0Var, kotlin.jvm.internal.f0 f0Var2, s5 s5Var, Continuation continuation) {
        super(2, continuation);
        this.f127611f = str;
        this.f127612g = au0Var;
        this.f127613h = au0Var2;
        this.f127614i = f0Var;
        this.f127615m = f0Var2;
        this.f127616n = s5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r5(this.f127611f, this.f127612g, this.f127613h, this.f127614i, this.f127615m, this.f127616n, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00cd A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r10.f127610e
            r2 = 0
            com.tencent.mm.plugin.finder.viewmodel.component.s5 r3 = r10.f127616n
            r4 = 2
            r5 = 3
            r6 = 1
            if (r1 == 0) goto L30
            if (r1 == r6) goto L26
            if (r1 == r4) goto L1f
            if (r1 != r5) goto L17
            kotlin.ResultKt.throwOnFailure(r11)
            goto Lce
        L17:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L1f:
            java.lang.Object r1 = r10.f127609d
            kotlin.ResultKt.throwOnFailure(r11)
            goto Lb0
        L26:
            kotlin.ResultKt.throwOnFailure(r11)
            kotlin.Result r11 = (kotlin.Result) r11
            java.lang.Object r11 = r11.getValue()
            goto L92
        L30:
            kotlin.ResultKt.throwOnFailure(r11)
            k12.b r11 = k12.b.f285577e
            q12.a r1 = new q12.a
            com.tencent.mm.plugin.finder.ui.a3 r7 = com.tencent.mm.plugin.finder.ui.FinderCreateContactUI.f120842x1
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "FinderCreateUser_"
            r7.<init>(r8)
            long r8 = java.lang.System.nanoTime()
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            r1.<init>(r7)
            java.lang.String r7 = com.tencent.mm.plugin.finder.viewmodel.component.s5.f127728h
            java.lang.String r8 = "<set-?>"
            kotlin.jvm.internal.o.g(r7, r8)
            r1.f332204b = r7
            java.lang.String r7 = ""
            r1.f332205c = r7
            java.lang.String r7 = r10.f127611f
            kotlin.jvm.internal.o.g(r7, r8)
            r1.f332206d = r7
            wq4.au0 r7 = r10.f127612g
            r1.f332207e = r7
            wq4.au0 r7 = r10.f127613h
            r1.f332208f = r7
            kotlin.jvm.internal.f0 r7 = r10.f127614i
            int r7 = r7.f292775d
            r1.f332209g = r7
            kotlin.jvm.internal.f0 r7 = r10.f127615m
            int r7 = r7.f292775d
            r1.f332210h = r7
            r1.f332211i = r6
            r7 = 0
            r1.f332212j = r7
            wq4.t60 r8 = new wq4.t60
            r8.<init>()
            java.lang.Integer r9 = java.lang.Integer.valueOf(r5)
            r8.set(r7, r9)
            r1.f332213k = r8
            r10.f127610e = r6
            java.lang.Object r11 = r11.Y(r1, r10)
            if (r11 != r0) goto L92
            return r0
        L92:
            r1 = r11
            boolean r11 = kotlin.Result.m318isSuccessimpl(r1)
            if (r11 == 0) goto Lb0
            r11 = r1
            wq4.kv0 r11 = (wq4.kv0) r11
            kotlinx.coroutines.o0 r6 = kotlinx.coroutines.p1.f293214a
            kotlinx.coroutines.f3 r6 = kotlinx.coroutines.internal.b0.f293133a
            com.tencent.mm.plugin.finder.viewmodel.component.p5 r7 = new com.tencent.mm.plugin.finder.viewmodel.component.p5
            r7.<init>(r11, r3, r2)
            r10.f127609d = r1
            r10.f127610e = r4
            java.lang.Object r11 = kotlinx.coroutines.l.g(r6, r7, r10)
            if (r11 != r0) goto Lb0
            return r0
        Lb0:
            java.lang.Throwable r11 = kotlin.Result.m314exceptionOrNullimpl(r1)
            if (r11 == 0) goto Lce
            boolean r4 = r11 instanceof ch0.j
            if (r4 == 0) goto Lce
            kotlinx.coroutines.o0 r4 = kotlinx.coroutines.p1.f293214a
            kotlinx.coroutines.f3 r4 = kotlinx.coroutines.internal.b0.f293133a
            com.tencent.mm.plugin.finder.viewmodel.component.q5 r6 = new com.tencent.mm.plugin.finder.viewmodel.component.q5
            r6.<init>(r3, r11, r2)
            r10.f127609d = r1
            r10.f127610e = r5
            java.lang.Object r11 = kotlinx.coroutines.l.g(r4, r6, r10)
            if (r11 != r0) goto Lce
            return r0
        Lce:
            oh5.f0 r11 = oh5.f0.f319900a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.r5.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

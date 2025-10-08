package com.tencent.mm.plugin.vlog.model;

import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class y0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f165719d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b1 f165720e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(b1 b1Var, Continuation continuation) {
        super(2, continuation);
        this.f165720e = b1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y0(this.f165720e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((y0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004d A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r4.f165719d
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            kotlin.ResultKt.throwOnFailure(r5)
            goto L4e
        Ld:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L15:
            kotlin.ResultKt.throwOnFailure(r5)
            r4.f165719d = r2
            com.tencent.mm.plugin.vlog.model.b1 r5 = r4.f165720e
            boolean r1 = r5 instanceof com.tencent.mm.plugin.vlog.model.q1
            if (r1 == 0) goto L34
            com.tencent.mm.plugin.vlog.model.i1 r1 = new com.tencent.mm.plugin.vlog.model.i1
            r2 = r5
            com.tencent.mm.plugin.vlog.model.q1 r2 = (com.tencent.mm.plugin.vlog.model.q1) r2
            java.lang.String r2 = r2.f165642e
            int r5 = r5.f165499c
            r3 = 2
            r1.<init>(r2, r3, r5)
            l65.j r5 = r1.f165556l
            r5.a()
        L32:
            r5 = r1
            goto L4b
        L34:
            boolean r1 = r5 instanceof com.tencent.mm.plugin.vlog.model.o0
            if (r1 == 0) goto L4a
            com.tencent.mm.plugin.vlog.model.i1 r1 = new com.tencent.mm.plugin.vlog.model.i1
            r3 = r5
            com.tencent.mm.plugin.vlog.model.o0 r3 = (com.tencent.mm.plugin.vlog.model.o0) r3
            java.lang.String r3 = r3.f165628e
            int r5 = r5.f165499c
            r1.<init>(r3, r2, r5)
            l65.j r5 = r1.f165556l
            r5.a()
            goto L32
        L4a:
            r5 = 0
        L4b:
            if (r5 != r0) goto L4e
            return r0
        L4e:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.vlog.model.y0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

package rq0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class va extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f348437d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gb f348438e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public va(gb gbVar, Continuation continuation) {
        super(2, continuation);
        this.f348438e = gbVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new va(this.f348438e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((va) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003c  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r10.f348437d
            rq0.gb r2 = r10.f348438e
            r3 = 1
            if (r1 == 0) goto L17
            if (r1 != r3) goto Lf
            kotlin.ResultKt.throwOnFailure(r11)
            goto L2f
        Lf:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L17:
            kotlin.ResultKt.throwOnFailure(r11)
            ph5.q r11 = r2.R
            java.lang.Object r11 = r11.j()
            uq0.h0 r11 = (uq0.h0) r11
            if (r11 == 0) goto L39
            com.tencent.maas.model.time.MJTime r1 = r2.M
            r10.f348437d = r3
            java.lang.Object r11 = r11.c(r3, r1, r10)
            if (r11 != r0) goto L2f
            return r0
        L2f:
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 != r3) goto L39
            r11 = r3
            goto L3a
        L39:
            r11 = 0
        L3a:
            if (r11 != 0) goto L5b
            rq0.c5 r11 = r2.Q3()
            com.tencent.maas.model.time.MJTime r0 = com.tencent.maas.model.time.MJTime.InvalidTime
            java.lang.String r1 = "InvalidTime"
            kotlin.jvm.internal.o.f(r0, r1)
            r11.getClass()
            kotlinx.coroutines.x0 r4 = r11.getMainScope()
            r5 = 0
            r6 = 0
            rq0.z1 r7 = new rq0.z1
            r1 = 0
            r7.<init>(r3, r11, r0, r1)
            r8 = 3
            r9 = 0
            kotlinx.coroutines.l.d(r4, r5, r6, r7, r8, r9)
        L5b:
            oh5.f0 r11 = oh5.f0.f319900a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: rq0.va.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

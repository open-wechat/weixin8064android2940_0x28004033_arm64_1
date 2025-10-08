package r82;

import kotlin.coroutines.Continuation;
import wq4.sq1;

/* loaded from: classes3.dex */
public final class b0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f343136d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o2 f343137e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ sq1 f343138f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.l f343139g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(o2 o2Var, sq1 sq1Var, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f343137e = o2Var;
        this.f343138f = sq1Var;
        this.f343139g = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b0(this.f343137e, this.f343138f, this.f343139g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0046  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r5.f343136d
            r82.o2 r2 = r5.f343137e
            r3 = 1
            if (r1 == 0) goto L17
            if (r1 != r3) goto Lf
            kotlin.ResultKt.throwOnFailure(r6)
            goto L31
        Lf:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L17:
            kotlin.ResultKt.throwOnFailure(r6)
            java.lang.Class<k72.r0> r6 = k72.r0.class
            com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController r6 = r2.controller(r6)
            k72.r0 r6 = (k72.r0) r6
            if (r6 == 0) goto L34
            r5.f343136d = r3
            r1 = 0
            r3 = 7
            wq4.sq1 r4 = r5.f343138f
            java.lang.Object r6 = r6.X3(r3, r4, r1, r5)
            if (r6 != r0) goto L31
            return r0
        L31:
            wq4.gq1 r6 = (wq4.gq1) r6
            goto L35
        L34:
            r6 = 0
        L35:
            di5.l r0 = r5.f343139g
            if (r6 == 0) goto L46
            if (r0 == 0) goto L40
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            r0.invoke(r6)
        L40:
            java.lang.String r6 = "finishSing"
            r2.Q3(r6)
            goto L4d
        L46:
            if (r0 == 0) goto L4d
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            r0.invoke(r6)
        L4d:
            oh5.f0 r6 = oh5.f0.f319900a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: r82.b0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

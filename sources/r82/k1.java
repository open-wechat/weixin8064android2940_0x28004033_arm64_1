package r82;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class k1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f343241d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o2 f343242e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(o2 o2Var, Continuation continuation) {
        super(2, continuation);
        this.f343242e = o2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k1(this.f343242e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0040  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r12.f343241d
            r82.o2 r2 = r12.f343242e
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L1f
            if (r1 == r4) goto L1b
            if (r1 != r3) goto L13
            kotlin.ResultKt.throwOnFailure(r13)
            goto Lab
        L13:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L1b:
            kotlin.ResultKt.throwOnFailure(r13)
            goto L3c
        L1f:
            kotlin.ResultKt.throwOnFailure(r13)
            java.lang.Class<k72.r0> r13 = k72.r0.class
            com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController r13 = r2.controller(r13)
            r5 = r13
            k72.r0 r5 = (k72.r0) r5
            if (r5 == 0) goto Lab
            r6 = 0
            r7 = 0
            r8 = 0
            r10 = 1
            r11 = 0
            r12.f343241d = r4
            r9 = r12
            java.lang.Object r13 = k72.r0.T3(r5, r6, r7, r8, r9, r10, r11)
            if (r13 != r0) goto L3c
            return r0
        L3c:
            wq4.aq1 r13 = (wq4.aq1) r13
            if (r13 == 0) goto Lab
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r4 = "updateLocalSingInfo success, version: "
            r1.<init>(r4)
            int r4 = r13.f394996e
            r1.append(r4)
            java.lang.String r4 = " listInfo: "
            r1.append(r4)
            wq4.tq1 r4 = r13.f394995d
            r5 = 0
            if (r4 == 0) goto L64
            java.util.LinkedList r4 = r4.f410945d
            if (r4 == 0) goto L64
            int r4 = r4.size()
            java.lang.Integer r6 = new java.lang.Integer
            r6.<init>(r4)
            goto L65
        L64:
            r6 = r5
        L65:
            r1.append(r6)
            java.lang.String r1 = r1.toString()
            java.lang.String r4 = "FinderLiveKTVSingController"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r1, r5)
            wq4.tq1 r1 = r13.f394995d
            if (r1 == 0) goto L7e
            java.util.LinkedList r1 = r1.f410945d
            if (r1 == 0) goto L7e
            int r1 = r1.size()
            goto L7f
        L7e:
            r1 = 0
        L7f:
            if (r1 <= 0) goto Lab
            wq4.tq1 r13 = r13.f394995d
            java.util.LinkedList r13 = r13.f410945d
            ae2.g r1 = r2.e4()
            kotlin.jvm.internal.o.d(r13)
            java.lang.Object r4 = ph5.n0.X(r13)
            wq4.sq1 r4 = (wq4.sq1) r4
            boolean r1 = r1.G3(r4)
            if (r1 == 0) goto L99
            goto Lab
        L99:
            kotlinx.coroutines.o0 r1 = kotlinx.coroutines.p1.f293214a
            kotlinx.coroutines.f3 r1 = kotlinx.coroutines.internal.b0.f293133a
            r82.j1 r4 = new r82.j1
            r4.<init>(r2, r13, r5)
            r12.f343241d = r3
            java.lang.Object r13 = kotlinx.coroutines.l.g(r1, r4, r12)
            if (r13 != r0) goto Lab
            return r0
        Lab:
            oh5.f0 r13 = oh5.f0.f319900a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: r82.k1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

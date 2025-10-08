package y62;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class a1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f430201d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e1 f430202e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f430203f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(e1 e1Var, String str, Continuation continuation) {
        super(2, continuation);
        this.f430202e = e1Var;
        this.f430203f = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a1(this.f430202e, this.f430203f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0091  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r10.f430201d
            r2 = 2
            r3 = 1
            y62.e1 r4 = r10.f430202e
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r11)
            goto L71
        L12:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L1a:
            kotlin.ResultKt.throwOnFailure(r11)
            goto L64
        L1e:
            kotlin.ResultKt.throwOnFailure(r11)
            y62.e1.N3(r4)
            r10.f430201d = r3
            kotlinx.coroutines.r r11 = new kotlinx.coroutines.r
            kotlin.coroutines.Continuation r1 = uh5.f.b(r10)
            r11.<init>(r1, r3)
            r11.j()
            us4.n r1 = new us4.n
            r1.<init>(r11)
            oe2.p1 r5 = oe2.p1.f319052a
            fj0.d r6 = r5.e()
            oe2.z3 r7 = new oe2.z3
            com.tencent.mm.plugin.finder.storage.f40 r8 = com.tencent.mm.plugin.finder.storage.f40.f119622f
            java.lang.String r9 = r10.f430203f
            r7.<init>(r9, r8)
            oe2.o1 r8 = oe2.o1.f319036r
            ij0.i r5 = r5.h(r8)
            gj0.c r5 = r6.b(r7, r5)
            y62.y0 r6 = new y62.y0
            r6.<init>(r1, r9)
            r5.getClass()
            r5.f247285d = r6
            r5.f()
            java.lang.Object r11 = r11.i()
            if (r11 != r0) goto L64
            return r0
        L64:
            wq4.hp1 r11 = (wq4.hp1) r11
            if (r11 == 0) goto L76
            r10.f430201d = r2
            java.lang.Object r11 = r4.O3(r11, r3, r3, r10)
            if (r11 != r0) goto L71
            return r0
        L71:
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            r11.booleanValue()
        L76:
            com.tencent.mm.ui.widget.dialog.r3 r11 = r4.f430506o
            if (r11 == 0) goto L7d
            r11.dismiss()
        L7d:
            qp2.j r11 = r4.f430505n
            if (r11 == 0) goto L84
            r11.e()
        L84:
            r11 = 0
            r4.f430506o = r11
            java.lang.Class<y62.ta> r11 = y62.ta.class
            com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController r11 = r4.controller(r11)
            y62.ta r11 = (y62.ta) r11
            if (r11 == 0) goto L96
            wq4.zz1 r0 = wq4.zz1.kActionType_SetLiveRoomCoverImg
            r11.T3(r0)
        L96:
            oh5.f0 r11 = oh5.f0.f319900a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.a1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

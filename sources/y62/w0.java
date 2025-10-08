package y62;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class w0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f432028d;

    /* renamed from: e */
    public final /* synthetic */ e1 f432029e;

    /* renamed from: f */
    public final /* synthetic */ String f432030f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(e1 e1Var, String str, Continuation continuation) {
        super(2, continuation);
        this.f432029e = e1Var;
        this.f432030f = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w0(this.f432029e, this.f432030f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0061  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r5.f432028d
            r2 = 2
            r3 = 1
            y62.e1 r4 = r5.f432029e
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r6)
            goto L41
        L12:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L1a:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L34
        L1e:
            kotlin.ResultKt.throwOnFailure(r6)
            y62.e1.N3(r4)
            java.lang.String r6 = r5.f432030f
            java.lang.String r1 = "$filePath"
            kotlin.jvm.internal.o.f(r6, r1)
            r5.f432028d = r3
            java.lang.Object r6 = r4.P3(r6, r5)
            if (r6 != r0) goto L34
            return r0
        L34:
            wq4.hp1 r6 = (wq4.hp1) r6
            if (r6 == 0) goto L46
            r5.f432028d = r2
            java.lang.Object r6 = r4.O3(r6, r3, r3, r5)
            if (r6 != r0) goto L41
            return r0
        L41:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            r6.booleanValue()
        L46:
            com.tencent.mm.ui.widget.dialog.r3 r6 = r4.f430506o
            if (r6 == 0) goto L4d
            r6.dismiss()
        L4d:
            qp2.j r6 = r4.f430505n
            if (r6 == 0) goto L54
            r6.e()
        L54:
            r6 = 0
            r4.f430506o = r6
            java.lang.Class<y62.ta> r6 = y62.ta.class
            com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController r6 = r4.controller(r6)
            y62.ta r6 = (y62.ta) r6
            if (r6 == 0) goto L66
            wq4.zz1 r0 = wq4.zz1.kActionType_SetLiveRoomCoverImg
            r6.T3(r0)
        L66:
            oh5.f0 r6 = oh5.f0.f319900a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.w0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

package com.tencent.mm.plugin.account.ui;

import com.tencent.mm.plugin.account.gatewayreg.GetMobileRespData;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class z1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 f69985d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ GetMobileRespData f69986e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ GateWayMobileUI f69987f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(com.tencent.mm.ui.widget.dialog.r3 r3Var, GetMobileRespData getMobileRespData, GateWayMobileUI gateWayMobileUI, Continuation continuation) {
        super(2, continuation);
        this.f69985d = r3Var;
        this.f69986e = getMobileRespData;
        this.f69987f = gateWayMobileUI;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z1(this.f69985d, this.f69986e, this.f69987f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        z1 z1Var = (z1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        z1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0057  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            uh5.a r0 = uh5.a.f373049d
            kotlin.ResultKt.throwOnFailure(r6)
            com.tencent.mm.ui.widget.dialog.r3 r6 = r5.f69985d
            r6.dismiss()
            r6 = 0
            com.tencent.mm.plugin.account.gatewayreg.GetMobileRespData r0 = r5.f69986e
            if (r0 == 0) goto L16
            wq4.gc4 r1 = r0.f68953e
            if (r1 == 0) goto L16
            java.lang.String r1 = r1.f399793e
            goto L17
        L16:
            r1 = r6
        L17:
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L24
            int r1 = r1.length()
            if (r1 != 0) goto L22
            goto L24
        L22:
            r1 = r2
            goto L25
        L24:
            r1 = r3
        L25:
            com.tencent.mm.plugin.account.ui.GateWayMobileUI r4 = r5.f69987f
            if (r1 != 0) goto L57
            if (r0 == 0) goto L36
            com.tencent.mm.plugin.account.gatewayreg.GetMobileReqData r1 = r0.f68952d
            if (r1 == 0) goto L36
            com.tencent.mm.plugin.account.gatewayreg.GateWayRespData r1 = r1.f68950d
            if (r1 == 0) goto L36
            java.lang.String r1 = r1.f68946g
            goto L37
        L36:
            r1 = r6
        L37:
            if (r1 == 0) goto L42
            int r1 = r1.length()
            if (r1 != 0) goto L40
            goto L42
        L40:
            r1 = r2
            goto L43
        L42:
            r1 = r3
        L43:
            if (r1 != 0) goto L57
            if (r0 == 0) goto L4d
            wq4.gc4 r0 = r0.f68953e
            if (r0 == 0) goto L4d
            java.lang.String r6 = r0.f399793e
        L4d:
            if (r6 != 0) goto L51
            java.lang.String r6 = ""
        L51:
            com.tencent.mm.plugin.account.ui.l1 r0 = com.tencent.mm.plugin.account.ui.GateWayMobileUI.f69032o
            r4.M6(r6)
            goto Lbd
        L57:
            if (r0 == 0) goto L5e
            boolean r6 = r0.f68955g
            if (r6 != r3) goto L5e
            r2 = r3
        L5e:
            if (r2 == 0) goto L94
            com.tencent.mm.plugin.account.ui.l1 r6 = com.tencent.mm.plugin.account.ui.GateWayMobileUI.f69032o
            r4.getClass()
            com.tencent.mm.ui.widget.dialog.r1 r6 = new com.tencent.mm.ui.widget.dialog.r1
            r6.<init>(r4)
            r0 = 2131756005(0x7f1003e5, float:1.9142905E38)
            java.lang.String r0 = r4.getString(r0)
            r6.j(r0)
            r0 = 2131769271(0x7f1037b7, float:1.9169812E38)
            java.lang.String r0 = r4.getString(r0)
            r6.g(r0)
            com.tencent.mm.plugin.account.ui.w1 r0 = new com.tencent.mm.plugin.account.ui.w1
            r0.<init>(r4)
            r6.l(r0)
            r0 = 2131756272(0x7f1004f0, float:1.9143447E38)
            java.lang.String r0 = r4.getString(r0)
            r6.n(r0)
            r6.o()
            goto Lbd
        L94:
            com.tencent.mm.plugin.account.ui.l1 r6 = com.tencent.mm.plugin.account.ui.GateWayMobileUI.f69032o
            r4.getClass()
            com.tencent.mm.ui.widget.dialog.r1 r6 = new com.tencent.mm.ui.widget.dialog.r1
            r6.<init>(r4)
            r0 = 2131769272(0x7f1037b8, float:1.9169814E38)
            java.lang.String r0 = r4.getString(r0)
            r6.g(r0)
            com.tencent.mm.plugin.account.ui.x1 r0 = new com.tencent.mm.plugin.account.ui.x1
            r0.<init>(r4)
            r6.l(r0)
            r0 = 2131756154(0x7f10047a, float:1.9143208E38)
            java.lang.String r0 = r4.getString(r0)
            r6.n(r0)
            r6.o()
        Lbd:
            oh5.f0 r6 = oh5.f0.f319900a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.account.ui.z1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

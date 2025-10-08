package com.tencent.mm.plugin.account.ui;

import android.app.Activity;
import android.content.Intent;

/* loaded from: classes4.dex */
public final class k1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 f69647d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f69648e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Intent f69649f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(com.tencent.mm.ui.widget.dialog.r3 r3Var, Activity activity, Intent intent) {
        super(1);
        this.f69647d = r3Var;
        this.f69648e = activity;
        this.f69649f = intent;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x009c  */
    @Override // di5.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke(java.lang.Object r21) {
        /*
            r20 = this;
            r0 = r20
            r1 = r21
            com.tencent.mm.plugin.account.gatewayreg.GetMobileRespData r1 = (com.tencent.mm.plugin.account.gatewayreg.GetMobileRespData) r1
            com.tencent.mm.ui.widget.dialog.r3 r2 = r0.f69647d
            r2.dismiss()
            r2 = 0
            android.content.Intent r3 = r0.f69649f
            if (r1 == 0) goto L9c
            r4 = 0
            wq4.gc4 r5 = r1.f68953e
            if (r5 == 0) goto L18
            java.lang.String r6 = r5.f399793e
            goto L19
        L18:
            r6 = r4
        L19:
            r7 = 1
            if (r6 == 0) goto L25
            int r6 = r6.length()
            if (r6 != 0) goto L23
            goto L25
        L23:
            r6 = r2
            goto L26
        L25:
            r6 = r7
        L26:
            java.lang.String r8 = r1.f68954f
            if (r6 != 0) goto L32
            boolean r6 = wk5.n0.K(r8)
            r6 = r6 ^ r7
            if (r6 == 0) goto L32
            goto L33
        L32:
            r7 = r2
        L33:
            if (r7 != 0) goto L36
            goto L9c
        L36:
            if (r5 == 0) goto L3a
            java.lang.String r4 = r5.f399793e
        L3a:
            if (r4 != 0) goto L3e
            java.lang.String r4 = ""
        L3e:
            if (r5 == 0) goto L43
            int r5 = r5.f399794f
            goto L44
        L43:
            r5 = r2
        L44:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.Object[] r4 = new java.lang.Object[]{r4, r8, r5}
            java.lang.String r5 = "MicroMsg.GateWayMobileUI"
            java.lang.String r6 = "success start GateWayMobileUI mobile:%s ,simMobileMsgID:%s ,carrierType:%s "
            com.tencent.mm.sdk.platformtools.m2.j(r5, r6, r4)
            android.app.Activity r4 = r0.f69648e
            java.lang.Class<com.tencent.mm.plugin.account.ui.GateWayMobileUI> r5 = com.tencent.mm.plugin.account.ui.GateWayMobileUI.class
            r3.setClass(r4, r5)
            java.lang.String r4 = "IntentKey_MobileInfo"
            r3.putExtra(r4, r1)
            android.app.Activity r1 = r0.f69648e
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r4.add(r3)
            java.util.Collections.reverse(r4)
            java.lang.Object[] r6 = r4.toArray()
            java.lang.String r7 = "com/tencent/mm/plugin/account/ui/GateWayMobileUI$Companion$tryStartGateWayActivity$1"
            java.lang.String r8 = "invoke"
            java.lang.String r9 = "(Lcom/tencent/mm/plugin/account/gatewayreg/GetMobileRespData;)V"
            java.lang.String r10 = "Undefined"
            java.lang.String r11 = "startActivity"
            java.lang.String r12 = "(Landroid/content/Intent;)V"
            r5 = r1
            ie0.a.d(r5, r6, r7, r8, r9, r10, r11, r12)
            java.lang.Object r2 = r4.get(r2)
            android.content.Intent r2 = (android.content.Intent) r2
            r1.startActivity(r2)
            java.lang.String r6 = "com/tencent/mm/plugin/account/ui/GateWayMobileUI$Companion$tryStartGateWayActivity$1"
            java.lang.String r7 = "invoke"
            java.lang.String r8 = "(Lcom/tencent/mm/plugin/account/gatewayreg/GetMobileRespData;)V"
            java.lang.String r9 = "Undefined"
            java.lang.String r10 = "startActivity"
            java.lang.String r11 = "(Landroid/content/Intent;)V"
            ie0.a.f(r5, r6, r7, r8, r9, r10, r11)
            goto Ld7
        L9c:
            android.app.Activity r1 = r0.f69648e
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r4.add(r3)
            java.util.Collections.reverse(r4)
            java.lang.Object[] r13 = r4.toArray()
            java.lang.String r14 = "com/tencent/mm/plugin/account/ui/GateWayMobileUI$Companion$tryStartGateWayActivity$1"
            java.lang.String r15 = "invoke"
            java.lang.String r16 = "(Lcom/tencent/mm/plugin/account/gatewayreg/GetMobileRespData;)V"
            java.lang.String r17 = "Undefined"
            java.lang.String r18 = "startActivity"
            java.lang.String r19 = "(Landroid/content/Intent;)V"
            r12 = r1
            ie0.a.d(r12, r13, r14, r15, r16, r17, r18, r19)
            java.lang.Object r2 = r4.get(r2)
            android.content.Intent r2 = (android.content.Intent) r2
            r1.startActivity(r2)
            java.lang.String r13 = "com/tencent/mm/plugin/account/ui/GateWayMobileUI$Companion$tryStartGateWayActivity$1"
            java.lang.String r14 = "invoke"
            java.lang.String r15 = "(Lcom/tencent/mm/plugin/account/gatewayreg/GetMobileRespData;)V"
            java.lang.String r16 = "Undefined"
            java.lang.String r17 = "startActivity"
            java.lang.String r18 = "(Landroid/content/Intent;)V"
            ie0.a.f(r12, r13, r14, r15, r16, r17, r18)
        Ld7:
            oh5.f0 r1 = oh5.f0.f319900a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.account.ui.k1.invoke(java.lang.Object):java.lang.Object");
    }
}

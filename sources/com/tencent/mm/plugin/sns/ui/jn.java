package com.tencent.mm.plugin.sns.ui;

import android.view.View;

/* loaded from: classes4.dex */
public class jn implements View.OnCreateContextMenuListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsSightPlayerUI f159599d;

    public jn(SnsSightPlayerUI snsSightPlayerUI) {
        this.f159599d = snsSightPlayerUI;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0062  */
    @Override // android.view.View.OnCreateContextMenuListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreateContextMenu(android.view.ContextMenu r10, android.view.View r11, android.view.ContextMenu.ContextMenuInfo r12) {
        /*
            r9 = this;
            java.lang.String r11 = "onCreateContextMenu"
            java.lang.String r12 = "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI$13"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r11, r12)
            java.lang.Class<eo4.e> r0 = eo4.e.class
            wg0.a r0 = rg0.j1.s(r0)
            eo4.e r0 = (eo4.e) r0
            com.tencent.mm.plugin.zero.a r0 = (com.tencent.mm.plugin.zero.a) r0
            ho.j r0 = r0.b()
            java.lang.String r1 = "SIGHTCannotTransmitForFav"
            java.lang.String r0 = r0.d(r1)
            r1 = 0
            int r0 = com.tencent.mm.sdk.platformtools.x8.D1(r0, r1)
            java.lang.String r2 = "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI"
            r3 = 1
            com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI r4 = r9.f159599d
            if (r0 != 0) goto L62
            java.lang.String r0 = com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI.T6(r4)
            boolean r0 = com.tencent.mm.vfs.w6.k(r0)
            java.lang.String r5 = "access$2400"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r5, r2)
            java.lang.String r6 = r4.f157589f
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r5, r2)
            boolean r5 = com.tencent.mm.vfs.w6.k(r6)
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r0)
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r5)
            java.lang.Object[] r6 = new java.lang.Object[]{r6, r7}
            java.lang.String r7 = "MicroMsg.SnsSightPlayerUI"
            java.lang.String r8 = "config can forward sight, thumb existed %B, video existed %B"
            com.tencent.mm.sdk.platformtools.m2.j(r7, r8, r6)
            if (r0 == 0) goto L62
            if (r5 == 0) goto L62
            r0 = 2131776822(0x7f105536, float:1.9185127E38)
            java.lang.String r0 = r4.getString(r0)
            r5 = 3
            r10.add(r1, r5, r1, r0)
            r0 = r3
            goto L63
        L62:
            r0 = r1
        L63:
            java.lang.String r5 = "favorite"
            oq4.l.g(r5)
            r5 = 2131773170(0x7f1046f2, float:1.917772E38)
            java.lang.String r5 = r4.getString(r5)
            r6 = 2
            r10.add(r1, r6, r1, r5)
            if (r0 == 0) goto L96
            com.tencent.mm.autogen.events.ExDeviceHaveBindNetworkDeviceEvent r0 = new com.tencent.mm.autogen.events.ExDeviceHaveBindNetworkDeviceEvent
            r0.<init>()
            dl.d6 r5 = r0.f51489g
            java.lang.String r6 = com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI.U6(r4)
            r5.f212579c = r6
            r0.e()
            dl.e6 r0 = r0.f51490h
            boolean r0 = r0.f212685a
            if (r0 == 0) goto L96
            r0 = 2131756217(0x7f1004b9, float:1.9143335E38)
            java.lang.String r0 = r4.getString(r0)
            r5 = 4
            r10.add(r1, r5, r1, r0)
        L96:
            int r0 = com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI.Z
            java.lang.String r0 = "access$900"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r2)
            boolean r5 = r4.f157592i
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r2)
            if (r5 != 0) goto Lb2
            androidx.appcompat.app.AppCompatActivity r0 = r4.getContext()
            r2 = 2131777274(0x7f1056fa, float:1.9186044E38)
            java.lang.String r0 = r0.getString(r2)
            r10.add(r1, r3, r1, r0)
        Lb2:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r11, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.jn.onCreateContextMenu(android.view.ContextMenu, android.view.View, android.view.ContextMenu$ContextMenuInfo):void");
    }
}

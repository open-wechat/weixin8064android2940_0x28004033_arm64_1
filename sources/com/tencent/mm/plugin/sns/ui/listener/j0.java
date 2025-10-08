package com.tencent.mm.plugin.sns.ui.listener;

import android.view.View;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.f9;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class j0 extends h1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f159823d;

    public j0(i iVar) {
        this.f159823d = iVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00c2  */
    @Override // com.tencent.mm.plugin.sns.ui.listener.h1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(android.view.ContextMenu r9, android.view.View r10, android.view.ContextMenu.ContextMenuInfo r11) {
        /*
            r8 = this;
            java.lang.String r11 = "onMMCreateContextMenu"
            java.lang.String r0 = "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$31"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r11, r0)
            java.lang.Object r1 = r10.getTag()
            boolean r1 = r1 instanceof com.tencent.mm.plugin.sns.ui.f9
            if (r1 == 0) goto Le6
            java.lang.Object r10 = r10.getTag()
            com.tencent.mm.plugin.sns.ui.f9 r10 = (com.tencent.mm.plugin.sns.ui.f9) r10
            boolean r1 = r10.f158543n
            com.tencent.mm.plugin.sns.ui.listener.i r2 = r8.f159823d
            r3 = 0
            if (r1 != 0) goto L2d
            android.app.Activity r1 = com.tencent.mm.plugin.sns.ui.listener.i.s(r2)
            r4 = 2131758471(0x7f100d87, float:1.9147907E38)
            java.lang.String r1 = r1.getString(r4)
            r4 = 19
            r9.add(r3, r4, r3, r1)
        L2d:
            java.lang.Class<eo4.e> r1 = eo4.e.class
            wg0.a r1 = rg0.j1.s(r1)
            eo4.e r1 = (eo4.e) r1
            com.tencent.mm.plugin.zero.a r1 = (com.tencent.mm.plugin.zero.a) r1
            ho.j r1 = r1.b()
            java.lang.String r4 = "SIGHTCannotTransmitForFav"
            java.lang.String r1 = r1.d(r4)
            int r1 = com.tencent.mm.sdk.platformtools.x8.D1(r1, r3)
            if (r1 != 0) goto Laa
            com.tencent.mm.protocal.protobuf.TimeLineObject r1 = r10.f158530a
            wq4.r50 r1 = r1.ContentObj
            java.util.LinkedList r1 = r1.f408750h
            int r1 = r1.size()
            java.lang.String r4 = "MicroMsg.TimelineOnCreateContextMenuListener"
            if (r1 <= 0) goto La3
            com.tencent.mm.protocal.protobuf.TimeLineObject r1 = r10.f158530a
            wq4.r50 r1 = r1.ContentObj
            java.util.LinkedList r1 = r1.f408750h
            java.lang.Object r1 = r1.get(r3)
            wq4.q84 r1 = (wq4.q84) r1
            java.lang.String r5 = r1.f408099d
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = com.tencent.mm.plugin.sns.model.l4.ga()
            java.lang.String r5 = com.tencent.mm.plugin.sns.model.f6.d(r7, r5)
            r6.append(r5)
            java.lang.String r5 = pw3.x0.W(r1)
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            java.lang.String r6 = r10.f158531b
            java.lang.String r1 = com.tencent.mm.plugin.sns.model.d7.i(r6, r1)
            boolean r5 = com.tencent.mm.vfs.w6.k(r5)
            boolean r1 = com.tencent.mm.vfs.w6.k(r1)
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r5)
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r1)
            java.lang.Object[] r6 = new java.lang.Object[]{r6, r7}
            java.lang.String r7 = "config can forward sight, thumb existed %B, video existed %B"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r7, r6)
            if (r5 == 0) goto Laa
            if (r1 == 0) goto Laa
            r1 = 1
            goto Lab
        La3:
            r1 = 0
            java.lang.String r5 = "sight item had not attch."
            com.tencent.mm.sdk.platformtools.m2.s(r4, r5, r1)
        Laa:
            r1 = r3
        Lab:
            java.lang.String r4 = "favorite"
            oq4.l.g(r4)
            android.app.Activity r4 = com.tencent.mm.plugin.sns.ui.listener.i.s(r2)
            r5 = 2131773170(0x7f1046f2, float:1.917772E38)
            java.lang.String r4 = r4.getString(r5)
            r5 = 10
            r9.add(r3, r5, r3, r4)
            if (r1 == 0) goto Le6
            com.tencent.mm.autogen.events.ExDeviceHaveBindNetworkDeviceEvent r1 = new com.tencent.mm.autogen.events.ExDeviceHaveBindNetworkDeviceEvent
            r1.<init>()
            dl.d6 r4 = r1.f51489g
            java.lang.String r10 = r10.f158531b
            r4.f212579c = r10
            r1.e()
            dl.e6 r10 = r1.f51490h
            boolean r10 = r10.f212685a
            if (r10 == 0) goto Le6
            android.app.Activity r10 = com.tencent.mm.plugin.sns.ui.listener.i.s(r2)
            r1 = 2131756217(0x7f1004b9, float:1.9143335E38)
            java.lang.String r10 = r10.getString(r1)
            r1 = 18
            r9.add(r3, r1, r3, r10)
        Le6:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r11, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.listener.j0.a(android.view.ContextMenu, android.view.View, android.view.ContextMenu$ContextMenuInfo):void");
    }

    @Override // com.tencent.mm.plugin.sns.ui.listener.h1
    public boolean b(View view) {
        SnsMethodCalculate.markStartTimeMs("onbindOnSelectedView", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$31");
        if (!(view.getTag() instanceof f9)) {
            SnsMethodCalculate.markEndTimeMs("onbindOnSelectedView", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$31");
            return false;
        }
        String str = ((f9) view.getTag()).f158531b;
        this.f159823d.f159803k.c(view, str, l4.ic().J1(str).getTimeLine());
        SnsMethodCalculate.markEndTimeMs("onbindOnSelectedView", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$31");
        return true;
    }
}

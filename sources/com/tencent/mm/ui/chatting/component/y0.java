package com.tencent.mm.ui.chatting.component;

import android.view.View;

/* loaded from: classes7.dex */
public final class y0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f188356d;

    public y0(a1 a1Var) {
        this.f188356d = a1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0082  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onClick(android.view.View r11) throws android.content.res.Resources.NotFoundException {
        /*
            r10 = this;
            java.lang.String r0 = "com/tencent/mm/ui/chatting/component/ChatItemQuickSelectComponent$setDownQuickSelectViewEnable$1"
            java.lang.String r1 = "android/view/View$OnClickListener"
            java.lang.String r2 = "onClick"
            java.lang.String r3 = "(Landroid/view/View;)V"
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r4.add(r11)
            java.lang.Object[] r5 = r4.toArray()
            r4.clear()
            r4 = r10
            ie0.a.b(r0, r1, r2, r3, r4, r5)
            java.lang.String r11 = "OnClick DownQuickSelect"
            com.tencent.mm.ui.chatting.component.a1 r0 = r10.f188356d
            r0.q0(r11)
            com.tencent.mm.storage.i8 r11 = r0.f186960t
            if (r11 == 0) goto Lcc
            com.tencent.mm.storage.i8 r11 = r0.f186958r
            if (r11 != 0) goto L2c
            goto Lcc
        L2c:
            nx4.c r11 = r0.f186947d
            com.tencent.mm.ui.chatting.manager.i r11 = r11.f315255c
            java.lang.Class<hx4.w> r1 = hx4.w.class
            ym.e r11 = r11.a(r1)
            hx4.w r11 = (hx4.w) r11
            com.tencent.mm.ui.chatting.adapter.k r11 = (com.tencent.mm.ui.chatting.adapter.k) r11
            java.util.List r11 = r11.K
            kotlin.jvm.internal.o.d(r11)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.ArrayList r11 = (java.util.ArrayList) r11
            java.util.Iterator r11 = r11.iterator()
        L4a:
            boolean r3 = r11.hasNext()
            r4 = 1
            if (r3 == 0) goto L89
            java.lang.Object r3 = r11.next()
            r5 = r3
            com.tencent.mm.storage.i8 r5 = (com.tencent.mm.storage.i8) r5
            long r6 = r5.getCreateTime()
            com.tencent.mm.storage.i8 r8 = r0.f186960t
            if (r8 == 0) goto L65
            long r8 = r8.getCreateTime()
            goto L67
        L65:
            r8 = -9223372036854775808
        L67:
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 > 0) goto L82
            long r5 = r5.getCreateTime()
            com.tencent.mm.storage.i8 r7 = r0.f186958r
            if (r7 == 0) goto L78
            long r7 = r7.getCreateTime()
            goto L7d
        L78:
            r7 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
        L7d:
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 <= 0) goto L82
            goto L83
        L82:
            r4 = 0
        L83:
            if (r4 == 0) goto L4a
            r2.add(r3)
            goto L4a
        L89:
            java.util.Iterator r11 = r2.iterator()
        L8d:
            boolean r2 = r11.hasNext()
            if (r2 == 0) goto Lc1
            java.lang.Object r2 = r11.next()
            com.tencent.mm.storage.i8 r2 = (com.tencent.mm.storage.i8) r2
            nx4.c r3 = r0.f186947d
            com.tencent.mm.ui.chatting.manager.i r3 = r3.f315255c
            ym.e r3 = r3.a(r1)
            hx4.w r3 = (hx4.w) r3
            com.tencent.mm.ui.chatting.adapter.k r3 = (com.tencent.mm.ui.chatting.adapter.k) r3
            boolean r5 = r3.B0(r2)
            if (r5 == 0) goto Lbb
            long r5 = r2.getMsgId()
            java.lang.String r2 = r2.V0()
            g73.a r7 = new g73.a
            r7.<init>(r5, r2)
            r3.T0(r7)
        Lbb:
            int r2 = r0.B
            int r2 = r2 + r4
            r0.B = r2
            goto L8d
        Lc1:
            int r11 = r0.A
            int r11 = r11 + r4
            r0.A = r11
            java.lang.String r11 = "Down QuickSelect clicked"
            r0.n0(r11)
            goto Ld5
        Lcc:
            java.lang.String r11 = "without BottomCanSelect or LastSelect, should not show QuickSelectRootDown!!!"
            r0 = 0
            java.lang.String r1 = "MicroMsg.ChatItemQuickSelectComponent"
            com.tencent.mm.sdk.platformtools.m2.s(r1, r11, r0)
        Ld5:
            java.lang.String r11 = "onClick"
            java.lang.String r0 = "(Landroid/view/View;)V"
            java.lang.String r1 = "com/tencent/mm/ui/chatting/component/ChatItemQuickSelectComponent$setDownQuickSelectViewEnable$1"
            java.lang.String r2 = "android/view/View$OnClickListener"
            ie0.a.h(r10, r1, r2, r11, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.component.y0.onClick(android.view.View):void");
    }
}

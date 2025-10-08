package com.tencent.mm.ui.chatting.viewitems;

import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class oo extends a0 implements com.tencent.mm.ui.chatting.a6 {

    /* renamed from: s, reason: collision with root package name */
    public nx4.c f192005s;

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater inflater, View view) {
        kotlin.jvm.internal.o.g(inflater, "inflater");
        if (view != null && view.getTag() != null) {
            return view;
        }
        View ziVar = new zi(inflater, R.layout.x_);
        lo loVar = new lo();
        loVar.a(ziVar, false);
        ziVar.setTag(loVar);
        return ziVar;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean J() {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean K(MenuItem item, nx4.c ui6, com.tencent.mm.storage.i8 msg) {
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        if (item.getItemId() != 111) {
            return false;
        }
        qo.f192201a.b(ui6, msg);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0086  */
    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean M(tw4.g4 r8, android.view.View r9, android.view.ContextMenu.ContextMenuInfo r10, com.tencent.mm.storage.i8 r11) {
        /*
            r7 = this;
            java.lang.String r10 = "menu"
            kotlin.jvm.internal.o.g(r8, r10)
            java.lang.String r10 = "v"
            kotlin.jvm.internal.o.g(r9, r10)
            r10 = 1
            if (r11 != 0) goto Lf
            return r10
        Lf:
            java.lang.Object r0 = r9.getTag()
            java.lang.String r1 = "null cannot be cast to non-null type com.tencent.mm.ui.chatting.viewitems.ItemDataTag"
            kotlin.jvm.internal.o.e(r0, r1)
            com.tencent.mm.ui.chatting.viewitems.gt r0 = (com.tencent.mm.ui.chatting.viewitems.gt) r0
            int r0 = r0.c()
            r3 = 111(0x6f, float:1.56E-43)
            r4 = 0
            nx4.c r1 = r7.f192005s
            kotlin.jvm.internal.o.d(r1)
            android.content.res.Resources r1 = r1.q()
            r2 = 2131774172(0x7f104adc, float:1.9179752E38)
            java.lang.String r5 = r1.getString(r2)
            r6 = 2131690993(0x7f0f05f1, float:1.9011045E38)
            r1 = r8
            r2 = r0
            r1.c(r2, r3, r4, r5, r6)
            r1 = 116(0x74, float:1.63E-43)
            r8.removeItem(r1)
            int r1 = r11.S0()
            r2 = 2
            if (r1 == r2) goto L52
            int r1 = r11.S0()
            r2 = 3
            if (r1 == r2) goto L52
            int r1 = r11.k2()
            if (r1 != r10) goto L86
        L52:
            nx4.c r1 = r7.f192005s
            boolean r1 = com.tencent.mm.ui.chatting.viewitems.a0.H(r11, r1)
            if (r1 == 0) goto L86
            java.lang.String r11 = r11.V0()
            boolean r11 = com.tencent.mm.ui.chatting.viewitems.a0.F(r11)
            if (r11 == 0) goto L86
            nx4.c r11 = r7.f192005s
            kotlin.jvm.internal.o.d(r11)
            boolean r11 = r11.y()
            if (r11 != 0) goto L86
            r3 = 123(0x7b, float:1.72E-43)
            r4 = 0
            android.content.Context r9 = r9.getContext()
            r11 = 2131758480(0x7f100d90, float:1.9147925E38)
            java.lang.String r5 = r9.getString(r11)
            r6 = 2131690959(0x7f0f05cf, float:1.9010976E38)
            r1 = r8
            r2 = r0
            r1.c(r2, r3, r4, r5, r6)
            goto La9
        L86:
            nx4.c r11 = r7.f192005s
            if (r11 == 0) goto La9
            kotlin.jvm.internal.o.d(r11)
            boolean r11 = r11.D()
            if (r11 != 0) goto La9
            r3 = 100
            r4 = 0
            android.content.Context r9 = r9.getContext()
            r11 = 2131758464(0x7f100d80, float:1.9147893E38)
            java.lang.String r5 = r9.getString(r11)
            r6 = 2131690788(0x7f0f0524, float:1.901063E38)
            r1 = r8
            r2 = r0
            r1.c(r2, r3, r4, r5, r6)
        La9:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.oo.M(tw4.g4, android.view.View, android.view.ContextMenu$ContextMenuInfo, com.tencent.mm.storage.i8):boolean");
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View v16, nx4.c ui6, com.tencent.mm.storage.i8 msg) {
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.a6
    public void a(View v16, nx4.c ui6, com.tencent.mm.storage.i8 msg) {
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        if (msg.J0() == 1 && msg.getType() == 67) {
            msg.unsetOmittedFailResend();
            ((com.tencent.mm.storage.k8) nt0.n8.b().v()).vb(msg.getMsgId(), msg, true);
            com.tencent.mm.ui.chatting.component.cf cfVar = (com.tencent.mm.ui.chatting.component.cf) ((hx4.c1) ui6.f315255c.a(hx4.c1.class));
            cfVar.getClass();
            if (msg.N2()) {
                if (!kotlin.jvm.internal.o.b(cfVar.f186947d.v(), "medianote")) {
                    ((lv0.b0) nt0.n8.b().x()).f(new lv0.n(msg.V0(), msg.P0()));
                }
                com.tencent.mm.ui.chatting.fb.b(msg);
                cfVar.f186947d.H(true);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0049  */
    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void j(com.tencent.mm.ui.chatting.viewitems.g0 r9, nx4.c r10, com.tencent.mm.storage.i8 r11, java.lang.String r12) {
        /*
            r8 = this;
            java.lang.String r0 = "tag"
            kotlin.jvm.internal.o.g(r9, r0)
            java.lang.String r0 = "ui"
            kotlin.jvm.internal.o.g(r10, r0)
            java.lang.String r0 = "msg"
            kotlin.jvm.internal.o.g(r11, r0)
            java.lang.String r0 = "userName"
            kotlin.jvm.internal.o.g(r12, r0)
            r8.f192005s = r10
            r2 = r9
            com.tencent.mm.ui.chatting.viewitems.lo r2 = (com.tencent.mm.ui.chatting.viewitems.lo) r2
            android.view.View r9 = r2.clickArea
            int r12 = r2.f191744f
            r2.resetChatBubbleWidth(r9, r12)
            java.lang.Class<mx0.y> r9 = mx0.y.class
            bv4.m r9 = bv4.n0.c(r9)
            mx0.y r9 = (mx0.y) r9
            java.lang.String r12 = r11.j()
            ox0.t1 r9 = (ox0.t1) r9
            r9.getClass()
            nx0.j0 r9 = nx0.n0.a(r12)
            r12 = 0
            r0 = 1
            if (r9 == 0) goto L49
            java.lang.String r1 = r9.f315050a
            int r1 = r1.length()
            if (r1 != 0) goto L46
            r1 = r0
            goto L47
        L46:
            r1 = r12
        L47:
            if (r1 == 0) goto L51
        L49:
            r1 = 0
            java.lang.String r3 = "MicroMsg.ChattingItemOpenIMKefuNameCard"
            java.lang.String r4 = "fillingOpenIMKefuCard content invalid"
            com.tencent.mm.sdk.platformtools.m2.e(r3, r4, r1)
        L51:
            com.tencent.mm.ui.chatting.viewitems.po r1 = com.tencent.mm.ui.chatting.viewitems.qo.f192201a
            r1.a(r10, r9, r2)
            android.view.View r1 = r2.clickArea
            com.tencent.mm.ui.chatting.viewitems.gt r3 = new com.tencent.mm.ui.chatting.viewitems.gt
            boolean r4 = r10.B()
            if (r9 == 0) goto L64
            java.lang.String r5 = r9.f315050a
            if (r5 != 0) goto L66
        L64:
            java.lang.String r5 = ""
        L66:
            r3.<init>(r11, r4, r2, r5)
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>()
            java.lang.String r9 = r9.f315056g
            java.lang.String r5 = "kefu_card_ticket"
            r4.putString(r5, r9)
            r3.f191143J = r4
            r1.setTag(r3)
            android.view.View r9 = r2.clickArea
            com.tencent.mm.ui.chatting.viewitems.mo r1 = new com.tencent.mm.ui.chatting.viewitems.mo
            r1.<init>(r10)
            r9.setOnClickListener(r1)
            android.view.View r9 = r2.clickArea
            com.tencent.mm.ui.chatting.viewitems.q0 r1 = r8.q(r10)
            r9.setOnLongClickListener(r1)
            android.view.View r9 = r2.clickArea
            com.tencent.mm.ui.chatting.manager.i r1 = r10.f315255c
            java.lang.Class<hx4.w> r3 = hx4.w.class
            ym.e r1 = r1.a(r3)
            hx4.w r1 = (hx4.w) r1
            com.tencent.mm.ui.chatting.adapter.k r1 = (com.tencent.mm.ui.chatting.adapter.k) r1
            com.tencent.mm.ui.chatting.t5 r1 = r1.f186784s1
            r9.setOnTouchListener(r1)
            int r9 = r11.S0()
            r1 = 2
            if (r9 >= r1) goto La8
            r12 = r0
        La8:
            r8.V(r2, r12, r0)
            java.lang.String r4 = r10.r()
            boolean r5 = r10.B()
            r1 = r8
            r3 = r11
            r6 = r10
            r7 = r8
            r1.R(r2, r3, r4, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.oo.j(com.tencent.mm.ui.chatting.viewitems.g0, nx4.c, com.tencent.mm.storage.i8, java.lang.String):void");
    }
}

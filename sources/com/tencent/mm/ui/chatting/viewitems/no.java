package com.tencent.mm.ui.chatting.viewitems;

import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class no extends a0 {

    /* renamed from: s, reason: collision with root package name */
    public nx4.c f191904s;

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater inflater, View view) {
        kotlin.jvm.internal.o.g(inflater, "inflater");
        if (view != null && view.getTag() != null) {
            return view;
        }
        View ziVar = new zi(inflater, R.layout.f44624vq);
        lo loVar = new lo();
        loVar.a(ziVar, true);
        ziVar.setTag(loVar);
        return ziVar;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return false;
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

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(tw4.g4 menu, View v16, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 i8Var) {
        kotlin.jvm.internal.o.g(menu, "menu");
        kotlin.jvm.internal.o.g(v16, "v");
        if (i8Var == null) {
            return true;
        }
        Object tag = v16.getTag();
        kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.ui.chatting.viewitems.ItemDataTag");
        int iC = ((gt) tag).c();
        nx4.c cVar = this.f191904s;
        kotlin.jvm.internal.o.d(cVar);
        menu.c(iC, 111, 0, cVar.q().getString(R.string.f48634i24), R.raw.icons_filled_share);
        menu.removeItem(116);
        nx4.c cVar2 = this.f191904s;
        if (cVar2 != null) {
            kotlin.jvm.internal.o.d(cVar2);
            if (!cVar2.D()) {
                menu.c(iC, 100, 0, v16.getContext().getString(R.string.b3p), R.raw.icons_filled_delete);
            }
        }
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View v16, nx4.c ui6, com.tencent.mm.storage.i8 msg) {
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0046  */
    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void j(com.tencent.mm.ui.chatting.viewitems.g0 r5, nx4.c r6, com.tencent.mm.storage.i8 r7, java.lang.String r8) {
        /*
            r4 = this;
            java.lang.String r0 = "tag"
            kotlin.jvm.internal.o.g(r5, r0)
            java.lang.String r0 = "ui"
            kotlin.jvm.internal.o.g(r6, r0)
            java.lang.String r0 = "msg"
            kotlin.jvm.internal.o.g(r7, r0)
            java.lang.String r0 = "userName"
            kotlin.jvm.internal.o.g(r8, r0)
            r4.f191904s = r6
            com.tencent.mm.ui.chatting.viewitems.lo r5 = (com.tencent.mm.ui.chatting.viewitems.lo) r5
            android.view.View r8 = r5.clickArea
            int r0 = r5.f191744f
            r5.resetChatBubbleWidth(r8, r0)
            java.lang.Class<mx0.y> r8 = mx0.y.class
            bv4.m r8 = bv4.n0.c(r8)
            mx0.y r8 = (mx0.y) r8
            java.lang.String r0 = r7.j()
            ox0.t1 r8 = (ox0.t1) r8
            r8.getClass()
            nx0.j0 r8 = nx0.n0.a(r0)
            if (r8 == 0) goto L46
            java.lang.String r0 = r8.f315050a
            int r0 = r0.length()
            if (r0 != 0) goto L43
            r0 = 1
            goto L44
        L43:
            r0 = 0
        L44:
            if (r0 == 0) goto L4e
        L46:
            r0 = 0
            java.lang.String r1 = "MicroMsg.ChattingItemOpenIMKefuNameCard"
            java.lang.String r2 = "fillingOpenIMKefuCard content invalid"
            com.tencent.mm.sdk.platformtools.m2.e(r1, r2, r0)
        L4e:
            com.tencent.mm.ui.chatting.viewitems.po r0 = com.tencent.mm.ui.chatting.viewitems.qo.f192201a
            r0.a(r6, r8, r5)
            android.view.View r0 = r5.clickArea
            com.tencent.mm.ui.chatting.viewitems.gt r1 = new com.tencent.mm.ui.chatting.viewitems.gt
            boolean r2 = r6.B()
            if (r8 == 0) goto L61
            java.lang.String r3 = r8.f315050a
            if (r3 != 0) goto L63
        L61:
            java.lang.String r3 = ""
        L63:
            r1.<init>(r7, r2, r5, r3)
            android.os.Bundle r7 = new android.os.Bundle
            r7.<init>()
            java.lang.String r8 = r8.f315056g
            java.lang.String r2 = "kefu_card_ticket"
            r7.putString(r2, r8)
            r1.f191143J = r7
            r0.setTag(r1)
            android.view.View r7 = r5.clickArea
            com.tencent.mm.ui.chatting.viewitems.mo r8 = new com.tencent.mm.ui.chatting.viewitems.mo
            r8.<init>(r6)
            r7.setOnClickListener(r8)
            android.view.View r7 = r5.clickArea
            com.tencent.mm.ui.chatting.viewitems.q0 r8 = r4.q(r6)
            r7.setOnLongClickListener(r8)
            android.view.View r5 = r5.clickArea
            com.tencent.mm.ui.chatting.manager.i r6 = r6.f315255c
            java.lang.Class<hx4.w> r7 = hx4.w.class
            ym.e r6 = r6.a(r7)
            hx4.w r6 = (hx4.w) r6
            com.tencent.mm.ui.chatting.adapter.k r6 = (com.tencent.mm.ui.chatting.adapter.k) r6
            com.tencent.mm.ui.chatting.t5 r6 = r6.f186784s1
            r5.setOnTouchListener(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.no.j(com.tencent.mm.ui.chatting.viewitems.g0, nx4.c, com.tencent.mm.storage.i8, java.lang.String):void");
    }
}

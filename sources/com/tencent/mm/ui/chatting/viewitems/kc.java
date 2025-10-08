package com.tencent.mm.ui.chatting.viewitems;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.transmit.MsgRetransmitUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class kc extends a0 {

    /* renamed from: s, reason: collision with root package name */
    public nx4.c f191637s;

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if (view != null && view.getTag() != null) {
            return view;
        }
        View ziVar = new zi(layoutInflater, R.layout.f44661ww);
        ic icVar = new ic();
        icVar.a(ziVar, true);
        ziVar.setTag(icVar);
        return ziVar;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean K(MenuItem menuItem, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        if (menuItem.getItemId() != 111) {
            return false;
        }
        Intent intent = new Intent(cVar.g(), (Class<?>) MsgRetransmitUI.class);
        intent.putExtra("Retr_Msg_content", nt0.g9.l(cVar.B(), i8Var.j(), i8Var.J0()));
        intent.putExtra("Retr_Msg_Type", 2);
        intent.putExtra("Retr_Msg_Id", i8Var.getMsgId());
        intent.putExtra("Retr_MsgTalker", i8Var.V0());
        intent.putExtra("scene_from", 17);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(cVar, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgLocationShare$ChattingItemAppMsgLocationShareTo", "onContextItemSelected", "(Landroid/view/MenuItem;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        cVar.W((Intent) arrayList.get(0));
        ie0.a.f(cVar, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgLocationShare$ChattingItemAppMsgLocationShareTo", "onContextItemSelected", "(Landroid/view/MenuItem;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0068  */
    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean M(tw4.g4 r8, android.view.View r9, android.view.ContextMenu.ContextMenuInfo r10, com.tencent.mm.storage.i8 r11) {
        /*
            r7 = this;
            java.lang.Object r10 = r9.getTag()
            com.tencent.mm.ui.chatting.viewitems.gt r10 = (com.tencent.mm.ui.chatting.viewitems.gt) r10
            int r10 = r10.c()
            nx4.c r0 = r7.f191637s
            boolean r0 = r0.B()
            java.lang.String r1 = r11.j()
            int r2 = r11.J0()
            java.lang.String r0 = nt0.g9.l(r0, r1, r2)
            com.tencent.mm.pluginsdk.model.app.t0.r(r0)
            nx4.c r0 = r7.f191637s
            boolean r0 = r0.B()
            java.lang.String r1 = r11.j()
            int r2 = r11.J0()
            java.lang.String r0 = nt0.g9.l(r0, r1, r2)
            rn0.q r0 = rn0.q.u(r0)
            java.lang.Class<ds.i0> r1 = ds.i0.class
            bv4.m r1 = bv4.n0.c(r1)
            ds.i0 r1 = (ds.i0) r1
            java.lang.String r2 = r0.f347415d
            cs.c r1 = (cs.c) r1
            r1.getClass()
            r1 = 0
            com.tencent.mm.pluginsdk.model.app.m r2 = com.tencent.mm.pluginsdk.model.app.w.i(r2, r1, r1)
            java.lang.String r3 = "favorite"
            oq4.l.g(r3)
            if (r2 == 0) goto L56
            boolean r2 = r2.k()
            if (r2 != 0) goto L78
        L56:
            int r0 = r0.f347435i
            r2 = 10
            if (r0 == r2) goto L68
            r2 = 13
            if (r0 == r2) goto L68
            r2 = 20
            if (r0 == r2) goto L68
            switch(r0) {
                case 1: goto L68;
                case 2: goto L68;
                case 3: goto L68;
                case 4: goto L68;
                case 5: goto L68;
                case 6: goto L68;
                default: goto L67;
            }
        L67:
            goto L78
        L68:
            android.content.Context r0 = r9.getContext()
            r2 = 2131773170(0x7f1046f2, float:1.917772E38)
            java.lang.String r0 = r0.getString(r2)
            r2 = 116(0x74, float:1.63E-43)
            r8.add(r10, r2, r1, r0)
        L78:
            boolean r0 = r11.w2()
            r6 = 1
            if (r0 != 0) goto Lc1
            boolean r0 = r11.O2()
            if (r0 == 0) goto Lc1
            int r0 = r11.S0()
            r1 = 2
            if (r0 == r1) goto L99
            int r0 = r11.S0()
            r1 = 3
            if (r0 == r1) goto L99
            int r0 = r11.k2()
            if (r0 != r6) goto Lc1
        L99:
            nx4.c r0 = r7.f191637s
            boolean r0 = com.tencent.mm.ui.chatting.viewitems.a0.H(r11, r0)
            if (r0 == 0) goto Lc1
            java.lang.String r11 = r11.V0()
            boolean r11 = com.tencent.mm.ui.chatting.viewitems.a0.F(r11)
            if (r11 == 0) goto Lc1
            r2 = 123(0x7b, float:1.72E-43)
            r3 = 0
            android.content.Context r9 = r9.getContext()
            r11 = 2131758480(0x7f100d90, float:1.9147925E38)
            java.lang.String r4 = r9.getString(r11)
            r5 = 2131690959(0x7f0f05cf, float:1.9010976E38)
            r0 = r8
            r1 = r10
            r0.c(r1, r2, r3, r4, r5)
        Lc1:
            nx4.c r9 = r7.f191637s
            boolean r9 = r9.D()
            if (r9 != 0) goto Le1
            r2 = 100
            r3 = 0
            nx4.c r9 = r7.f191637s
            android.content.res.Resources r9 = r9.q()
            r11 = 2131758464(0x7f100d80, float:1.9147893E38)
            java.lang.String r4 = r9.getString(r11)
            r5 = 2131690788(0x7f0f0524, float:1.901063E38)
            r0 = r8
            r1 = r10
            r0.c(r1, r2, r3, r4, r5)
        Le1:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.kc.M(tw4.g4, android.view.View, android.view.ContextMenu$ContextMenuInfo, com.tencent.mm.storage.i8):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003a  */
    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean N(android.view.View r7, nx4.c r8, com.tencent.mm.storage.i8 r9) throws android.content.res.Resources.NotFoundException {
        /*
            r6 = this;
            java.lang.String r7 = r8.v()
            boolean r0 = com.tencent.mm.storage.d3.E4(r7)
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L1e
            java.lang.Class<ao1.f> r0 = ao1.f.class
            wg0.a r0 = rg0.j1.s(r0)
            ao1.f r0 = (ao1.f) r0
            zn1.a r0 = (zn1.a) r0
            boolean r0 = r0.c(r7)
            if (r0 == 0) goto L1e
            r0 = r2
            goto L1f
        L1e:
            r0 = r1
        L1f:
            boolean r3 = com.tencent.mm.storage.d3.E4(r7)
            if (r3 == 0) goto L3a
            java.lang.Class<iw.i> r3 = iw.i.class
            bv4.m r3 = bv4.n0.c(r3)
            iw.i r3 = (iw.i) r3
            hw.a r3 = (hw.a) r3
            r3.getClass()
            boolean r7 = nt0.s1.x(r7, r1)
            if (r7 != 0) goto L3a
            r7 = r2
            goto L3b
        L3a:
            r7 = r1
        L3b:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "isChatroomDismiss = "
            r3.<init>(r4)
            r3.append(r0)
            java.lang.String r4 = ", inChatRoom = "
            r3.append(r4)
            r3.append(r7)
            java.lang.String r3 = r3.toString()
            r4 = 0
            java.lang.String r5 = "MicroMsg.ChattingItemAppMsgLocationShareTo"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r3, r4)
            if (r0 != 0) goto L5b
            if (r7 == 0) goto L5c
        L5b:
            r1 = r2
        L5c:
            if (r1 == 0) goto L5f
            return r2
        L5f:
            java.lang.Class<jp1.t> r7 = jp1.t.class
            bv4.m r7 = bv4.n0.c(r7)
            jp1.t r7 = (jp1.t) r7
            java.lang.String r9 = r9.V0()
            we3.x r7 = (we3.x) r7
            r7.ga(r9, r2)
            com.tencent.mm.ui.chatting.manager.i r7 = r8.f315255c
            java.lang.Class<hx4.x1> r9 = hx4.x1.class
            ym.e r7 = r7.a(r9)
            hx4.x1 r7 = (hx4.x1) r7
            java.lang.String r8 = r8.v()
            java.lang.String r9 = "fromMessage"
            com.tencent.mm.ui.chatting.component.wi r7 = (com.tencent.mm.ui.chatting.component.wi) r7
            r7.m0(r8, r9, r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.kc.N(android.view.View, nx4.c, com.tencent.mm.storage.i8):boolean");
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void j(g0 g0Var, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String str) {
        ic icVar = (ic) g0Var;
        this.f191637s = cVar;
        rn0.q qVarU = rn0.q.u(i8Var.X1());
        if (qVarU != null) {
            icVar.clickArea.setTag(new gt(i8Var, cVar.B(), icVar, null));
            icVar.clickArea.setOnClickListener(s(cVar));
            icVar.clickArea.setOnLongClickListener(q(cVar));
            icVar.clickArea.setOnTouchListener(((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) cVar.f315255c.a(hx4.w.class))).f186784s1);
            icVar.f191481b.setText(qVarU.f347423f);
        }
        if (xv0.d.a() != null) {
            if (((x03.x0) xv0.d.a()).f(cVar.v())) {
                icVar.f191481b.setTextColor(cVar.g().getResources().getColor(R.color.i_));
                icVar.f191482c.setAlpha(1.0f);
                icVar.clickArea.setClickable(true);
                icVar.clickArea.setEnabled(true);
                return;
            }
        }
        icVar.f191481b.setTextColor(cVar.g().getResources().getColor(R.color.f35661i9));
        icVar.f191482c.setAlpha(0.3f);
        icVar.clickArea.setClickable(false);
        icVar.clickArea.setEnabled(false);
    }
}

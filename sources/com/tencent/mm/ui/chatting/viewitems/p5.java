package com.tencent.mm.ui.chatting.viewitems;

import android.content.Intent;
import android.content.pm.PackageInfo;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.GiftCardEvent;
import com.tencent.mm.ui.transmit.MsgRetransmitUI;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class p5 extends a0 {

    /* renamed from: s, reason: collision with root package name */
    public nx4.c f192044s;

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if (view != null && view.getTag() != null) {
            return view;
        }
        View ziVar = new zi(layoutInflater, R.layout.f44620vl);
        o5 o5Var = new o5();
        o5Var.a(ziVar, true);
        ziVar.setTag(o5Var);
        return ziVar;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean K(MenuItem menuItem, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        rn0.q qVarU;
        int itemId = menuItem.getItemId();
        if (itemId == 103) {
            String strJ = i8Var.j();
            if (strJ != null && (qVarU = rn0.q.u(strJ)) != null && qVarU.f347435i == 16) {
                GiftCardEvent giftCardEvent = new GiftCardEvent();
                String str = qVarU.R0;
                dl.zg zgVar = giftCardEvent.f51770g;
                zgVar.f214739a = str;
                zgVar.f214740b = i8Var.getMsgId();
                zgVar.f214741c = i8Var.V0();
                giftCardEvent.e();
            }
        } else if (itemId == 111) {
            String strL = nt0.g9.l(cVar.B(), i8Var.j(), i8Var.J0());
            Intent intent = new Intent(cVar.g(), (Class<?>) MsgRetransmitUI.class);
            intent.putExtra("Retr_Msg_content", strL);
            intent.putExtra("scene_from", 17);
            rn0.q qVarU2 = rn0.q.u(strL);
            if (qVarU2 == null || 16 != qVarU2.f347435i) {
                intent.putExtra("Retr_Msg_Type", 2);
            } else {
                intent.putExtra("Retr_Msg_Type", 14);
            }
            intent.putExtra("Retr_Msg_Id", i8Var.getMsgId());
            intent.putExtra("Retr_MsgTalker", i8Var.V0());
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(cVar, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgCouponCard$ChattingItemAppMsgCouponCardFrom", "onContextItemSelected", "(Landroid/view/MenuItem;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            cVar.W((Intent) arrayList.get(0));
            ie0.a.f(cVar, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgCouponCard$ChattingItemAppMsgCouponCardFrom", "onContextItemSelected", "(Landroid/view/MenuItem;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return false;
        }
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 i8Var) {
        rn0.q qVarU;
        int iC = ((gt) view.getTag()).c();
        if (i8Var.j() == null || (qVarU = rn0.q.u(nt0.g9.l(this.f192044s.B(), i8Var.j(), i8Var.J0()))) == null) {
            return true;
        }
        int i16 = qVarU.f347435i;
        if (i16 == 16) {
            int i17 = qVarU.U0;
            if (i17 == 5 || i17 == 6 || i17 == 2) {
                if (i17 != 2) {
                    g4Var.clear();
                }
                g4Var.c(iC, 100, 0, this.f192044s.q().getString(R.string.b3p), R.raw.icons_filled_delete);
                g4Var.c(iC, 122, 0, this.f192044s.g().getString(R.string.b3u), R.raw.icons_filled_multiple_choice);
                return false;
            }
        } else if (i16 == 34) {
            g4Var.clear();
            g4Var.c(iC, 100, 0, this.f192044s.q().getString(R.string.b3p), R.raw.icons_filled_delete);
            return false;
        }
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        rn0.q qVarU;
        boolean z16;
        com.tencent.mm.storage.i8 i8Var2;
        if (!com.tencent.mm.sdk.platformtools.i9.SessionCouponCard.k(view.getContext(), null)) {
            return true;
        }
        ((we3.x) ((jp1.t) bv4.n0.c(jp1.t.class))).ga(i8Var.V0(), 1);
        String strJ = i8Var.j();
        if (strJ == null || (qVarU = rn0.q.u(strJ)) == null) {
            return false;
        }
        int i16 = qVarU.f347435i;
        if (i16 == 16) {
            if (com.tencent.mm.sdk.platformtools.x8.K0(qVarU.R0)) {
                return false;
            }
            Intent intent = new Intent();
            intent.setFlags(65536);
            intent.putExtra("key_card_app_msg", qVarU.R0);
            intent.putExtra("key_from_scene", qVarU.U0);
            oq4.l.j(cVar.g(), "card", ".ui.CardDetailUI", intent, null);
            a0.O(cVar, i8Var, 0);
            return true;
        }
        if (i16 != 34) {
            return false;
        }
        fm1.o oVarA = fm1.o.a(qVarU);
        if (1 < oVarA.f231714c) {
            String strAa = ((cs.e) ((ds.m0) bv4.n0.c(ds.m0.class))).aa(qVarU.f347443k, StateEvent.Name.MESSAGE);
            PackageInfo packageInfoG = com.tencent.mm.ui.chatting.l5.g(cVar.g(), qVarU.f347415d);
            z16 = true;
            com.tencent.mm.ui.chatting.l5.k(cVar, strAa, strAa, packageInfoG == null ? null : packageInfoG.versionName, packageInfoG == null ? 0 : packageInfoG.versionCode, qVarU.f347415d, true, i8Var.getMsgId(), i8Var.P0(), i8Var, qVarU, w(cVar, i8Var));
            i8Var2 = i8Var;
        } else {
            z16 = true;
            Intent intent2 = new Intent();
            i8Var2 = i8Var;
            intent2.putExtra("key_from_user_name", w(cVar, i8Var2));
            intent2.putExtra("key_biz_uin", oVarA.f231712a);
            intent2.putExtra("key_order_id", oVarA.f231713b);
            if (i8Var.V0() != null && !i8Var.V0().equals("") && com.tencent.mm.storage.d3.E4(i8Var.V0())) {
                intent2.putExtra("key_chatroom_name", i8Var.V0());
            }
            oq4.l.j(cVar.g(), "card", ".ui.CardGiftAcceptUI", intent2, null);
        }
        a0.O(cVar, i8Var2, 0);
        return z16;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void j(g0 g0Var, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String str) {
        this.f192044s = cVar;
        o5 o5Var = (o5) g0Var;
        rn0.q qVarU = rn0.q.u(i8Var.X1());
        if (o5Var != null && qVarU != null) {
            o5Var.b(i8Var, cVar.g(), qVarU, i8Var.I0());
        }
        gt gtVar = new gt(i8Var, cVar.B(), g0Var, null);
        View view = g0Var.clickArea;
        if (view != null) {
            view.setTag(gtVar);
            g0Var.clickArea.setOnClickListener(s(cVar));
            g0Var.clickArea.setOnLongClickListener(q(cVar));
            g0Var.clickArea.setOnTouchListener(((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) cVar.f315255c.a(hx4.w.class))).f186784s1);
        }
    }
}

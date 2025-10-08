package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import android.content.Intent;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.transmit.MsgRetransmitUI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;

/* loaded from: classes7.dex */
public class wi extends a0 {

    /* renamed from: s, reason: collision with root package name */
    public nx4.c f192973s;

    /* renamed from: t, reason: collision with root package name */
    public String f192974t;

    /* renamed from: u, reason: collision with root package name */
    public String f192975u;

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if (view != null && view.getTag() != null) {
            return view;
        }
        View ziVar = new zi(layoutInflater, R.layout.f44619vk);
        vi viVar = new vi();
        viVar.a(ziVar, true);
        ziVar.setTag(viVar);
        return ziVar;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean K(MenuItem menuItem, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        if (menuItem.getItemId() != 118) {
            return false;
        }
        Activity activityG = cVar.g();
        int i16 = ((com.tencent.mm.storage.k8) nt0.n8.b().v()).P3(i8Var.j()).f183275q;
        Set set = nt0.b2.f314095a;
        if (com.tencent.mm.storage.d3.C3(i16) && !com.tencent.mm.sdk.platformtools.i9.SessionOa.k(activityG, null)) {
            return true;
        }
        if (com.tencent.mm.ui.chatting.j3.m(i8Var)) {
            tw4.e1.x(activityG, activityG.getString(R.string.fef), "", activityG.getString(R.string.l_e), null);
            return false;
        }
        if (com.tencent.mm.ui.chatting.j3.n(i8Var)) {
            tw4.e1.x(activityG, activityG.getString(R.string.feg), "", activityG.getString(R.string.l_e), null);
            return false;
        }
        Intent intent = new Intent(cVar.g(), (Class<?>) MsgRetransmitUI.class);
        intent.putExtra("Retr_Msg_content", nt0.g9.l(cVar.B(), i8Var.j(), i8Var.J0()));
        intent.putExtra("Retr_Msg_Type", 8);
        intent.putExtra("Retr_Msg_Id", i8Var.getMsgId());
        intent.putExtra("Retr_MsgTalker", i8Var.V0());
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(cVar, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemCard$ChattingItemCardFrom", "onContextItemSelected", "(Landroid/view/MenuItem;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        cVar.W((Intent) arrayList.get(0));
        ie0.a.f(cVar, "com/tencent/mm/ui/chatting/viewitems/ChattingItemCard$ChattingItemCardFrom", "onContextItemSelected", "(Landroid/view/MenuItem;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 i8Var) {
        int iC = ((gt) view.getTag()).c();
        com.tencent.mm.storage.b8 b8VarP3 = ((com.tencent.mm.storage.k8) nt0.n8.b().v()).P3(i8Var.j());
        String str = b8VarP3.f183259a;
        if (str == null || str.length() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemCardFrom", "getView : parse possible friend msg failed", null);
        }
        this.f192974t = b8VarP3.f183259a;
        int i16 = b8VarP3.f183275q;
        Set set = nt0.b2.f314095a;
        boolean zC3 = com.tencent.mm.storage.d3.C3(i16);
        if (((((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_forward_card, 0) == 1) && i8Var.getType() != 66 && !com.tencent.mm.storage.d3.d4(this.f192973s.v()) && !com.tencent.mm.storage.d3.e4(this.f192973s.v())) || zC3) {
            g4Var.c(iC, 118, 0, view.getContext().getString(R.string.f48634i24), R.raw.icons_filled_share);
        }
        if (!this.f192973s.D()) {
            g4Var.c(iC, 100, 0, view.getContext().getString(R.string.b3p), R.raw.icons_filled_delete);
        }
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        ((we3.x) ((jp1.t) bv4.n0.c(jp1.t.class))).ga(i8Var.V0(), 1);
        gt gtVar = (gt) view.getTag();
        yi.b(cVar.g(), gtVar.f191144b, i8Var.j(), gtVar.f191145c, i8Var.J0() == 0, i8Var);
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean Y(nx4.c cVar) {
        return cVar.B();
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x010b  */
    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void j(com.tencent.mm.ui.chatting.viewitems.g0 r10, nx4.c r11, com.tencent.mm.storage.i8 r12, java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 436
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.wi.j(com.tencent.mm.ui.chatting.viewitems.g0, nx4.c, com.tencent.mm.storage.i8, java.lang.String):void");
    }
}

package com.tencent.mm.ui.chatting.viewitems;

import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ExDeviceHaveBindNetworkDeviceEvent;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class bo extends a0 {

    /* renamed from: s, reason: collision with root package name */
    public nx4.c f190673s;

    /* renamed from: t, reason: collision with root package name */
    public eo f190674t;

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if (view != null && view.getTag() != null) {
            return view;
        }
        View ziVar = new zi(layoutInflater, R.layout.f44622vo);
        fo foVar = new fo();
        foVar.a(ziVar, true);
        ziVar.setTag(foVar);
        return ziVar;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean K(MenuItem menuItem, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        int itemId = menuItem.getItemId();
        if (itemId != 127) {
            return itemId == 129;
        }
        if (!i8Var.O2() || !com.tencent.mm.sdk.platformtools.i9.SessionLocation.k(cVar.g(), null)) {
            return true;
        }
        LinkedList linkedList = new LinkedList();
        linkedList.add(i8Var);
        com.tencent.mm.ui.chatting.t3.d(cVar.g(), linkedList, cVar.B(), cVar.s().h1(), null);
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 i8Var) {
        if (i8Var.getType() == 48) {
            int iC = ((gt) view.getTag()).c();
            g4Var.c(iC, 127, 0, view.getContext().getString(R.string.f48634i24), R.raw.icons_filled_share);
            if ((bu0.x2.Ka().X1(16) > 0) && !this.f190673s.D()) {
                g4Var.add(iC, 114, 0, view.getContext().getString(R.string.b3l));
            }
            oq4.l.g("favorite");
            g4Var.c(iC, 116, 0, view.getContext().getString(R.string.hjg), R.raw.icons_filled_favorites);
            ExDeviceHaveBindNetworkDeviceEvent exDeviceHaveBindNetworkDeviceEvent = new ExDeviceHaveBindNetworkDeviceEvent();
            long msgId = i8Var.getMsgId();
            dl.d6 d6Var = exDeviceHaveBindNetworkDeviceEvent.f51489g;
            d6Var.f212577a = msgId;
            d6Var.f212578b = i8Var.V0();
            exDeviceHaveBindNetworkDeviceEvent.e();
            if (exDeviceHaveBindNetworkDeviceEvent.f51490h.f212685a) {
                g4Var.c(iC, 129, 0, view.getContext().getString(R.string.b3x), R.raw.icons_filled_open);
            }
            if (!this.f190673s.D()) {
                g4Var.c(iC, 100, 0, view.getContext().getString(R.string.b3p), R.raw.icons_filled_delete);
            }
        }
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void j(g0 g0Var, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String str) {
        this.f190673s = cVar;
        fo foVar = (fo) g0Var;
        if (this.f190674t == null) {
            this.f190674t = new eo(cVar);
        }
        fo.c(foVar, i8Var, true, cVar, this.f190674t, q(cVar));
    }
}

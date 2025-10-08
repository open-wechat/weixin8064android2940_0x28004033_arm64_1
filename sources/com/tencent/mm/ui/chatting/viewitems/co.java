package com.tencent.mm.ui.chatting.viewitems;

import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ExDeviceHaveBindNetworkDeviceEvent;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class co extends a0 implements com.tencent.mm.ui.chatting.a6 {

    /* renamed from: s, reason: collision with root package name */
    public nx4.c f190741s;

    /* renamed from: t, reason: collision with root package name */
    public eo f190742t;

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if (view != null && view.getTag() != null) {
            return view;
        }
        View ziVar = new zi(layoutInflater, R.layout.f44676x9);
        fo foVar = new fo();
        foVar.a(ziVar, false);
        ziVar.setTag(foVar);
        return ziVar;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean K(MenuItem menuItem, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        if (menuItem.getItemId() != 127) {
            return false;
        }
        if (!i8Var.O2()) {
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
            if (i8Var.S0() == 5) {
                g4Var.c(iC, 103, 0, view.getContext().getString(R.string.b5i), R.raw.icons_filled_refresh);
            }
            g4Var.c(iC, 127, 0, view.getContext().getString(R.string.f48634i24), R.raw.icons_filled_share);
            if ((bu0.x2.Ka().X1(16) > 0) && !this.f190741s.D()) {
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
            if (!i8Var.w2() && i8Var.O2() && ((i8Var.S0() == 2 || i8Var.S0() == 3 || i8Var.k2() == 1) && a0.H(i8Var, this.f190741s) && a0.F(i8Var.V0()))) {
                g4Var.c(iC, 123, 0, view.getContext().getString(R.string.f46841b40), R.raw.icons_filled_previous);
            }
            if (!this.f190741s.D()) {
                g4Var.c(iC, 100, 0, view.getContext().getString(R.string.b3p), R.raw.icons_filled_delete);
            }
        }
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.a6
    public void a(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        i8Var.unsetOmittedFailResend();
        ((com.tencent.mm.storage.k8) nt0.n8.b().v()).vb(i8Var.getMsgId(), i8Var, true);
        ((com.tencent.mm.ui.chatting.component.sd) ((hx4.u0) cVar.f315255c.a(hx4.u0.class))).i0(i8Var);
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void j(g0 g0Var, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String str) {
        this.f190741s = cVar;
        fo foVar = (fo) g0Var;
        if (this.f190742t == null) {
            this.f190742t = new eo(cVar);
        }
        fo.c(foVar, i8Var, false, cVar, this.f190742t, q(cVar));
        R(foVar, i8Var, cVar.r(), cVar.B(), cVar, this);
    }
}

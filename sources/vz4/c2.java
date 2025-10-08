package vz4;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ExDeviceHaveBindNetworkDeviceEvent;
import com.tencent.mm.repairer.config.openway.RepairerConfigMsgMenuOpenDisable;
import com.tencent.mm.storage.d8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.component.ug;
import com.tencent.mm.ui.chatting.viewitems.gt;
import com.tencent.mm.ui.chatting.viewitems.zi;
import dl.d6;
import nt0.n8;
import nt0.s9;
import tw4.g4;
import tw4.h4;

/* loaded from: classes7.dex */
public class c2 extends com.tencent.mm.ui.chatting.viewitems.a0 {

    /* renamed from: s, reason: collision with root package name */
    public nx4.c f387616s;

    /* renamed from: t, reason: collision with root package name */
    public f2 f387617t;

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if (view != null && view.getTag() != null) {
            return view;
        }
        View ziVar = new zi(layoutInflater, R.layout.dzs);
        h2 h2Var = new h2();
        h2Var.a(ziVar, true);
        ziVar.setTag(h2Var);
        return ziVar;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean K(MenuItem menuItem, nx4.c cVar, i8 i8Var) {
        if (100 == menuItem.getItemId()) {
            i2.b(i8Var, this, cVar);
            return false;
        }
        if (131 == menuItem.getItemId()) {
            i2.c(cVar, menuItem, i8Var);
            return false;
        }
        if (137 == menuItem.getItemId() || 170 == menuItem.getItemId()) {
            ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
            com.tencent.mm.modelimage.e0 e0VarN2 = com.tencent.mm.modelimage.c2.ya().N2(i8Var.V0(), i8Var.P0());
            q70.l lVar = (q70.l) bv4.n0.c(q70.l.class);
            if3.k kVar = (if3.k) lVar;
            kVar.Ma(((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ba(i8Var, v55.t.f378974a.d(e0VarN2.l()), e0VarN2.f66880e, "", ""), i8Var.getMsgId(), 1);
        }
        ((ug) ((hx4.m1) cVar.f315255c.a(hx4.m1.class))).i0(menuItem, i8Var);
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, i8 i8Var) {
        com.tencent.mm.modelimage.e0 e0VarN2;
        if (n8.b().F() && view != null && i8Var != null) {
            int iC = ((gt) view.getTag()).c();
            if (i8Var.getMsgId() > 0) {
                ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
                e0VarN2 = com.tencent.mm.modelimage.c2.ya().D2(i8Var.V0(), i8Var.getMsgId());
            } else {
                e0VarN2 = null;
            }
            if ((e0VarN2 == null || e0VarN2.f66876a <= 0) && i8Var.P0() > 0) {
                ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
                e0VarN2 = com.tencent.mm.modelimage.c2.ya().N2(i8Var.V0(), i8Var.P0());
            }
            com.tencent.mm.modelimage.e0 e0Var = e0VarN2;
            if (!s9.x(i8Var) && !s9.w(i8Var)) {
                g4Var.c(iC, 110, 0, view.getContext().getString(R.string.f48634i24), R.raw.icons_filled_share);
            }
            if (bu0.z.c() && !this.f387616s.D()) {
                g4Var.add(iC, 114, 0, view.getContext().getString(R.string.b3l));
            }
            oq4.l.g("favorite");
            g4Var.c(iC, 116, 0, view.getContext().getString(R.string.hjg), R.raw.icons_filled_favorites);
            if (e0Var != null && e0Var.f66892q != -1) {
                MenuItem menuItemC = g4Var.c(iC, 131, 0, view.getContext().getString(R.string.b2d), R.raw.icons_filled_pencil);
                int[] iArr = new int[2];
                int width = view.getWidth();
                int height = view.getHeight();
                view.getLocationOnScreen(iArr);
                Intent intent = new Intent();
                intent.putExtra("img_gallery_width", width).putExtra("img_gallery_height", height).putExtra("img_gallery_left", iArr[0]).putExtra("img_gallery_top", iArr[1]);
                ((h4) menuItemC).A = intent;
            }
            int i16 = bs.x.f17578h0;
            if ((((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ta(new RepairerConfigMsgMenuOpenDisable()) == 0) && !((u60.n) ((t60.k) bv4.n0.c(t60.k.class))).da(i8Var)) {
                ExDeviceHaveBindNetworkDeviceEvent exDeviceHaveBindNetworkDeviceEvent = new ExDeviceHaveBindNetworkDeviceEvent();
                long msgId = i8Var.getMsgId();
                d6 d6Var = exDeviceHaveBindNetworkDeviceEvent.f51489g;
                d6Var.f212577a = msgId;
                d6Var.f212578b = i8Var.V0();
                exDeviceHaveBindNetworkDeviceEvent.e();
                if (exDeviceHaveBindNetworkDeviceEvent.f51490h.f212685a) {
                    g4Var.c(iC, 129, 0, view.getContext().getString(R.string.b3x), R.raw.icons_filled_open);
                }
            }
            if (!this.f387616s.D()) {
                g4Var.c(iC, 100, 0, view.getContext().getString(R.string.b3o), R.raw.icons_filled_delete);
            }
            if (s9.z(i8Var) || s9.y(i8Var) || s9.K(i8Var)) {
                g4Var.clear();
                if (!this.f387616s.D()) {
                    g4Var.c(iC, 100, 0, view.getContext().getString(R.string.b3o), R.raw.icons_filled_delete);
                }
            }
        }
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c cVar, i8 i8Var) {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean Y(nx4.c cVar) {
        return cVar.B();
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public d8 g(i8 i8Var, Context context, nx4.p pVar) {
        return new g2(i8Var, pVar);
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void j(com.tencent.mm.ui.chatting.viewitems.g0 g0Var, nx4.c cVar, i8 i8Var, String str) throws Resources.NotFoundException {
        this.f387616s = cVar;
        ((com.tencent.mm.ui.chatting.component.d6) ((hx4.y) cVar.f315255c.a(hx4.y.class))).l0(i8Var);
        h2 h2Var = (h2) g0Var;
        ju0.l lVar = new ju0.l();
        wz4.m.b(lVar, i8Var);
        if (this.f387617t == null) {
            this.f387617t = new f2(this.f387616s, this, true);
        }
        f2 f2Var = this.f387617t;
        f2Var.f387655h = 0;
        lVar.f284231f = f2Var;
        lVar.f284232g = q(cVar);
        lVar.f284233h = ((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) cVar.f315255c.a(hx4.w.class))).f186784s1;
        h2Var.f387673c.setViewModel(lVar);
        h2Var.f387673c.setItemTag(new gt(i8Var, cVar.B(), h2Var, i8Var.V0()));
        h2Var.f387672b.setViewModel(i2.a(i8Var, this, cVar, h2Var));
        s65.a1.h(g0Var.convertView, new b2(this, i8Var));
        g2 g2Var = (g2) i8Var.W1;
        zz4.f.f448494a.a(cVar, i8Var, str, h2Var, this, g2Var.f387665h, g2Var.f387666i);
    }
}

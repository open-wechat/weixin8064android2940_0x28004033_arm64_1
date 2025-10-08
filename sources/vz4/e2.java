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
import com.tencent.mm.storage.k8;
import com.tencent.mm.ui.chatting.a6;
import com.tencent.mm.ui.chatting.component.ug;
import com.tencent.mm.ui.chatting.fb;
import com.tencent.mm.ui.chatting.viewitems.gt;
import com.tencent.mm.ui.chatting.viewitems.zi;
import dl.d6;
import nt0.n8;
import nt0.s9;
import tw4.g4;
import tw4.h4;
import tw4.u7;

/* loaded from: classes7.dex */
public class e2 extends com.tencent.mm.ui.chatting.viewitems.a0 implements a6 {

    /* renamed from: s, reason: collision with root package name */
    public nx4.c f387651s;

    /* renamed from: t, reason: collision with root package name */
    public f2 f387652t;

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if (view != null && view.getTag() != null) {
            return view;
        }
        View ziVar = new zi(layoutInflater, R.layout.f44677e05);
        h2 h2Var = new h2();
        h2Var.a(ziVar, false);
        ziVar.setTag(h2Var);
        return ziVar;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return true;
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
        if (123 == menuItem.getItemId()) {
            yx4.a.f440275a.b(i8Var, 1);
            return false;
        }
        ((ug) ((hx4.m1) cVar.f315255c.a(hx4.m1.class))).i0(menuItem, i8Var);
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, i8 i8Var) {
        com.tencent.mm.modelimage.e0 e0VarN2;
        if (n8.b().F() && view != null) {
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
            if (e0VarN2 != null && e0VarN2.j() && e0VarN2.f66879d == 0) {
                ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
                e0VarN2 = com.tencent.mm.modelimage.c2.ya().i2(Long.valueOf(e0VarN2.f66894s));
            }
            com.tencent.mm.modelimage.e0 e0Var = e0VarN2;
            if (!s9.x(i8Var) && !s9.w(i8Var)) {
                g4Var.c(iC, 110, 0, view.getContext().getString(R.string.f48634i24), R.raw.icons_filled_share);
            }
            if (i8Var.S0() == 5) {
                g4Var.c(iC, 103, 0, view.getContext().getString(R.string.b5i), R.raw.icons_filled_refresh);
            }
            if (bu0.z.c() && !this.f387651s.D()) {
                g4Var.add(iC, 114, 0, view.getContext().getString(R.string.b3l));
            }
            oq4.l.g("favorite");
            g4Var.c(iC, 116, 0, view.getContext().getString(R.string.hjg), R.raw.icons_filled_favorites);
            if (e0Var.f66892q != -1) {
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
            if (!i8Var.w2() && i8Var.L2() && ((i8Var.L1() || i8Var.k2() == 1) && com.tencent.mm.ui.chatting.viewitems.a0.H(i8Var, this.f387651s) && com.tencent.mm.ui.chatting.viewitems.a0.F(i8Var.V0()) && !this.f387651s.y())) {
                g4Var.c(iC, 123, 0, view.getContext().getString(R.string.f46841b40), R.raw.icons_filled_previous);
            }
            if (!this.f387651s.D()) {
                if (!i8Var.w2() && i8Var.L2() && ((i8Var.S0() == 2 || i8Var.S0() == 3 || i8Var.k2() == 1) && com.tencent.mm.ui.chatting.viewitems.a0.H(i8Var, this.f387651s) && com.tencent.mm.ui.chatting.viewitems.a0.F(i8Var.V0()) && !this.f387651s.y())) {
                    g4Var.c(iC, 123, 0, view.getContext().getString(R.string.f46841b40), R.raw.icons_filled_previous);
                }
                g4Var.c(iC, 100, 0, view.getContext().getString(R.string.b3o), R.raw.icons_filled_delete);
            }
            if (s9.z(i8Var) || s9.y(i8Var) || s9.K(i8Var)) {
                g4Var.clear();
                if (!this.f387651s.D()) {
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
    public boolean W() {
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.a6
    public void a(View view, nx4.c cVar, i8 i8Var) {
        i8Var.unsetOmittedFailResend();
        ((k8) n8.b().v()).vb(i8Var.getMsgId(), i8Var, true);
        ug ugVar = (ug) ((hx4.m1) cVar.f315255c.a(hx4.m1.class));
        ugVar.getClass();
        if (i8Var.L2()) {
            if (!n8.b().F()) {
                u7.k(ugVar.f186947d.g(), ugVar.f186947d.f315264l.getContentView());
                return;
            }
            if (!ugVar.f186947d.v().equals("medianote")) {
                ((lv0.b0) n8.b().x()).f(new lv0.n(i8Var.V0(), i8Var.P0()));
            }
            fb.d(i8Var);
            ugVar.f186947d.H(true);
        }
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public d8 g(i8 i8Var, Context context, nx4.p pVar) {
        return new g2(i8Var, pVar);
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void j(com.tencent.mm.ui.chatting.viewitems.g0 g0Var, nx4.c cVar, i8 i8Var, String str) throws Resources.NotFoundException {
        this.f387651s = cVar;
        h2 h2Var = (h2) g0Var;
        ju0.l lVar = new ju0.l();
        wz4.m.b(lVar, i8Var);
        if (this.f387652t == null) {
            this.f387652t = new f2(this.f387651s, this, false);
        }
        lVar.f284231f = this.f387652t;
        lVar.f284232g = q(cVar);
        lVar.f284233h = ((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) cVar.f315255c.a(hx4.w.class))).f186784s1;
        h2Var.f387673c.setViewModel(lVar);
        h2Var.f387673c.setItemTag(new gt(i8Var, cVar.B(), h2Var, i8Var.V0()));
        S(h2Var, i8Var, cVar.r(), false, cVar.B(), cVar, this);
        h2Var.f387672b.setViewModel(i2.a(i8Var, this, cVar, h2Var));
        s65.a1.h(g0Var.convertView, new d2(this, i8Var));
        g2 g2Var = (g2) i8Var.W1;
        zz4.f.f448494a.a(cVar, i8Var, str, h2Var, this, g2Var.f387665h, g2Var.f387666i);
    }
}

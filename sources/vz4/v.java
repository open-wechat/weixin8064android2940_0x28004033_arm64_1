package vz4;

import android.content.Context;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ExDeviceHaveBindNetworkDeviceEvent;
import com.tencent.mm.repairer.config.openway.RepairerConfigMsgMenuOpenDisable;
import com.tencent.mm.sdk.platformtools.i9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.a6;
import com.tencent.mm.ui.chatting.ac;
import com.tencent.mm.ui.chatting.j3;
import com.tencent.mm.ui.chatting.viewitems.gt;
import com.tencent.mm.ui.chatting.viewitems.zi;
import dl.d6;
import dl.e6;
import nt0.g9;
import nt0.s9;
import tw4.g4;

/* loaded from: classes7.dex */
public class v extends com.tencent.mm.ui.chatting.viewitems.a0 implements a6, tz4.a {

    /* renamed from: t, reason: collision with root package name */
    public static final m f387768t = new m(null);

    /* renamed from: s, reason: collision with root package name */
    public nx4.c f387769s;

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if (view != null && view.getTag() != null) {
            return view;
        }
        View ziVar = new zi(layoutInflater, R.layout.dzx);
        b bVar = new b();
        bVar.a(ziVar, true);
        ziVar.setTag(bVar);
        return ziVar;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean K(MenuItem menuItem, nx4.c ui6, i8 i8Var) {
        rn0.q qVarU;
        String strJ;
        kotlin.jvm.internal.o.g(ui6, "ui");
        if (i8Var != null && menuItem != null) {
            int itemId = menuItem.getItemId();
            if (itemId == 111) {
                if (i8Var.n2() && (qVarU = rn0.q.u(i8Var.j())) != null) {
                    int i16 = qVarU.f347435i;
                    if (i16 == 40) {
                        tw4.e1.x(ui6.g(), ui6.g().getString(R.string.c96), "", ui6.g().getString(R.string.l_e), null);
                        return false;
                    }
                    if (i16 == 33 && !i9.SessionAppbrand.k(ui6.g(), null)) {
                        return false;
                    }
                }
                com.tencent.mm.ui.chatting.viewitems.x1.d(ui6, i8Var, w(ui6, i8Var), -1, null);
            } else if (itemId == 114 && (strJ = i8Var.j()) != null && rn0.q.u(strJ) != null) {
                ac.b(i8Var, g9.l(ui6.B(), i8Var.j(), i8Var.J0()), ui6.g(), 256);
            }
        }
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(g4 menu, View v16, ContextMenu.ContextMenuInfo contextMenuInfo, i8 msg) {
        rn0.q qVarU;
        kotlin.jvm.internal.o.g(menu, "menu");
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(msg, "msg");
        Object tag = v16.getTag();
        gt gtVar = tag instanceof gt ? (gt) tag : null;
        if (gtVar == null) {
            return true;
        }
        int iC = gtVar.c();
        nx4.c cVar = this.f387769s;
        if (cVar == null || msg.j() == null || (qVarU = rn0.q.u(g9.l(cVar.B(), msg.j(), msg.J0()))) == null) {
            return true;
        }
        ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
        String str = qVarU.f347415d;
        ((cs.c) i0Var).getClass();
        boolean z16 = false;
        com.tencent.mm.pluginsdk.model.app.m mVarI = com.tencent.mm.pluginsdk.model.app.w.i(str, false, false);
        if (((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).Ra(mVarI) && !j3.h(msg) && msg.S0() != 1 && qVarU.f347435i == 6) {
            menu.c(iC, 111, 0, cVar.q().getString(R.string.f48634i24), R.raw.icons_filled_share);
        }
        boolean z17 = bu0.x2.Ka().X1(256) > 0;
        if ((((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ta(new RepairerConfigMsgMenuOpenDisable()) == 0) && !((u60.n) ((t60.k) bv4.n0.c(t60.k.class))).da(msg) && !x8.G0(qVarU.f347455n)) {
            menu.c(iC, 150, 0, cVar.q().getString(R.string.b3y), R.raw.icons_filled_otherapp);
        }
        if (z17 && !cVar.D()) {
            menu.add(iC, 114, 0, v16.getContext().getString(R.string.b3l));
        }
        oq4.l.g("favorite");
        if ((mVarI == null || !mVarI.k()) && qVarU.f347435i != 74) {
            menu.c(iC, 116, 0, v16.getContext().getString(R.string.hjg), R.raw.icons_filled_favorites);
        }
        if ((((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ta(new RepairerConfigMsgMenuOpenDisable()) == 0) && !((u60.n) ((t60.k) bv4.n0.c(t60.k.class))).da(msg)) {
            ExDeviceHaveBindNetworkDeviceEvent exDeviceHaveBindNetworkDeviceEvent = new ExDeviceHaveBindNetworkDeviceEvent();
            d6 d6Var = exDeviceHaveBindNetworkDeviceEvent.f51489g;
            if (d6Var != null) {
                d6Var.f212577a = msg.getMsgId();
            }
            if (d6Var != null) {
                d6Var.f212578b = msg.V0();
            }
            exDeviceHaveBindNetworkDeviceEvent.e();
            e6 e6Var = exDeviceHaveBindNetworkDeviceEvent.f51490h;
            if (e6Var != null && e6Var.f212685a) {
                z16 = true;
            }
            if (z16) {
                menu.c(iC, 129, 0, v16.getContext().getString(R.string.b3x), R.raw.icons_filled_open);
            }
        }
        if (s9.z(msg)) {
            menu.clear();
        }
        if ((msg.L1() || msg.k2() == 1) && com.tencent.mm.ui.chatting.viewitems.a0.H(msg, cVar) && com.tencent.mm.ui.chatting.viewitems.a0.F(msg.V0()) && !cVar.y()) {
            menu.c(iC, 123, 0, v16.getContext().getString(R.string.f46841b40), R.raw.icons_filled_previous);
        }
        if (!cVar.D()) {
            menu.c(iC, 100, 0, cVar.q().getString(R.string.b3p), R.raw.icons_filled_delete);
        }
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c cVar, i8 msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        return f387768t.a(cVar, msg);
    }

    @Override // com.tencent.mm.ui.chatting.a6
    public void a(View view, nx4.c cVar, i8 i8Var) {
        if (view == null || cVar == null || i8Var == null) {
            return;
        }
        tw4.e1.z(cVar.g(), cVar.q().getString(R.string.b5h), "", cVar.q().getString(R.string.f46515y2), cVar.q().getString(R.string.f46319sg), new t(i8Var, cVar), u.f387763d);
    }

    @Override // tz4.a
    public boolean b() {
        return true;
    }

    @Override // tz4.a
    public py4.c c(nx4.c ui6, i8 msg) {
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        return new a(ui6, msg);
    }

    @Override // tz4.a
    public void d(nx4.c ui6, i8 msg, String str, tz4.w0 uiBlock) {
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        kotlin.jvm.internal.o.g(uiBlock, "uiBlock");
        this.f387769s = ui6;
        com.tencent.mm.ui.chatting.manager.i iVar = ui6.f315255c;
        hx4.y yVar = (hx4.y) iVar.a(hx4.y.class);
        if (yVar != null) {
            ((com.tencent.mm.ui.chatting.component.d6) yVar).j0(msg);
        }
        hx4.y yVar2 = (hx4.y) iVar.a(hx4.y.class);
        if (yVar2 != null) {
            ((com.tencent.mm.ui.chatting.component.d6) yVar2).i0(msg);
        }
        String strX1 = msg.X1();
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        rn0.q qVarU = rn0.q.u(strX1);
        h0Var.f292782d = qVarU;
        if (qVarU != null) {
            z.a(b0.f387603a, msg, qVarU, null);
            if (pz4.x0.c((rn0.q) h0Var.f292782d)) {
                uiBlock.c(new n(h0Var, ui6, msg));
            } else {
                uiBlock.c(o.f387723d);
            }
            uiBlock.c(new p(this, msg));
        }
        ju0.h hVarC = f0.c(msg, ui6);
        hVarC.f284201y = new q(ui6, msg);
        hVarC.f284202z = q(ui6);
        hx4.w wVar = (hx4.w) iVar.a(hx4.w.class);
        hVarC.A = wVar != null ? ((com.tencent.mm.ui.chatting.adapter.k) wVar).f186784s1 : null;
        uiBlock.c(new r(hVarC, msg, ui6));
        uiBlock.c(new s(this, msg, ui6));
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public d8 g(i8 i8Var, Context context, nx4.p talkerInfo) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(talkerInfo, "talkerInfo");
        return new a0(i8Var);
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void j(com.tencent.mm.ui.chatting.viewitems.g0 g0Var, nx4.c ui6, i8 msg, String str) {
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        b bVar = g0Var instanceof b ? (b) g0Var : null;
        if (bVar != null) {
            d(ui6, msg, str, new tz4.w0(new tz4.s0(bVar)));
        }
    }
}

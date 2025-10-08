package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ExDeviceHaveBindNetworkDeviceEvent;

/* loaded from: classes7.dex */
public final class p3 extends a0 implements tz4.a {

    /* renamed from: s, reason: collision with root package name */
    public nx4.c f192034s;

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if ((view != null ? view.getTag() : null) != null) {
            return view;
        }
        View ziVar = new zi(layoutInflater, R.layout.dzf);
        k3 k3Var = new k3();
        k3Var.a(ziVar, true);
        ziVar.setTag(k3Var);
        return ziVar;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean K(MenuItem item, nx4.c ui6, com.tencent.mm.storage.i8 msg) {
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        if (item.getItemId() == 111) {
            if (!com.tencent.mm.ui.chatting.q9.a(msg)) {
                tw4.e1.x(ui6.g(), ui6.g().getString(R.string.c96), "", ui6.g().getString(R.string.l_e), null);
                return false;
            }
            o3 o3Var = new o3(ui6, msg, this);
            Activity activityG = ui6.g();
            kotlin.jvm.internal.o.f(activityG, "getContext(...)");
            com.tencent.mm.ui.chatting.manager.z.a(msg, activityG, o3Var);
        }
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(tw4.g4 menu, View v16, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 msg) {
        kotlin.jvm.internal.o.g(menu, "menu");
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(msg, "msg");
        Object tag = v16.getTag();
        kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.ui.chatting.viewitems.ItemDataTag");
        int iC = ((gt) tag).c();
        nx4.c cVar = this.f192034s;
        rn0.q qVarU = rn0.q.u(cVar != null ? nt0.g9.l(cVar.B(), msg.j(), msg.J0()) : null);
        boolean z16 = false;
        if (qVarU == null) {
            return false;
        }
        ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
        String str = qVarU.f347415d;
        ((cs.c) i0Var).getClass();
        if (((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).Ra(com.tencent.mm.pluginsdk.model.app.w.i(str, false, false)) && !com.tencent.mm.ui.chatting.j3.h(msg) && !nt0.s9.w(msg) && !com.tencent.mm.ui.chatting.j3.g(msg) && !com.tencent.mm.ui.chatting.j3.z(msg)) {
            menu.c(iC, 111, 0, com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f48634i24), R.raw.icons_filled_share);
        }
        if (!((u60.n) ((t60.k) bv4.n0.c(t60.k.class))).da(msg)) {
            ExDeviceHaveBindNetworkDeviceEvent exDeviceHaveBindNetworkDeviceEvent = new ExDeviceHaveBindNetworkDeviceEvent();
            long msgId = msg.getMsgId();
            dl.d6 d6Var = exDeviceHaveBindNetworkDeviceEvent.f51489g;
            d6Var.f212577a = msgId;
            d6Var.f212578b = msg.V0();
            exDeviceHaveBindNetworkDeviceEvent.e();
            if (exDeviceHaveBindNetworkDeviceEvent.f51490h.f212685a) {
                menu.c(iC, 129, 0, v16.getContext().getString(R.string.b3x), R.raw.icons_filled_open);
            }
        }
        if (nt0.s9.z(msg)) {
            menu.clear();
        }
        nx4.c cVar2 = this.f192034s;
        if (cVar2 != null && !cVar2.D()) {
            z16 = true;
        }
        if (z16) {
            menu.c(iC, 100, 0, com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.b3p), R.raw.icons_filled_delete);
        }
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c ui6, com.tencent.mm.storage.i8 msg) {
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        if (((fn.e) ((iz4.e) bv4.n0.c(iz4.e.class))).Ia(ui6.g(), msg.G, null)) {
            return false;
        }
        com.tencent.mm.modelstat.b.d(msg, com.tencent.mm.modelstat.a.Click, ui6.f315269q, ui6.k());
        ((we3.x) ((jp1.t) bv4.n0.c(jp1.t.class))).ga(msg.V0(), 1);
        if (msg.j() == null) {
            return false;
        }
        rn0.q qVarU = rn0.q.u(nt0.g9.l(ui6.B(), msg.j(), msg.J0()));
        ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
        kotlin.jvm.internal.o.d(qVarU);
        String str = qVarU.f347415d;
        ((cs.c) i0Var).getClass();
        com.tencent.mm.pluginsdk.model.app.m mVarI = com.tencent.mm.pluginsdk.model.app.w.i(str, false, false);
        String strP = a0.p(ui6, msg);
        if (mVarI != null) {
            com.tencent.mm.ui.chatting.l5.d(ui6, qVarU, strP, mVarI, msg.P0(), ui6.v());
        }
        return w3.a(x3.f193011a, qVarU, ui6);
    }

    @Override // tz4.a
    public boolean b() {
        return true;
    }

    @Override // tz4.a
    public py4.c c(nx4.c ui6, com.tencent.mm.storage.i8 msg) {
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        return new l3(ui6, msg);
    }

    @Override // tz4.a
    public void d(nx4.c ui6, com.tencent.mm.storage.i8 msg, String str, tz4.w0 uiBlock) {
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        kotlin.jvm.internal.o.g(uiBlock, "uiBlock");
        this.f192034s = ui6;
        uiBlock.c(new m3(x3.f193011a.b(msg, ui6)));
        uiBlock.c(new n3(this, ui6, msg));
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void j(g0 g0Var, nx4.c ui6, com.tencent.mm.storage.i8 msg, String str) {
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        k3 k3Var = g0Var instanceof k3 ? (k3) g0Var : null;
        if (k3Var != null) {
            d(ui6, msg, str, new tz4.w0(new tz4.s0(k3Var)));
        }
    }
}

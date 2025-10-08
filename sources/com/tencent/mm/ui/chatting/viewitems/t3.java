package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ExDeviceHaveBindNetworkDeviceEvent;

/* loaded from: classes7.dex */
public final class t3 extends a0 implements tz4.a {

    /* renamed from: s, reason: collision with root package name */
    public nx4.c f192625s;

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if ((view != null ? view.getTag() : null) != null) {
            return view;
        }
        View ziVar = new zi(layoutInflater, R.layout.dzu);
        k3 k3Var = new k3();
        k3Var.a(ziVar, true);
        ziVar.setTag(k3Var);
        return ziVar;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean K(MenuItem item, nx4.c ui6, com.tencent.mm.storage.i8 msg) {
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        if (item.getItemId() == 111) {
            s3 s3Var = new s3(ui6, msg, this);
            Activity activityG = ui6.g();
            kotlin.jvm.internal.o.f(activityG, "getContext(...)");
            com.tencent.mm.ui.chatting.manager.z.a(msg, activityG, s3Var);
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
        if (msg.j() == null) {
            return true;
        }
        nx4.c cVar = this.f192625s;
        rn0.q qVarU = rn0.q.u(cVar != null ? nt0.g9.l(cVar.B(), msg.j(), msg.J0()) : null);
        if (qVarU == null) {
            return true;
        }
        ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
        String str = qVarU.f347415d;
        ((cs.c) i0Var).getClass();
        boolean z16 = false;
        com.tencent.mm.pluginsdk.model.app.m mVarI = com.tencent.mm.pluginsdk.model.app.w.i(str, false, false);
        if (!nt0.s9.z(msg) && !nt0.s9.w(msg) && ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).Ra(mVarI) && !com.tencent.mm.ui.chatting.j3.h(msg) && !com.tencent.mm.ui.chatting.j3.g(msg) && !com.tencent.mm.ui.chatting.j3.z(msg) && msg.S0() != 1) {
            menu.c(iC, 111, 0, com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f48634i24), R.raw.icons_filled_share);
        }
        if ((msg.L1() || msg.k2() == 1) && a0.H(msg, this.f192625s) && a0.F(msg.V0())) {
            nx4.c cVar2 = this.f192625s;
            if ((cVar2 == null || cVar2.y()) ? false : true) {
                menu.c(iC, 123, 0, v16.getContext().getString(R.string.f46841b40), R.raw.icons_filled_previous);
            }
        }
        if (!nt0.s9.z(msg)) {
            oq4.l.g("favorite");
            if ((mVarI == null || !mVarI.k()) && qVarU.f347474r2 == 0 && com.tencent.mm.ui.chatting.q9.b((com.tencent.mm.pluginsdk.ui.tools.h0) qVarU.x(com.tencent.mm.pluginsdk.ui.tools.h0.class))) {
                menu.c(iC, 116, 0, v16.getContext().getString(R.string.hjg), R.raw.icons_filled_favorites);
            }
        }
        if (!((u60.n) ((t60.k) bv4.n0.c(t60.k.class))).da(msg)) {
            ExDeviceHaveBindNetworkDeviceEvent exDeviceHaveBindNetworkDeviceEvent = new ExDeviceHaveBindNetworkDeviceEvent();
            long msgId = msg.getMsgId();
            dl.d6 d6Var = exDeviceHaveBindNetworkDeviceEvent.f51489g;
            d6Var.f212577a = msgId;
            d6Var.f212578b = msg.V0();
            exDeviceHaveBindNetworkDeviceEvent.e();
            if (!nt0.s9.z(msg) && exDeviceHaveBindNetworkDeviceEvent.f51490h.f212685a) {
                menu.c(iC, 129, 0, v16.getContext().getString(R.string.b3x), R.raw.icons_filled_open);
            }
        }
        nx4.c cVar3 = this.f192625s;
        if (cVar3 != null && !cVar3.D()) {
            z16 = true;
        }
        if (z16) {
            menu.c(iC, 100, 0, com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.b3p), R.raw.icons_filled_delete);
        }
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c ui6, com.tencent.mm.storage.i8 msg) {
        rn0.q qVarU;
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        if (((fn.e) ((iz4.e) bv4.n0.c(iz4.e.class))).Ia(ui6.g(), msg.G, null)) {
            return false;
        }
        ((we3.x) ((jp1.t) bv4.n0.c(jp1.t.class))).ga(msg.V0(), 1);
        String strJ = msg.j();
        if (strJ == null || (qVarU = rn0.q.u(strJ)) == null) {
            return false;
        }
        ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
        String str = qVarU.f347415d;
        ((cs.c) i0Var).getClass();
        com.tencent.mm.pluginsdk.model.app.m mVarG = com.tencent.mm.pluginsdk.model.app.w.g(str);
        if (mVarG != null && !com.tencent.mm.sdk.platformtools.x8.K0(mVarG.field_appId)) {
            com.tencent.mm.ui.chatting.l5.d(ui6, qVarU, nt0.w1.s(), mVarG, msg.P0(), ui6.v());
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
        this.f192625s = ui6;
        uiBlock.c(new q3(x3.f193011a.b(msg, ui6)));
        uiBlock.c(new r3(this, ui6, msg));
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

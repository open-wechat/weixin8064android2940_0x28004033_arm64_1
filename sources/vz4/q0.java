package vz4;

import android.app.Activity;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ExDeviceHaveBindNetworkDeviceEvent;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.j3;
import com.tencent.mm.ui.chatting.viewitems.gt;
import dl.d6;
import nt0.s9;
import tw4.g4;

/* loaded from: classes7.dex */
public final class q0 {
    public q0(kotlin.jvm.internal.i iVar) {
    }

    public static final void a(q0 q0Var, com.tencent.mm.ui.chatting.viewitems.a0 a0Var, nx4.c cVar, i8 i8Var, String str, tz4.w0 w0Var, boolean z16) {
        q0Var.getClass();
        String strX1 = i8Var.X1();
        if (!(true ^ (strX1 == null || wk5.n0.K(strX1)))) {
            strX1 = null;
        }
        if (strX1 == null) {
            return;
        }
        qn4.c cVar2 = new qn4.c();
        cVar2.fromXml(strX1);
        bn4.b bVarM = cVar2.m();
        if (bVarM == null) {
            return;
        }
        ju0.o oVar = new ju0.o();
        xn4.w wVar = new xn4.w();
        wVar.fromXml(bVarM.getString(bVarM.f17155e + 43));
        oVar.f284242g = wVar;
        oVar.f284239d = i8Var.getMsgId();
        String strV0 = i8Var.V0();
        kotlin.jvm.internal.o.f(strV0, "getTalker(...)");
        oVar.f284240e = strV0;
        w0Var.c(new o0(i8Var, cVar, oVar, a0Var));
    }

    public static final boolean b(q0 q0Var, g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, i8 i8Var, nx4.c cVar) {
        q0Var.getClass();
        Object tag = view.getTag();
        kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.ui.chatting.viewitems.ItemDataTag");
        int iC = ((gt) tag).c();
        if (!s9.w(i8Var) && !j3.g(i8Var) && !j3.z(i8Var)) {
            g4Var.c(iC, 111, 0, cVar.q().getString(R.string.f48634i24), R.raw.icons_filled_share);
        }
        g4Var.c(iC, 116, 0, view.getContext().getString(R.string.hjg), R.raw.icons_filled_favorites);
        if (!((u60.n) ((t60.k) bv4.n0.c(t60.k.class))).da(i8Var)) {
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
        if (s9.z(i8Var)) {
            g4Var.clear();
        }
        if ((i8Var.L1() || i8Var.k2() == 1) && com.tencent.mm.ui.chatting.viewitems.a0.H(i8Var, cVar) && com.tencent.mm.ui.chatting.viewitems.a0.F(i8Var.V0()) && !cVar.y()) {
            g4Var.c(iC, 123, 0, view.getContext().getString(R.string.f46841b40), R.raw.icons_filled_previous);
        }
        if (!cVar.D()) {
            g4Var.c(iC, 100, 0, cVar.q().getString(R.string.b3p), R.raw.icons_filled_delete);
        }
        return true;
    }

    public static final boolean c(q0 q0Var, MenuItem menuItem, nx4.c cVar, i8 i8Var) {
        q0Var.getClass();
        if (menuItem.getItemId() != 111) {
            return false;
        }
        p0 p0Var = new p0(cVar, i8Var);
        Activity activityG = cVar.g();
        kotlin.jvm.internal.o.f(activityG, "getContext(...)");
        com.tencent.mm.ui.chatting.manager.z.a(i8Var, activityG, p0Var);
        return true;
    }
}

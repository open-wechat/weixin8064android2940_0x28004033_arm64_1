package vz4;

import android.app.Activity;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ExDeviceHaveBindNetworkDeviceEvent;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.ac;
import com.tencent.mm.ui.chatting.j3;
import com.tencent.mm.ui.chatting.viewitems.gt;
import dl.d6;
import nt0.g9;
import nt0.s9;
import tw4.g4;

/* loaded from: classes7.dex */
public final class o1 {
    public o1(kotlin.jvm.internal.i iVar) {
    }

    public static final ju0.q a(o1 o1Var, nx4.c cVar, i8 i8Var) {
        o1Var.getClass();
        String strX1 = i8Var.X1();
        if (!(true ^ (strX1 == null || wk5.n0.K(strX1)))) {
            strX1 = null;
        }
        if (strX1 == null) {
            return new ju0.q();
        }
        qn4.c cVar2 = new qn4.c();
        cVar2.fromXml(strX1);
        bn4.b bVarM = cVar2.m();
        if (bVarM == null) {
            return new ju0.q();
        }
        ju0.q qVar = new ju0.q();
        int i16 = bVarM.f437858d;
        qVar.f284253d = bVarM.getString(i16 + 2);
        qVar.f284254e = bVarM.getString(i16 + 3);
        qVar.f284256g = new k1(cVar, cVar2, bVarM);
        qVar.f284257h = new l1(i8Var, cVar, bVarM);
        qVar.f284258i = new m1(cVar, i8Var);
        return qVar;
    }

    public static final boolean b(o1 o1Var, g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, i8 i8Var, nx4.c cVar) {
        o1Var.getClass();
        Object tag = view.getTag();
        kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.ui.chatting.viewitems.ItemDataTag");
        int iC = ((gt) tag).c();
        int iR = com.tencent.mm.pluginsdk.model.app.t0.r(g9.l(cVar.B(), i8Var.j(), i8Var.J0()));
        qn4.c cVar2 = new qn4.c();
        String strX1 = i8Var.X1();
        if (strX1 == null) {
            strX1 = "";
        }
        cVar2.fromXml(strX1);
        bn4.b bVarM = cVar2.m();
        boolean z16 = false;
        if (bVarM != null) {
            ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
            String string = bVarM.getString(bVarM.f437858d + 0);
            ((cs.c) i0Var).getClass();
            if (((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).Ra(com.tencent.mm.pluginsdk.model.app.w.i(string, false, false)) && !j3.h(i8Var) && !s9.w(i8Var) && !j3.g(i8Var) && !j3.z(i8Var)) {
                g4Var.c(iC, 111, 0, cVar.q().getString(R.string.f48634i24), R.raw.icons_filled_share);
            }
            bn4.a aVar = (bn4.a) bVarM.getCustom(bVarM.f17155e + 8);
            long j16 = aVar != null ? aVar.getLong(aVar.f437857d + 0) : 0L;
            if ((j16 <= 0 || (j16 > 0 && iR >= 100)) && bu0.z.d() && !cVar.D()) {
                g4Var.add(iC, 114, 0, view.getContext().getString(R.string.b3l));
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
            z16 = true;
            if ((i8Var.L1() || i8Var.k2() == 1) && com.tencent.mm.ui.chatting.viewitems.a0.H(i8Var, cVar) && com.tencent.mm.ui.chatting.viewitems.a0.F(i8Var.V0()) && !cVar.y()) {
                g4Var.c(iC, 123, 0, view.getContext().getString(R.string.f46841b40), R.raw.icons_filled_previous);
            }
            if (!cVar.D()) {
                g4Var.c(iC, 100, 0, cVar.q().getString(R.string.b3p), R.raw.icons_filled_delete);
            }
        }
        return z16;
    }

    public static final boolean c(o1 o1Var, MenuItem menuItem, nx4.c cVar, i8 i8Var) {
        o1Var.getClass();
        int itemId = menuItem.getItemId();
        if (itemId == 111) {
            n1 n1Var = new n1(cVar, i8Var);
            Activity activityG = cVar.g();
            kotlin.jvm.internal.o.f(activityG, "getContext(...)");
            com.tencent.mm.ui.chatting.manager.z.a(i8Var, activityG, n1Var);
        } else {
            if (itemId != 114 || i8Var.j() == null) {
                return false;
            }
            ac.b(i8Var, g9.l(cVar.B(), i8Var.j(), i8Var.J0()), cVar.g(), 128);
        }
        return true;
    }
}

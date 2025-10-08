package com.tencent.mm.ui.chatting.viewitems;

import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ExDeviceHaveBindNetworkDeviceEvent;
import gf5.jx;

/* loaded from: classes7.dex */
public abstract class zf {
    public static boolean a(a0 a0Var, nx4.c cVar, tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 i8Var, boolean z16) {
        rn0.q qVarU;
        int iC = ((gt) view.getTag()).c();
        if (i8Var.j() != null && (qVarU = rn0.q.u(nt0.g9.l(cVar.B(), i8Var.j(), i8Var.J0()))) != null) {
            if (93 != qVarU.f347435i) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemAppMsgTingCategory", "onCreateContextMenu(from), not ting list type, but enter here.", null);
            } else {
                ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
                String str = qVarU.f347415d;
                ((cs.c) i0Var).getClass();
                com.tencent.mm.pluginsdk.model.app.m mVarI = com.tencent.mm.pluginsdk.model.app.w.i(str, false, false);
                if (((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).Ra(mVarI) && !com.tencent.mm.ui.chatting.j3.h(i8Var) && !com.tencent.mm.ui.chatting.j3.g(i8Var) && i8Var.S0() != 1) {
                    g4Var.c(iC, 111, 0, cVar.q().getString(R.string.f48634i24), R.raw.icons_filled_share);
                }
                if (!z16 && ((i8Var.S0() == 2 || i8Var.S0() == 3 || i8Var.k2() == 1) && a0.H(i8Var, cVar) && a0.F(i8Var.V0()) && !cVar.y())) {
                    g4Var.c(iC, 123, 0, view.getContext().getString(R.string.f46841b40), R.raw.icons_filled_previous);
                }
                oq4.l.g("favorite");
                if (mVarI == null || !mVarI.k()) {
                    g4Var.c(iC, 116, 0, view.getContext().getString(R.string.hjg), R.raw.icons_filled_favorites);
                }
                ExDeviceHaveBindNetworkDeviceEvent exDeviceHaveBindNetworkDeviceEvent = new ExDeviceHaveBindNetworkDeviceEvent();
                long msgId = i8Var.getMsgId();
                dl.d6 d6Var = exDeviceHaveBindNetworkDeviceEvent.f51489g;
                d6Var.f212577a = msgId;
                d6Var.f212578b = i8Var.V0();
                exDeviceHaveBindNetworkDeviceEvent.e();
                if (exDeviceHaveBindNetworkDeviceEvent.f51490h.f212685a) {
                    g4Var.c(iC, 129, 0, view.getContext().getString(R.string.b3x), R.raw.icons_filled_open);
                }
                if (!cVar.D()) {
                    g4Var.c(iC, 100, 0, cVar.q().getString(R.string.b3p), R.raw.icons_filled_delete);
                }
            }
        }
        return true;
    }

    public static boolean b(a0 a0Var, MenuItem menuItem, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        if (menuItem.getItemId() != 111) {
            return false;
        }
        if (com.tencent.mm.ui.chatting.q9.a(i8Var)) {
            x1.d(cVar, i8Var, a0Var.w(cVar, i8Var), 2000, new vf(i8Var, a0Var));
            return false;
        }
        tw4.e1.x(cVar.g(), cVar.g().getString(R.string.c96), "", cVar.g().getString(R.string.l_e), null);
        return false;
    }

    public static boolean c(a0 a0Var, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        com.tencent.mm.modelstat.b.d(i8Var, com.tencent.mm.modelstat.a.Click, cVar.f315269q, cVar.k());
        ((we3.x) ((jp1.t) bv4.n0.c(jp1.t.class))).ga(i8Var.V0(), 1);
        if (i8Var.j() == null) {
            return false;
        }
        return d(rn0.q.u(nt0.g9.l(cVar.B(), i8Var.j(), i8Var.J0())), cVar, i8Var);
    }

    public static boolean d(rn0.q content, nx4.c cVar, com.tencent.mm.storage.i8 msgInfo) {
        com.tencent.mm.ui.chatting.d6 d6Var = com.tencent.mm.ui.chatting.d6.f188462a;
        kotlin.jvm.internal.o.g(content, "content");
        kotlin.jvm.internal.o.g(msgInfo, "msgInfo");
        x74.a aVar = (x74.a) content.x(x74.a.class);
        if (aVar == null) {
            return false;
        }
        jx jxVarU = x74.d.u(aVar.f421284c);
        if (jxVarU != null) {
            d6Var.b(msgInfo, jxVarU, content.f347415d);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingMusicPlayHelper", "goToCategory categoryItem parse failed", null);
        }
        return true;
    }
}

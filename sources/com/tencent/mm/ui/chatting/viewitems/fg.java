package com.tencent.mm.ui.chatting.viewitems;

import android.content.Context;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ExDeviceHaveBindNetworkDeviceEvent;
import gf5.jx;
import gf5.vc0;

/* loaded from: classes7.dex */
public abstract class fg {
    public static boolean a(a0 a0Var, nx4.c cVar, tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 i8Var, boolean z16) {
        rn0.q qVarU;
        int iC = ((gt) view.getTag()).c();
        if (i8Var.j() != null && (qVarU = rn0.q.u(nt0.g9.l(cVar.B(), i8Var.j(), i8Var.J0()))) != null) {
            if (118 != qVarU.f347435i) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemAppMsgTingChatRoom", "onCreateContextMenu(from), not ting chatroom type, but enter here.", null);
            } else {
                ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
                String str = qVarU.f347415d;
                ((cs.c) i0Var).getClass();
                if (((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).Ra(com.tencent.mm.pluginsdk.model.app.w.i(str, false, false)) && !com.tencent.mm.ui.chatting.j3.h(i8Var) && !com.tencent.mm.ui.chatting.j3.g(i8Var) && i8Var.S0() != 1) {
                    g4Var.c(iC, 111, 0, cVar.q().getString(R.string.f48634i24), R.raw.icons_filled_share);
                }
                if (!z16 && ((i8Var.S0() == 2 || i8Var.S0() == 3 || i8Var.k2() == 1) && a0.H(i8Var, cVar) && a0.F(i8Var.V0()) && !cVar.y())) {
                    g4Var.c(iC, 123, 0, view.getContext().getString(R.string.f46841b40), R.raw.icons_filled_previous);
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
            x1.d(cVar, i8Var, a0Var.w(cVar, i8Var), 2000, new ag(i8Var, a0Var));
            return false;
        }
        tw4.e1.x(cVar.g(), cVar.g().getString(R.string.c96), "", cVar.g().getString(R.string.l_e), null);
        return false;
    }

    public static boolean c(a0 a0Var, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        com.tencent.mm.modelstat.b.d(i8Var, com.tencent.mm.modelstat.a.Click, cVar.f315269q, cVar.k());
        boolean z16 = true;
        ((we3.x) ((jp1.t) bv4.n0.c(jp1.t.class))).ga(i8Var.V0(), 1);
        if (i8Var.j() == null) {
            return false;
        }
        rn0.q content = rn0.q.u(nt0.g9.l(cVar.B(), i8Var.j(), i8Var.J0()));
        kotlin.jvm.internal.o.g(content, "content");
        x74.b bVar = (x74.b) content.x(x74.b.class);
        if (bVar == null) {
            z16 = false;
        } else {
            jx jxVarU = x74.d.u(bVar.f421288c);
            if (jxVarU != null) {
                vj.h9 h9VarKa = ((f74.k8) ((vj.i9) bv4.n0.c(vj.i9.class))).Ka();
                Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                vj.h9.a(h9VarKa, context, jxVarU, vc0.TingScene_Chat, false, null, 24, null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingMusicPlayHelper", "openChatRoomCategoryItem categoryItem parse failed", null);
            }
        }
        return z16;
    }
}

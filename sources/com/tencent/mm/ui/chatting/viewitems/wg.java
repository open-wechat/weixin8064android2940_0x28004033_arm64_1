package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public abstract class wg {
    public static boolean a(nx4.c cVar, tw4.g4 g4Var, View view, com.tencent.mm.storage.i8 i8Var) {
        int iC = ((gt) view.getTag()).c();
        rn0.q qVarU = rn0.q.u(nt0.g9.l(cVar.B(), i8Var.j(), i8Var.J0()));
        if (qVarU == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingItemAppMsgWeishiVideo", "createContextMenu, content is null", null);
            return true;
        }
        ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
        String str = qVarU.f347415d;
        ((cs.c) i0Var).getClass();
        if (!((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).Ra(com.tencent.mm.pluginsdk.model.app.w.i(str, false, false)) || com.tencent.mm.ui.chatting.j3.h(i8Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgWeishiVideo", "createContextMenu, do not show transmit menu", null);
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgWeishiVideo", "createContextMenu, show transmit menu", null);
        g4Var.c(iC, 111, 0, view.getContext().getString(R.string.f48634i24), R.raw.icons_filled_share);
        return true;
    }
}

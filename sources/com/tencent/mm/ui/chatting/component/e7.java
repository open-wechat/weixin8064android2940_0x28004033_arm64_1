package com.tencent.mm.ui.chatting.component;

import androidx.recyclerview.widget.RecyclerView;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;

@ym.c(exportInterface = hx4.d1.class)
/* loaded from: classes7.dex */
public final class e7 extends a implements hx4.d1 {
    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void G() {
        ((pb0.p3) ((qb0.f0) bv4.n0.c(qb0.f0.class))).getClass();
        ((HashSet) com.tencent.mm.plugin.wallet_core.utils.h1.f170870c).clear();
    }

    @Override // ym.d
    public void V(RecyclerView recyclerView, c75.w0 w0Var) {
        LinkedList linkedList;
        ((pb0.p3) ((qb0.f0) bv4.n0.c(qb0.f0.class))).getClass();
        if (!com.tencent.mm.plugin.wallet_core.utils.h1.f170869b || w0Var == null || (linkedList = w0Var.f20470i) == null || linkedList.isEmpty()) {
            return;
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            c75.c cVar = ((c75.x0) it.next()).f20472a;
            py4.c cVar2 = cVar instanceof py4.c ? (py4.c) cVar : null;
            qb0.f0 f0Var = (qb0.f0) bv4.n0.c(qb0.f0.class);
            com.tencent.mm.storage.i8 i8Var = cVar2 != null ? cVar2.f331873e : null;
            ((pb0.p3) f0Var).getClass();
            com.tencent.mm.plugin.wallet_core.utils.h1 h1Var = com.tencent.mm.plugin.wallet_core.utils.h1.f170868a;
            if (i8Var != null) {
                if (h1Var.c(i8Var) || h1Var.b(i8Var)) {
                    ((rd5.t0) rd5.t0.f344539d).h(new com.tencent.mm.plugin.wallet_core.utils.g1(i8Var), "WcPayMessageReporter-WxPluginMessage");
                }
            }
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void y() {
        ((pb0.p3) ((qb0.f0) bv4.n0.c(qb0.f0.class))).getClass();
        com.tencent.mm.plugin.wallet_core.utils.h1 h1Var = com.tencent.mm.plugin.wallet_core.utils.h1.f170868a;
        com.tencent.mm.plugin.wallet_core.utils.h1.f170869b = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_android_pay_msg_report_config, false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WcPayPluginMessageReportor", "[isOpenSwitch] " + com.tencent.mm.plugin.wallet_core.utils.h1.f170869b + ' ', null);
    }
}

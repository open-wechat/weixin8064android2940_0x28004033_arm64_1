package com.tencent.mm.ui;

import com.tencent.mm.R;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.jc5;
import wq4.md3;
import wq4.qf4;
import wq4.ul0;

/* loaded from: classes7.dex */
public class h0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.n1 f195614d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i0 f195615e;

    public h0(i0 i0Var, com.tencent.mm.modelbase.n1 n1Var) {
        this.f195615e = i0Var;
        this.f195614d = n1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        i0 i0Var;
        LinkedList linkedList = ((md3) ((com.tencent.mm.modelsimple.p0) this.f195614d).f67250e.f66621b.f66604a).f404857d;
        LinkedList linkedList2 = new LinkedList();
        if (linkedList != null) {
            Iterator it = linkedList.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                i0Var = this.f195615e;
                if (!zHasNext) {
                    break;
                }
                jc5 jc5Var = (jc5) it.next();
                q0 q0Var = new q0(i0Var.f195729d);
                q0Var.f196369i = jc5Var;
                q0Var.f196364d = jc5Var.f402272f * 1000;
                int i16 = jc5Var.f402273g;
                q0Var.f196365e = i16;
                q0Var.f196370j = jc5Var.f402270d;
                if (i16 == 1) {
                    qf4 qf4Var = new qf4();
                    try {
                        qf4Var.parseFrom(jc5Var.f402274h.f181696a);
                    } catch (IOException e16) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.emoji.AllRemindMsgUI", "[onSceneEnd] %s", e16.toString());
                    }
                    q0Var.f196363c = qf4Var.f408239d;
                    String str = qf4Var.f408241f;
                    q0Var.f196361a = str;
                    q0Var.f196366f = qf4Var.f408242g;
                    if (str != null) {
                        if (com.tencent.mm.storage.d3.E4(str)) {
                            com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(q0Var.f196361a, true);
                            if (d3VarN != null) {
                                q0Var.f196362b = com.tencent.mm.sdk.platformtools.x8.K0(d3VarN.F0()) ? d3VarN.S0() : d3VarN.F0();
                            }
                            q0Var.f196362b = com.tencent.mm.sdk.platformtools.x8.K0(q0Var.f196362b) ? i0Var.f195729d.getString(R.string.b5v) : q0Var.f196362b;
                        } else {
                            com.tencent.mm.storage.d3 d3VarN2 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(q0Var.f196361a, true);
                            q0Var.f196362b = d3VarN2.l2() == null ? d3VarN2.k2() : d3VarN2.l2();
                        }
                    }
                } else if (i16 == 2) {
                    ul0 ul0Var = new ul0();
                    try {
                        ul0Var.parseFrom(jc5Var.f402274h.f181696a);
                    } catch (IOException e17) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.emoji.AllRemindMsgUI", "[onSceneEnd] %s", e17.toString());
                    }
                    q0Var.f196363c = ul0Var.f411711d;
                    q0Var.f196367g = ul0Var.f411713f;
                    q0Var.f196368h = ul0Var.f411714g;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.AllRemindMsgUI", "[onSceneEnd] getRemind:%s", q0Var);
                linkedList2.add(q0Var);
            }
            i0Var.f195729d.f184981i = linkedList2;
        }
        com.tencent.mm.sdk.platformtools.x3.h(new g0(this));
    }
}

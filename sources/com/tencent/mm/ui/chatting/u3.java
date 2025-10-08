package com.tencent.mm.ui.chatting;

import com.tencent.mm.message.OnAppBrandAppMessageRetransmitEvent;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes7.dex */
public class u3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f190223d;

    public u3(List list) {
        this.f190223d = list;
    }

    @Override // java.lang.Runnable
    public void run() {
        rn0.q qVarU;
        List<com.tencent.mm.storage.i8> list = this.f190223d;
        if (com.tencent.mm.sdk.platformtools.x8.L0(list)) {
            return;
        }
        for (com.tencent.mm.storage.i8 i8Var : list) {
            if (i8Var.n2() && (qVarU = rn0.q.u(i8Var.j())) != null && qVarU.x(rn0.a.class) != null) {
                OnAppBrandAppMessageRetransmitEvent onAppBrandAppMessageRetransmitEvent = new OnAppBrandAppMessageRetransmitEvent();
                onAppBrandAppMessageRetransmitEvent.f64977g = qVarU;
                onAppBrandAppMessageRetransmitEvent.e();
            }
            if (i8Var.w2()) {
                LinkedList<rn0.q0> linkedList = ((com.tencent.mm.plugin.biz.a) ((ui1.l) bv4.n0.c(ui1.l.class))).ga(i8Var.getMsgId(), i8Var.j()).f347349i;
                if (linkedList != null) {
                    for (rn0.q0 q0Var : linkedList) {
                        if (!com.tencent.mm.sdk.platformtools.x8.K0(q0Var.f347525w) && vt0.m.a(q0Var.f347520r)) {
                            wt0.d0.f417016a.n(new v3(q0Var), q0Var.f347525w, null, ((yb1.j) ((vt0.n0) bv4.n0.c(vt0.n0.class))).fa(112, 90));
                        }
                    }
                }
            }
        }
    }
}

package com.tencent.mm.plugin.remittance.ui;

import java.util.Iterator;

/* loaded from: classes10.dex */
public class k5 implements tw4.o4 {

    /* renamed from: d */
    public final /* synthetic */ m5 f148469d;

    public k5(m5 m5Var) {
        this.f148469d = m5Var;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        com.tencent.mm.plugin.remittance.model.v0 v0Var;
        Iterator it = this.f148469d.f148514d.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            com.tencent.mm.plugin.remittance.model.e1 e1Var = (com.tencent.mm.plugin.remittance.model.e1) it.next();
            if (!com.tencent.mm.sdk.platformtools.x8.K0(e1Var.f147501a) && (v0Var = e1Var.f147502b) != null && v0Var.f147726a != 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailUI", " add option :%s", e1Var.f147501a);
                g4Var.f(i16, e1Var.f147501a);
            }
            i16++;
        }
    }
}

package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import java.util.Iterator;

/* loaded from: classes6.dex */
public class d6 implements tw4.o4 {

    /* renamed from: d */
    public final /* synthetic */ f6 f168131d;

    public d6(f6 f6Var) {
        this.f168131d = f6Var;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        Iterator it = this.f168131d.f168156a.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            g4Var.add(0, i16, 0, ((String) it.next()).split("\\|\\|")[0]);
            i16++;
        }
    }
}

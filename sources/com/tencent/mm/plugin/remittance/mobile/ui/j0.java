package com.tencent.mm.plugin.remittance.mobile.ui;

import tw4.g4;
import tw4.o4;
import wq4.kt3;

/* loaded from: classes10.dex */
public class j0 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f147371d;

    public j0(m0 m0Var) {
        this.f147371d = m0Var;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        int i16 = 0;
        while (true) {
            m0 m0Var = this.f147371d;
            if (i16 >= m0Var.f147383d.f147278s.f396320i.size()) {
                return;
            }
            g4Var.f(i16, ((kt3) m0Var.f147383d.f147278s.f396320i.get(i16)).f403433d);
            i16++;
        }
    }
}

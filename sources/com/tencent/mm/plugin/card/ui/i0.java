package com.tencent.mm.plugin.card.ui;

import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class i0 implements tw4.o4 {

    /* renamed from: d */
    public final /* synthetic */ m0 f89647d;

    public i0(m0 m0Var) {
        this.f89647d = m0Var;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        int i16 = 0;
        while (true) {
            m0 m0Var = this.f89647d;
            if (i16 >= m0Var.f89696d.S.size()) {
                return;
            }
            if ("menu_func_delete".equals(m0Var.f89696d.Q.get(Integer.valueOf(i16)))) {
                g4Var.d(i16, m0Var.f89696d.f89558e.getResources().getColor(R.color.ac), (CharSequence) m0Var.f89696d.S.get(i16));
            } else {
                g4Var.f(i16, (CharSequence) m0Var.f89696d.S.get(i16));
            }
            i16++;
        }
    }
}

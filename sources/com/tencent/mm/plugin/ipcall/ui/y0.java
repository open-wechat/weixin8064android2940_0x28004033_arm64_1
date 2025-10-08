package com.tencent.mm.plugin.ipcall.ui;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.tools.j7;

/* loaded from: classes10.dex */
public class y0 implements j7 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ IPCallContactUI f134606d;

    public y0(IPCallContactUI iPCallContactUI) {
        this.f134606d = iPCallContactUI;
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void I0() {
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void J1() {
        IPCallContactUI iPCallContactUI = this.f134606d;
        iPCallContactUI.f134084m.setVisibility(0);
        iPCallContactUI.f134081g.setVisibility(8);
        iPCallContactUI.f134085n.setVisibility(8);
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void O5() {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12767, 1);
        IPCallContactUI iPCallContactUI = this.f134606d;
        iPCallContactUI.f134084m.setVisibility(0);
        iPCallContactUI.f134081g.setVisibility(8);
        iPCallContactUI.f134085n.setVisibility(8);
        iPCallContactUI.f134094w = false;
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void P4(String str) {
        IPCallContactUI iPCallContactUI = this.f134606d;
        iPCallContactUI.f134088q = str;
        com.tencent.mm.sdk.platformtools.q3 q3Var = iPCallContactUI.f134095x;
        Runnable runnable = iPCallContactUI.f134093v;
        q3Var.removeCallbacks(runnable);
        q3Var.postDelayed(runnable, 200L);
        if (x8.K0(str)) {
            return;
        }
        iPCallContactUI.f134084m.setVisibility(8);
        iPCallContactUI.f134081g.setVisibility(0);
        iPCallContactUI.f134085n.setVisibility(8);
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void T2() {
        IPCallContactUI iPCallContactUI = this.f134606d;
        iPCallContactUI.f134088q = "";
        com.tencent.mm.sdk.platformtools.q3 q3Var = iPCallContactUI.f134095x;
        Runnable runnable = iPCallContactUI.f134093v;
        q3Var.removeCallbacks(runnable);
        q3Var.postDelayed(runnable, 200L);
        iPCallContactUI.f134094w = true;
        iPCallContactUI.f134082h.notifyDataSetChanged();
        iPCallContactUI.f134084m.setVisibility(8);
        iPCallContactUI.f134081g.setVisibility(0);
        iPCallContactUI.f134085n.setVisibility(0);
    }

    @Override // com.tencent.mm.ui.tools.j7
    public boolean h5(String str) {
        return false;
    }
}

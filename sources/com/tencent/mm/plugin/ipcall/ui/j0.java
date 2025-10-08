package com.tencent.mm.plugin.ipcall.ui;

import com.tencent.mm.sdk.platformtools.x8;
import wq4.ii3;

/* loaded from: classes10.dex */
public class j0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f134401d;

    public j0(m0 m0Var) {
        this.f134401d = m0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        ii3 ii3VarE = cz2.f.e();
        m0 m0Var = this.f134401d;
        if (ii3VarE == null) {
            m0Var.f134459f.setText("");
            m0Var.f134460g.setText("");
            m0Var.f134460g.setVisibility(8);
            return;
        }
        m0Var.f134459f.setText(ii3VarE.f401612m);
        if (x8.K0(ii3VarE.f401620u)) {
            m0Var.f134460g.setText("");
            m0Var.f134460g.setVisibility(8);
        } else {
            m0Var.f134460g.setText(ii3VarE.f401620u);
            m0Var.f134460g.setVisibility(0);
        }
    }
}

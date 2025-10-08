package com.tencent.mm.plugin.game.luggage.page;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public class a1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f131454d;

    public a1(c1 c1Var) {
        this.f131454d = c1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        c1 c1Var = this.f131454d;
        nj4.n nVar = c1Var.f172146p;
        if (nVar != null) {
            String title = nVar.getTitle();
            if (x8.K0(title)) {
                return;
            }
            c1Var.I(title, 0);
        }
    }
}

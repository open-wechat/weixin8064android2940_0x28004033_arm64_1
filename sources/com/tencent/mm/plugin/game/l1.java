package com.tencent.mm.plugin.game;

import com.tencent.mm.plugin.finder.extension.reddot.j9;
import com.tencent.mm.plugin.finder.extension.reddot.k9;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.x7;
import pp2.w8;

/* loaded from: classes9.dex */
public class l1 implements Runnable {
    public l1(m1 m1Var) {
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.GameService", "gameFindPageEntranceObserveAndNotify!", null);
        w8 w8Var = (w8) bv4.n0.c(w8.class);
        k1 k1Var = new k1(this);
        ((x7) w8Var).getClass();
        androidx.lifecycle.j0 j0Var = k9.O0;
        j0Var.observeForever(k1Var);
        j9 j9Var = (j9) j0Var.getValue();
        if (j9Var != null) {
            k1Var.onChanged(j9Var);
        }
    }
}

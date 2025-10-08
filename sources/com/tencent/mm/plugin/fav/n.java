package com.tencent.mm.plugin.fav;

import com.tencent.mm.app.k2;
import com.tencent.mm.autogen.events.StartFavServiceEvent;
import rg0.j1;

/* loaded from: classes7.dex */
public class n extends k2 {
    public n(o oVar) {
    }

    @Override // com.tencent.mm.app.l2
    public void onAppBackground(String str) {
        if (j1.a() && j1.b().f345558p) {
            j1.b();
            rg0.m.s();
        }
    }

    @Override // com.tencent.mm.app.l2
    public void onAppForeground(String str) {
        if (j1.a() && j1.b().f345558p) {
            j1.b();
            if (rg0.m.s()) {
                return;
            }
            new StartFavServiceEvent().e();
        }
    }
}

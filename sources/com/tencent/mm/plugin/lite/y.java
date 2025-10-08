package com.tencent.mm.plugin.lite;

/* loaded from: classes12.dex */
public class y implements Runnable {
    public y(w wVar) {
    }

    @Override // java.lang.Runnable
    public void run() {
        sf5.b bVar = qf5.n.i().f336584e;
        if (bVar == null || !(bVar.getActivity() instanceof com.tencent.liteapp.ui.a)) {
            return;
        }
        ((com.tencent.liteapp.ui.a) bVar.getActivity()).hideKeyboard();
    }
}

package com.tencent.mm.plugin.backup.bakoldlogic.bakoldpcui;

/* loaded from: classes14.dex */
public class y implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BakToPcUI f87123d;

    public y(BakToPcUI bakToPcUI) {
        this.f87123d = bakToPcUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = BakToPcUI.f87078m;
        BakToPcUI bakToPcUI = this.f87123d;
        if (bakToPcUI.f87079f == 0) {
            bakToPcUI.f87080g.setEnabled(true);
            bakToPcUI.f87081h.setEnabled(true);
        } else {
            bakToPcUI.f87080g.setEnabled(false);
            bakToPcUI.f87081h.setEnabled(false);
        }
    }
}

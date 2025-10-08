package com.tencent.mm.plugin.finder.ui;

/* loaded from: classes13.dex */
public final class sd implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderSelectCoverUI f122070d;

    public sd(FinderSelectCoverUI finderSelectCoverUI) {
        this.f122070d = finderSelectCoverUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = FinderSelectCoverUI.H1;
        xm2.l9 l9VarY6 = this.f122070d.Y6();
        if (l9VarY6 != null) {
            l9VarY6.resume();
        }
    }
}

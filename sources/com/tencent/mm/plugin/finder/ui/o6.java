package com.tencent.mm.plugin.finder.ui;

/* loaded from: classes3.dex */
public final class o6 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderHomeAnimUI f121878d;

    public o6(FinderHomeAnimUI finderHomeAnimUI) {
        this.f121878d = finderHomeAnimUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb6 = new StringBuilder("finishFallbackTimerTask, isFinishing:");
        FinderHomeAnimUI finderHomeAnimUI = this.f121878d;
        sb6.append(finderHomeAnimUI.isFinishing());
        com.tencent.mm.sdk.platformtools.m2.j("FinderHomeAnimUI", sb6.toString(), null);
        if (finderHomeAnimUI.isFinishing()) {
            return;
        }
        finderHomeAnimUI.finish();
    }
}

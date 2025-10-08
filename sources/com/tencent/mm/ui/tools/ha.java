package com.tencent.mm.ui.tools;

/* loaded from: classes3.dex */
public class ha implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShowVideoUI f197153d;

    public ha(ShowVideoUI showVideoUI) {
        this.f197153d = showVideoUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        ShowVideoUI showVideoUI = this.f197153d;
        if (showVideoUI.isFinishing() || showVideoUI.isDestroyed()) {
            return;
        }
        int currentPosition = showVideoUI.A.getCurrentPosition() / 1000;
        if (showVideoUI.C.getmPosition() != currentPosition) {
            showVideoUI.C.a(currentPosition);
        }
        showVideoUI.F.postDelayed(showVideoUI.H, Math.min(1000 - (showVideoUI.A.getCurrentPosition() % 1000), 500L));
    }
}

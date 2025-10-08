package com.tencent.mm.ui.tools;

/* loaded from: classes3.dex */
public class da implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f197089d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ShowVideoUI f197090e;

    public da(ShowVideoUI showVideoUI, boolean z16) {
        this.f197090e = showVideoUI;
        this.f197089d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        ShowVideoUI showVideoUI = this.f197090e;
        if (showVideoUI.isFinishing() || showVideoUI.isDestroyed()) {
            return;
        }
        if (this.f197089d) {
            showVideoUI.A.h();
        } else {
            showVideoUI.A.i();
        }
        if (showVideoUI.A.e()) {
            showVideoUI.A.start();
            showVideoUI.O6();
        } else {
            showVideoUI.A.stop();
            showVideoUI.A.setVideoPath(showVideoUI.f196973g);
        }
    }
}

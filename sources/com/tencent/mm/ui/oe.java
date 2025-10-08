package com.tencent.mm.ui;

/* loaded from: classes9.dex */
public class oe implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yd f196283d;

    public oe(yd ydVar) {
        this.f196283d = ydVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        yd ydVar = this.f196283d;
        if (ydVar.f199282i) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.MainTabUnreadMgr", "remove setTagRunnable", null);
            com.tencent.mm.sdk.platformtools.x3.l(ydVar.f199283m);
        }
    }
}

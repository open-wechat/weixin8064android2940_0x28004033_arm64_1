package com.tencent.mm.ui;

/* loaded from: classes9.dex */
public class je implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yd f195838d;

    public je(yd ydVar) {
        this.f195838d = ydVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (!rg0.j1.b().m()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LauncherUI.MainTabUnreadMgr", "Account not Ready!!!", null);
            return;
        }
        if (this.f195838d.f199280g == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LauncherUI.MainTabUnreadMgr", "set tag job, but tab view is null", null);
            return;
        }
        ((e65.q) e65.u.d()).i(new ae(this)).s(new zd(this)).m(this.f195838d.f199277d);
        ((rd5.t0) rd5.t0.f344539d).h(new ce(this), "UpdateSettingsRedDot");
    }

    public String toString() {
        return super.toString() + "|setTagRunnable";
    }
}

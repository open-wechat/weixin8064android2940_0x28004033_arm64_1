package com.tencent.mm.plugin.ipcall.ui;

/* loaded from: classes10.dex */
public class b1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ IPCallContactUI f134283d;

    public b1(IPCallContactUI iPCallContactUI) {
        this.f134283d = iPCallContactUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (com.tencent.mm.plugin.ipcall.model.g.f133995d == null) {
            com.tencent.mm.plugin.ipcall.model.g.f133995d = new com.tencent.mm.plugin.ipcall.model.g();
        }
        com.tencent.mm.plugin.ipcall.model.g.f133995d.a(this.f134283d.f134091t, false);
    }
}

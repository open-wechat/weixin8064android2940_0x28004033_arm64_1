package com.tencent.mm.plugin.taskbar.ui;

/* loaded from: classes9.dex */
public class e0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f162697d;

    public e0(f0 f0Var) {
        this.f162697d = f0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarAnimController", "doOpenHeader", null);
        f0 f0Var = this.f162697d;
        f0Var.f162706f.f162856e.smoothScrollBy(f0Var.f162706f.f162857f.getTop(), f0Var.f162705e);
        f0Var.f162706f.m(4);
        f0Var.f162706f.i(true, false, 0, 0);
    }
}

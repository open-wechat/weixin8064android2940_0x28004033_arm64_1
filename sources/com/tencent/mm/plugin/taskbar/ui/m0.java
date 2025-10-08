package com.tencent.mm.plugin.taskbar.ui;

/* loaded from: classes9.dex */
public class m0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ z f162742d;

    public m0(z zVar) {
        this.f162742d = zVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarAnimController", "virbg: delayHideBackgroundView", null);
        this.f162742d.f();
    }
}

package com.tencent.mm.plugin.taskbar.ui;

/* loaded from: classes9.dex */
public class k0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ z f162729d;

    public k0(z zVar) {
        this.f162729d = zVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarAnimController", "setIgnoreInLayout false", null);
        this.f162729d.W = false;
    }
}

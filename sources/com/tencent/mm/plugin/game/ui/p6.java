package com.tencent.mm.plugin.game.ui;

/* loaded from: classes6.dex */
public class p6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiteAppGameTabUI f133268d;

    public p6(LiteAppGameTabUI liteAppGameTabUI) {
        this.f133268d = liteAppGameTabUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        LiteAppGameTabUI liteAppGameTabUI = this.f133268d;
        liteAppGameTabUI.O6(liteAppGameTabUI.getIntent());
    }
}

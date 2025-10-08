package com.tencent.mm.plugin.game.ui;

/* loaded from: classes6.dex */
public class y6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiteAppGameTabUI f133436d;

    public y6(LiteAppGameTabUI liteAppGameTabUI) {
        this.f133436d = liteAppGameTabUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        LiteAppGameTabUI liteAppGameTabUI = this.f133436d;
        liteAppGameTabUI.O6(liteAppGameTabUI.getIntent());
    }
}

package com.tencent.mm.plugin.game.ui;

/* loaded from: classes6.dex */
public class t6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiteAppGameTabUI f133313d;

    public t6(LiteAppGameTabUI liteAppGameTabUI) {
        this.f133313d = liteAppGameTabUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        LiteAppGameTabUI liteAppGameTabUI = this.f133313d;
        liteAppGameTabUI.O6(liteAppGameTabUI.getIntent());
    }
}

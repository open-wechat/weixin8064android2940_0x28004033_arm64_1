package com.tencent.mm.plugin.game.ui;

/* loaded from: classes6.dex */
public class w6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f133382d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LiteAppGameTabUI f133383e;

    public w6(LiteAppGameTabUI liteAppGameTabUI, String str) {
        this.f133383e = liteAppGameTabUI;
        this.f133382d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        LiteAppGameTabUI liteAppGameTabUI = this.f133383e;
        yv2.u uVar = liteAppGameTabUI.f132554e;
        if (uVar != null) {
            uVar.getGameTabWidget().e(liteAppGameTabUI.f132565s, this.f133382d);
        }
    }
}

package com.tencent.mm.plugin.game.luggage.page;

/* loaded from: classes6.dex */
public class w implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f131530d;

    public w(b0 b0Var) {
        this.f131530d = b0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        b0 b0Var = this.f131530d;
        b0Var.getSettings().q(true);
        b0Var.setWebViewClientProxy(new a0(b0Var));
        b0Var.setWebChromeClientProxy(new z(b0Var));
    }
}

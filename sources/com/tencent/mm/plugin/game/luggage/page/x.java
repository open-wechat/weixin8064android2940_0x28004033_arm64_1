package com.tencent.mm.plugin.game.luggage.page;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class x implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f131531d;

    public x(b0 b0Var) {
        this.f131531d = b0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        b0 b0Var = this.f131531d;
        m2.j("MicroMsg.GameWebCoreImpl", "reloadUrl, url:%s", b0Var.R);
        b0Var.loadUrl(b0Var.R, b0Var.S);
    }
}

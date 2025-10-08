package com.tencent.mm.plugin.game.ui;

/* loaded from: classes9.dex */
public class p4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q4 f133261d;

    public p4(q4 q4Var) {
        this.f133261d = q4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        q4 q4Var = this.f133261d;
        super/*com.tencent.mm.plugin.game.ui.d*/.a(q4Var.f133275d);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameListAdapter", "add size: %d", Integer.valueOf(q4Var.f133275d.size()));
    }
}

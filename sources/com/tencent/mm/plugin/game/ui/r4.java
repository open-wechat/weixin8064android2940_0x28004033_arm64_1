package com.tencent.mm.plugin.game.ui;

/* loaded from: classes9.dex */
public class r4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s4 f133284d;

    public r4(s4 s4Var) {
        this.f133284d = s4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        s4 s4Var = this.f133284d;
        super/*com.tencent.mm.plugin.game.ui.d*/.c(s4Var.f133302d);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameListAdapter", "set size: %d", Integer.valueOf(s4Var.f133302d.size()));
    }
}

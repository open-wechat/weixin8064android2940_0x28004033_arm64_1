package com.tencent.mm.plugin.game.ui;

/* loaded from: classes9.dex */
public class h4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.game.model.y1 f132971d;

    /* renamed from: e */
    public final /* synthetic */ i4 f132972e;

    public h4(i4 i4Var, com.tencent.mm.plugin.game.model.y1 y1Var) {
        this.f132972e = i4Var;
        this.f132971d = y1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        GameLibraryUI.K6(this.f132972e.f132982e, this.f132971d, false);
    }
}

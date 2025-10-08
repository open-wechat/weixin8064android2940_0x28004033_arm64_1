package com.tencent.mm.plugin.game.ui;

/* loaded from: classes9.dex */
public class o4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.protobuf.f f133240d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ GameLibraryUI f133241e;

    public o4(GameLibraryUI gameLibraryUI, com.tencent.mm.protobuf.f fVar) {
        this.f133241e = gameLibraryUI;
        this.f133240d = fVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        GameLibraryUI gameLibraryUI = this.f133241e;
        int i16 = gameLibraryUI.f132481t;
        com.tencent.mm.plugin.game.model.y1 y1Var = new com.tencent.mm.plugin.game.model.y1(this.f133240d, i16 == 0 && !gameLibraryUI.f132479r, true, i16);
        gameLibraryUI.f132479r = true;
        com.tencent.mm.sdk.platformtools.x3.h(new n4(this, y1Var));
    }
}

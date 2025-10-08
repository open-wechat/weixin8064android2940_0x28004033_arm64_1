package com.tencent.mm.plugin.game.ui;

/* loaded from: classes9.dex */
public class i4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ byte[] f132981d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ GameLibraryUI f132982e;

    public i4(GameLibraryUI gameLibraryUI, byte[] bArr) {
        this.f132982e = gameLibraryUI;
        this.f132981d = bArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.x3.h(new h4(this, new com.tencent.mm.plugin.game.model.y1(this.f132981d)));
    }
}

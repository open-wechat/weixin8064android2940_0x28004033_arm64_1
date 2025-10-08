package com.tencent.mm.plugin.game.ui;

/* loaded from: classes9.dex */
public class d3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ GameDownloadView f132924d;

    public d3(GameDownloadView gameDownloadView) {
        this.f132924d = gameDownloadView;
    }

    @Override // java.lang.Runnable
    public void run() {
        GameDownloadView gameDownloadView = this.f132924d;
        gameDownloadView.f132335g.a(com.tencent.mm.sdk.platformtools.a3.f181960a);
        gameDownloadView.f132335g.b();
        com.tencent.mm.sdk.platformtools.x3.h(new e3(gameDownloadView));
    }
}

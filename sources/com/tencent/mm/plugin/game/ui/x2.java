package com.tencent.mm.plugin.game.ui;

/* loaded from: classes9.dex */
public class x2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameDownloadGuidanceUI f133392d;

    public x2(GameDownloadGuidanceUI gameDownloadGuidanceUI) {
        this.f133392d = gameDownloadGuidanceUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        byte[] bArrO0 = ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).sa().O0("pb_download_guidance");
        if (bArrO0 == null) {
            com.tencent.mm.sdk.platformtools.x3.h(new v2(this));
        } else {
            com.tencent.mm.sdk.platformtools.x3.h(new w2(this, new com.tencent.mm.plugin.game.model.v1(bArrO0)));
        }
        String strD = com.tencent.mm.sdk.platformtools.k2.d();
        GameDownloadGuidanceUI gameDownloadGuidanceUI = this.f133392d;
        rg0.j1.d().g(new com.tencent.mm.plugin.game.model.e3(strD, com.tencent.mm.plugin.game.model.f.e(gameDownloadGuidanceUI), gameDownloadGuidanceUI.f132272n, gameDownloadGuidanceUI.f132273o, gameDownloadGuidanceUI.f132274p, gameDownloadGuidanceUI.f132270i));
        com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("game_center_pref", 0).edit().putString("game_center_pref_lang", com.tencent.mm.sdk.platformtools.k2.d()).commit();
        aw2.b.f10079a.b();
    }
}

package com.tencent.mm.plugin.game.ui;

/* loaded from: classes9.dex */
public class g0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.protobuf.f f132950d;

    /* renamed from: e */
    public final /* synthetic */ GameCategoryUI f132951e;

    public g0(GameCategoryUI gameCategoryUI, com.tencent.mm.protobuf.f fVar) {
        this.f132951e = gameCategoryUI;
        this.f132950d = fVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        GameCategoryUI gameCategoryUI = this.f132951e;
        com.tencent.mm.sdk.platformtools.x3.h(new f0(this, new com.tencent.mm.plugin.game.model.u1(this.f132950d, gameCategoryUI.f132263o, gameCategoryUI.f132261m)));
    }
}

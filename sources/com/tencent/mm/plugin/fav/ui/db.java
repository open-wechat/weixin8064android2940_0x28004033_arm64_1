package com.tencent.mm.plugin.fav.ui;

/* loaded from: classes13.dex */
public class db implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FavoriteIndexUI f95015d;

    public db(FavoriteIndexUI favoriteIndexUI) {
        this.f95015d = favoriteIndexUI;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavoriteIndexUI", "onUsedCapacityChanged", null);
        this.f95015d.f94739s.post(new cb(this));
    }
}

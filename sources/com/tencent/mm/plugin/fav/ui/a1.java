package com.tencent.mm.plugin.fav.ui;

/* loaded from: classes13.dex */
public class a1 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FavCleanUI f94892d;

    public a1(FavCleanUI favCleanUI) {
        this.f94892d = favCleanUI;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavCleanUI", "on getfavinfo scene end", null);
        a12.d dVar = this.f94892d.f94775p;
        if (dVar != null) {
            dVar.f442e = vz1.o1.H();
        }
    }
}

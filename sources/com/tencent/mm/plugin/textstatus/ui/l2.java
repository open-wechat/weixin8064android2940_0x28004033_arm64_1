package com.tencent.mm.plugin.textstatus.ui;

/* loaded from: classes10.dex */
public final class l2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StatusAlbumUI f164130d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(StatusAlbumUI statusAlbumUI) {
        super(0);
        this.f164130d = statusAlbumUI;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.StatusAlbumUI", "onLoadMoreBegin", null);
        p64.d dVar = this.f164130d.f163528g;
        if (dVar == null) {
            kotlin.jvm.internal.o.o("dataLoader");
            throw null;
        }
        rg0.j1.d().g(new t54.f(dVar.f325317f, null, null, null, null, 30, null));
        return oh5.f0.f319900a;
    }
}

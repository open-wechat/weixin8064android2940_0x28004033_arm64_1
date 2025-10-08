package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes2.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderAlbumTimelineUI f104610d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(FinderAlbumTimelineUI finderAlbumTimelineUI) {
        super(0);
        this.f104610d = finderAlbumTimelineUI;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f104610d.getIntent().getIntExtra("FROM_SHARE_SCENE", 0));
    }
}

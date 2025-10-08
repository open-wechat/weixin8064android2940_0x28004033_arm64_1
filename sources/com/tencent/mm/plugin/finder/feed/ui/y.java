package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes2.dex */
public final class y extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderAlbumTimelineUI f104905d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(FinderAlbumTimelineUI finderAlbumTimelineUI) {
        super(0);
        this.f104905d = finderAlbumTimelineUI;
    }

    @Override // di5.a
    public Object invoke() {
        return this.f104905d.getIntent().getStringExtra("SHARED_USERNAME");
    }
}

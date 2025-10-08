package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes2.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderAlbumTimelineUI f104642d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(FinderAlbumTimelineUI finderAlbumTimelineUI) {
        super(0);
        this.f104642d = finderAlbumTimelineUI;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f104642d.getIntent().getIntExtra("GET_REL_SCENE", 0));
    }
}

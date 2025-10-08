package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes2.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderAlbumTimelineUI f104420d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(FinderAlbumTimelineUI finderAlbumTimelineUI) {
        super(0);
        this.f104420d = finderAlbumTimelineUI;
    }

    @Override // di5.a
    public Object invoke() {
        return Long.valueOf(this.f104420d.getIntent().getLongExtra("CARD_ID", 0L));
    }
}

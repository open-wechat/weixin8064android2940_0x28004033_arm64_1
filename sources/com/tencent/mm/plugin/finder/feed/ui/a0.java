package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes2.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderAlbumTimelineUI f103915d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(FinderAlbumTimelineUI finderAlbumTimelineUI) {
        super(0);
        this.f103915d = finderAlbumTimelineUI;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f103915d.getIntent().getIntExtra("STREAM_TXT_CARD_INDEX", 0));
    }
}

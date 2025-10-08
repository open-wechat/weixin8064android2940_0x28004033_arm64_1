package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes2.dex */
public final class z2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderFeedRelatedTimelineUI f104949d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z2(FinderFeedRelatedTimelineUI finderFeedRelatedTimelineUI) {
        super(0);
        this.f104949d = finderFeedRelatedTimelineUI;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f104949d.getIntent().getIntExtra("GET_REL_SCENE", 5));
    }
}

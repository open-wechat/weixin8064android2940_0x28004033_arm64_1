package com.tencent.mm.plugin.finder.ui;

/* loaded from: classes2.dex */
public final class mh extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderShareFeedRelUI f121832d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mh(FinderShareFeedRelUI finderShareFeedRelUI) {
        super(0);
        this.f121832d = finderShareFeedRelUI;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f121832d.getIntent().getIntExtra("key_detail_comment_scene", 0));
    }
}

package com.tencent.mm.plugin.finder.ui;

/* loaded from: classes2.dex */
public final class lh extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderShareFeedRelUI f121790d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lh(FinderShareFeedRelUI finderShareFeedRelUI) {
        super(0);
        this.f121790d = finderShareFeedRelUI;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f121790d.getIntent().getIntExtra("key_comment_scene", 25));
    }
}

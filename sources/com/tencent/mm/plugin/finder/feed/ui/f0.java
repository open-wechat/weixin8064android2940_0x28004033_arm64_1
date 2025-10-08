package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes2.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderAllPostFeedTimeLineUI f104245d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(FinderAllPostFeedTimeLineUI finderAllPostFeedTimeLineUI) {
        super(0);
        this.f104245d = finderAllPostFeedTimeLineUI;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f104245d.getIntent().getIntExtra("KEY_POST_TIPS_SCENE", 0));
    }
}

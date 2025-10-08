package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes2.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderAllPostFeedUI f104346d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(FinderAllPostFeedUI finderAllPostFeedUI) {
        super(0);
        this.f104346d = finderAllPostFeedUI;
    }

    @Override // di5.a
    public Object invoke() {
        String stringExtra = this.f104346d.getIntent().getStringExtra("KEY_UI_TITLE");
        return stringExtra == null ? "" : stringExtra;
    }
}

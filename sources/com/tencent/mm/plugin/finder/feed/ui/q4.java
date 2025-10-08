package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes.dex */
public final class q4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderGalleryUI f104647d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q4(FinderGalleryUI finderGalleryUI) {
        super(0);
        this.f104647d = finderGalleryUI;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(this.f104647d.getIntent().getBooleanExtra("IS_SHOW_MENU_SEARCH", false));
    }
}

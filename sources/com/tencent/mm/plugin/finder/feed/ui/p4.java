package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes.dex */
public final class p4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderGalleryUI f104616d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p4(FinderGalleryUI finderGalleryUI) {
        super(0);
        this.f104616d = finderGalleryUI;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(this.f104616d.getIntent().getBooleanExtra("IS_SHOW_MENU_POST", false));
    }
}

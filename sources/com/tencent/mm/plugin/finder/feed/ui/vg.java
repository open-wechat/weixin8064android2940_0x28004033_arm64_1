package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes2.dex */
public final class vg extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderPostPreviewUI f104823d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vg(FinderPostPreviewUI finderPostPreviewUI) {
        super(0);
        this.f104823d = finderPostPreviewUI;
    }

    @Override // di5.a
    public Object invoke() {
        FinderPostPreviewUI finderPostPreviewUI = this.f104823d;
        String stringExtra = finderPostPreviewUI.getIntent().getStringExtra("KEY_USERNAME");
        return stringExtra == null ? np2.c.e(finderPostPreviewUI) : stringExtra;
    }
}

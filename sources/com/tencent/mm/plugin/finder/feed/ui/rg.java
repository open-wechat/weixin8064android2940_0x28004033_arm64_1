package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes2.dex */
public final class rg extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderPostPreviewUI f104695d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rg(FinderPostPreviewUI finderPostPreviewUI) {
        super(0);
        this.f104695d = finderPostPreviewUI;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(this.f104695d.getIntent().getBooleanExtra("KEY_FINDER_SELF_FLAG", false));
    }
}

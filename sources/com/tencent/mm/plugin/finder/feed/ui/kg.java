package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes2.dex */
public final class kg extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderPostPreviewUI f104483d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kg(FinderPostPreviewUI finderPostPreviewUI) {
        super(0);
        this.f104483d = finderPostPreviewUI;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f104483d.getIntent().getIntExtra("KEY_FROM_SCENE", 0));
    }
}

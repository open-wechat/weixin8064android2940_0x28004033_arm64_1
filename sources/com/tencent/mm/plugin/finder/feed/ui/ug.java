package com.tencent.mm.plugin.finder.feed.ui;

import com.eclipsesource.mmv8.Platform;

/* loaded from: classes2.dex */
public final class ug extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderPostPreviewUI f104792d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ug(FinderPostPreviewUI finderPostPreviewUI) {
        super(0);
        this.f104792d = finderPostPreviewUI;
    }

    @Override // di5.a
    public Object invoke() {
        FinderPostPreviewUI finderPostPreviewUI = this.f104792d;
        int identifier = finderPostPreviewUI.getResources().getIdentifier("status_bar_height", "dimen", Platform.ANDROID);
        return Integer.valueOf(identifier > 0 ? finderPostPreviewUI.getResources().getDimensionPixelSize(identifier) : com.tencent.mm.ui.nk.h(finderPostPreviewUI.getContext()));
    }
}

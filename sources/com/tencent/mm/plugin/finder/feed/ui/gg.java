package com.tencent.mm.plugin.finder.feed.ui;

import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes2.dex */
public final class gg extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderPostPreviewUI f104334d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gg(FinderPostPreviewUI finderPostPreviewUI) {
        super(0);
        this.f104334d = finderPostPreviewUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (WeImageView) this.f104334d.findViewById(R.id.close_icon);
    }
}

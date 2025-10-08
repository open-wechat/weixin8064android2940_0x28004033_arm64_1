package com.tencent.mm.plugin.finder.view;

import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes2.dex */
public final class re extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderPopupBubbleView f124916d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public re(FinderPopupBubbleView finderPopupBubbleView) {
        super(0);
        this.f124916d = finderPopupBubbleView;
    }

    @Override // di5.a
    public Object invoke() {
        return (WeImageView) this.f124916d.findViewById(R.id.h5n);
    }
}

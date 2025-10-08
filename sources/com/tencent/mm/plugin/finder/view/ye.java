package com.tencent.mm.plugin.finder.view;

import android.view.ViewGroup;

/* loaded from: classes2.dex */
public final class ye extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderPopupBubbleView f125369d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ye(FinderPopupBubbleView finderPopupBubbleView) {
        super(0);
        this.f125369d = finderPopupBubbleView;
    }

    @Override // di5.a
    public Object invoke() {
        ViewGroup.LayoutParams layoutParams = this.f125369d.getSubTitle().getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        return Integer.valueOf(((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
    }
}

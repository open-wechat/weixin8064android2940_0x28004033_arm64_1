package com.tencent.mm.plugin.finder.view;

/* loaded from: classes2.dex */
public final class ke extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderPopupBubbleView f124495d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ke(FinderPopupBubbleView finderPopupBubbleView) {
        super(0);
        this.f124495d = finderPopupBubbleView;
    }

    @Override // di5.a
    public Object invoke() {
        FinderPopupBubbleView finderPopupBubbleView = this.f124495d;
        finderPopupBubbleView.f123534q = finderPopupBubbleView.getSubTitle().getMeasuredWidth();
        finderPopupBubbleView.f123535r = finderPopupBubbleView.getSubTitle().getMeasuredHeight();
        return oh5.f0.f319900a;
    }
}

package com.tencent.mm.plugin.finder.view;

/* loaded from: classes2.dex */
public final class af extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderPopupBubbleView f123804d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public af(FinderPopupBubbleView finderPopupBubbleView) {
        super(0);
        this.f123804d = finderPopupBubbleView;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f123804d.getSubTitle().getLayoutParams().width);
    }
}

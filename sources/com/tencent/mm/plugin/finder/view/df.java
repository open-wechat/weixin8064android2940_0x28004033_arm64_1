package com.tencent.mm.plugin.finder.view;

/* loaded from: classes2.dex */
public final class df extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderPopupBubbleView f124050d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public df(FinderPopupBubbleView finderPopupBubbleView) {
        super(0);
        this.f124050d = finderPopupBubbleView;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f124050d.getTopPlaceHolder().getLayoutParams().height);
    }
}

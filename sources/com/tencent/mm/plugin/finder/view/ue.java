package com.tencent.mm.plugin.finder.view;

/* loaded from: classes2.dex */
public final class ue extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderPopupBubbleView f125131d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ue(FinderPopupBubbleView finderPopupBubbleView) {
        super(0);
        this.f125131d = finderPopupBubbleView;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f125131d.getRightPlaceHolder().getLayoutParams().width);
    }
}

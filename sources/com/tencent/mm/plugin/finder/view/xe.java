package com.tencent.mm.plugin.finder.view;

/* loaded from: classes2.dex */
public final class xe extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderPopupBubbleView f125312d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xe(FinderPopupBubbleView finderPopupBubbleView) {
        super(0);
        this.f125312d = finderPopupBubbleView;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f125312d.getSubTitle().getLayoutParams().height);
    }
}

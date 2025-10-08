package com.tencent.mm.plugin.finder.live.view;

/* loaded from: classes3.dex */
public final class fa extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveProductSizeAssistPanelView f109945d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f109946e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f109947f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fa(FinderLiveProductSizeAssistPanelView finderLiveProductSizeAssistPanelView, int i16, int i17) {
        super(0);
        this.f109945d = finderLiveProductSizeAssistPanelView;
        this.f109946e = i16;
        this.f109947f = i17;
    }

    @Override // di5.a
    public Object invoke() {
        FinderLiveProductSizeAssistPanelView finderLiveProductSizeAssistPanelView = this.f109945d;
        finderLiveProductSizeAssistPanelView.getLayoutParams().height = this.f109946e + finderLiveProductSizeAssistPanelView.getPaddingTop();
        finderLiveProductSizeAssistPanelView.getLayoutParams().width = this.f109947f;
        finderLiveProductSizeAssistPanelView.requestLayout();
        return oh5.f0.f319900a;
    }
}

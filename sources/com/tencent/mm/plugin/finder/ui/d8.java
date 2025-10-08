package com.tencent.mm.plugin.finder.ui;

/* loaded from: classes.dex */
public final class d8 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ FinderLivePostHelperUI f121381d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d8(FinderLivePostHelperUI finderLivePostHelperUI) {
        super(1);
        this.f121381d = finderLivePostHelperUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ((Boolean) obj).booleanValue();
        FinderLivePostHelperUI finderLivePostHelperUI = this.f121381d;
        finderLivePostHelperUI.setResult(-1);
        finderLivePostHelperUI.finish();
        finderLivePostHelperUI.overridePendingTransition(0, 0);
        return oh5.f0.f319900a;
    }
}

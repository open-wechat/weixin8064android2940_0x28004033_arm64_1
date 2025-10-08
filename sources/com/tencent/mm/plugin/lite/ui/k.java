package com.tencent.mm.plugin.lite.ui;

/* loaded from: classes10.dex */
public final class k extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d */
    public final /* synthetic */ ScrollableFrameLayout f135771d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(ScrollableFrameLayout scrollableFrameLayout) {
        super(3);
        this.f135771d = scrollableFrameLayout;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj2).intValue();
        ((Number) obj3).floatValue();
        kotlin.jvm.internal.o.g((a) obj, "<anonymous parameter 0>");
        ScrollableFrameLayout scrollableFrameLayout = this.f135771d;
        scrollableFrameLayout.setHasArrivedTop(false);
        ScrollableFrameLayout.c(scrollableFrameLayout, a.f135726d, iIntValue);
        return oh5.f0.f319900a;
    }
}

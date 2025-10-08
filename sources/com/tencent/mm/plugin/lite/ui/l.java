package com.tencent.mm.plugin.lite.ui;

/* loaded from: classes10.dex */
public final class l extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d */
    public final /* synthetic */ ScrollableFrameLayout f135775d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(ScrollableFrameLayout scrollableFrameLayout) {
        super(3);
        this.f135775d = scrollableFrameLayout;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj2).intValue();
        ((Number) obj3).floatValue();
        kotlin.jvm.internal.o.g((a) obj, "<anonymous parameter 0>");
        a aVar = a.f135727e;
        ScrollableFrameLayout scrollableFrameLayout = this.f135775d;
        ScrollableFrameLayout.c(scrollableFrameLayout, aVar, iIntValue);
        c uiEventListener = scrollableFrameLayout.getUiEventListener();
        if (!scrollableFrameLayout.getHasArrivedTop() && uiEventListener != null) {
            uiEventListener.a();
        }
        scrollableFrameLayout.setHasArrivedTop(true);
        return oh5.f0.f319900a;
    }
}

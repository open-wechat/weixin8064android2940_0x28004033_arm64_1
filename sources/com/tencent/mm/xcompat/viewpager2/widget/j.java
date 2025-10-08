package com.tencent.mm.xcompat.viewpager2.widget;

/* loaded from: classes14.dex */
public class j extends o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewPager2 f201398a;

    public j(ViewPager2 viewPager2) {
        this.f201398a = viewPager2;
    }

    @Override // com.tencent.mm.xcompat.viewpager2.widget.o
    public void c(int i16) {
        ViewPager2 viewPager2 = this.f201398a;
        viewPager2.clearFocus();
        if (viewPager2.hasFocus()) {
            viewPager2.f201363p.requestFocus(2);
        }
    }
}

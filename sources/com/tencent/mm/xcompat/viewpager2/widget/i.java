package com.tencent.mm.xcompat.viewpager2.widget;

/* loaded from: classes14.dex */
public class i extends o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewPager2 f201397a;

    public i(ViewPager2 viewPager2) {
        this.f201397a = viewPager2;
    }

    @Override // com.tencent.mm.xcompat.viewpager2.widget.o
    public void a(int i16) {
        if (i16 == 0) {
            this.f201397a.d();
        }
    }

    @Override // com.tencent.mm.xcompat.viewpager2.widget.o
    public void c(int i16) {
        ViewPager2 viewPager2 = this.f201397a;
        if (viewPager2.f201357g != i16) {
            viewPager2.f201357g = i16;
            viewPager2.f201373z.b();
        }
    }
}

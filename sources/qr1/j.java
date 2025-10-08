package qr1;

import androidx.viewpager.widget.ViewPager;

/* loaded from: classes14.dex */
public class j implements ViewPager.OnPageChangeListener {

    /* renamed from: d */
    public long f339307d;

    /* renamed from: e */
    public final /* synthetic */ e f339308e;

    public j(e eVar) {
        this.f339308e = eVar;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i16) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f339308e.ya(1, 251L);
        if (jCurrentTimeMillis - this.f339307d >= 251) {
            this.f339307d = jCurrentTimeMillis;
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i16, float f16, int i17) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i16) {
    }
}

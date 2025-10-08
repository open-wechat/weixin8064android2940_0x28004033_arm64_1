package ke2;

import androidx.viewpager.widget.ViewPager;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public final class i implements ViewPager.OnPageChangeListener {

    /* renamed from: d */
    public final /* synthetic */ j f288871d;

    /* renamed from: e */
    public final /* synthetic */ LinkedList f288872e;

    public i(j jVar, LinkedList linkedList) {
        this.f288871d = jVar;
        this.f288872e = linkedList;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i16) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i16, float f16, int i17) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i16) {
        this.f288871d.U(i16, this.f288872e, 0, null);
    }
}

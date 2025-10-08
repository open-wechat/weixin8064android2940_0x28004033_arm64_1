package y62;

import androidx.viewpager.widget.ViewPager;
import com.tencent.mm.plugin.finder.live.plugin.view.gift.FinderLiveCustomGiftTagView;

/* loaded from: classes3.dex */
public final class eh implements ViewPager.OnPageChangeListener {

    /* renamed from: d */
    public final /* synthetic */ th f430537d;

    public eh(th thVar) {
        this.f430537d = thVar;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i16) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i16, float f16, int i17) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i16) {
        th thVar = this.f430537d;
        com.tencent.mm.sdk.platformtools.m2.j(thVar.f431791m, "onPageSelected position:" + i16, null);
        FinderLiveCustomGiftTagView finderLiveCustomGiftTagView = thVar.f431802x;
        if (finderLiveCustomGiftTagView != null) {
            finderLiveCustomGiftTagView.post(new dh(thVar, i16));
        }
    }
}

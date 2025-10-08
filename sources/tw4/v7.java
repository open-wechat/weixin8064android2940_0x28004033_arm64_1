package tw4;

import androidx.viewpager.widget.ViewPager;
import com.tencent.mm.ui.base.MMViewPager;
import com.tencent.mm.ui.base.WxImageView;

/* loaded from: classes14.dex */
public class v7 implements ViewPager.OnPageChangeListener {

    /* renamed from: d */
    public final /* synthetic */ MMViewPager f367837d;

    public v7(MMViewPager mMViewPager) {
        this.f367837d = mMViewPager;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i16) {
        MMViewPager mMViewPager = this.f367837d;
        ViewPager.OnPageChangeListener onPageChangeListener = mMViewPager.M;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrollStateChanged(i16);
        }
        if (i16 == 0) {
            mMViewPager.P = 0.0f;
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i16, float f16, int i17) {
        int i18;
        f0 f0VarC;
        MMViewPager mMViewPager = this.f367837d;
        ViewPager.OnPageChangeListener onPageChangeListener = mMViewPager.M;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrolled(i16, f16, i17);
        }
        mMViewPager.P = f16;
        if (i17 != 0 || (i18 = mMViewPager.f186014g) == -1) {
            return;
        }
        q8 q8Var = (q8) mMViewPager.getAdapter();
        if (q8Var == null || ((f0VarC = q8Var.c(i18, true)) == null && (f0VarC = q8Var.f(i18, true)) == null)) {
            f0VarC = null;
        }
        if (f0VarC != null) {
            f0VarC.i();
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i16) {
        MMViewPager mMViewPager = this.f367837d;
        mMViewPager.f186014g = mMViewPager.f186013f;
        mMViewPager.f186013f = i16;
        ViewPager.OnPageChangeListener onPageChangeListener = mMViewPager.M;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageSelected(i16);
        }
        f0 selectedImageView = mMViewPager.getSelectedImageView();
        if (selectedImageView != null && (selectedImageView instanceof WxImageView)) {
            mMViewPager.p();
        } else {
            mMViewPager.f186012e = null;
        }
    }
}

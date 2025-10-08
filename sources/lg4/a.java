package lg4;

import androidx.viewpager.widget.ViewPager;
import com.tencent.mm.plugin.wallet_payu.create.ui.WalletPayUOpenIntroView;

/* loaded from: classes10.dex */
public class a implements ViewPager.OnPageChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletPayUOpenIntroView f298080d;

    public a(WalletPayUOpenIntroView walletPayUOpenIntroView) {
        this.f298080d = walletPayUOpenIntroView;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i16) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i16, float f16, int i17) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i16) {
        WalletPayUOpenIntroView walletPayUOpenIntroView = this.f298080d;
        if (walletPayUOpenIntroView.f171211d.getParent() != null) {
            walletPayUOpenIntroView.f171211d.getParent().requestDisallowInterceptTouchEvent(true);
        }
        walletPayUOpenIntroView.f171212e.setPage(i16);
    }
}

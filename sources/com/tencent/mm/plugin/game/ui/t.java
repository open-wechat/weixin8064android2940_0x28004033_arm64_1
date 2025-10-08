package com.tencent.mm.plugin.game.ui;

import android.content.res.Resources;
import androidx.viewpager.widget.ViewPager;

/* loaded from: classes3.dex */
public class t implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d */
    public final /* synthetic */ GameBannerView f133305d;

    public t(GameBannerView gameBannerView) {
        this.f133305d = gameBannerView;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() throws Resources.NotFoundException {
        GameBannerView gameBannerView = this.f133305d;
        if (gameBannerView.f132227e == null || gameBannerView.f132231i.size() <= 1) {
            gameBannerView.f132232m.d();
            return false;
        }
        ViewPager viewPager = gameBannerView.f132227e;
        viewPager.setCurrentItem(viewPager.getCurrentItem() + 1, true);
        return true;
    }
}

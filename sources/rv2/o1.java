package rv2;

import android.content.res.Resources;
import androidx.viewpager.widget.ViewPager;
import com.tencent.mm.plugin.game.media.GamePublishGalleryUI;

/* loaded from: classes6.dex */
public class o1 implements ViewPager.OnPageChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GamePublishGalleryUI f349918d;

    public o1(GamePublishGalleryUI gamePublishGalleryUI) {
        this.f349918d = gamePublishGalleryUI;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i16) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i16, float f16, int i17) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i16) throws Resources.NotFoundException {
        int i17 = i16 % 2;
        GamePublishGalleryUI gamePublishGalleryUI = this.f349918d;
        if (i17 == 0) {
            gamePublishGalleryUI.f131626e.setSelected(true);
            gamePublishGalleryUI.f131627f.setSelected(false);
            gamePublishGalleryUI.f131629h.a();
        } else {
            gamePublishGalleryUI.f131627f.setSelected(true);
            gamePublishGalleryUI.f131626e.setSelected(false);
        }
        gamePublishGalleryUI.L6(i16, true);
    }
}

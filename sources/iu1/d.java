package iu1;

import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.plugin.emoji.ui.picker.EmojiMediaPickerUI;
import com.tencent.mm.plugin.emoji.ui.picker.GalleryTabTittleView;

/* loaded from: classes10.dex */
public final class d implements ViewPager.OnPageChangeListener {

    /* renamed from: d */
    public final /* synthetic */ TabLayout f272465d;

    /* renamed from: e */
    public final /* synthetic */ EmojiMediaPickerUI f272466e;

    public d(TabLayout tabLayout, EmojiMediaPickerUI emojiMediaPickerUI) {
        this.f272465d = tabLayout;
        this.f272466e = emojiMediaPickerUI;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i16) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i16, float f16, int i17) {
        this.f272465d.s(i16, f16, false, true);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i16) {
        ea.i iVarK = this.f272465d.k(i16);
        if (iVarK != null) {
            iVarK.b();
        }
        EmojiMediaPickerUI emojiMediaPickerUI = this.f272466e;
        if (i16 != 0) {
            GalleryTabTittleView galleryTabTittleView = emojiMediaPickerUI.f92674e;
            if (galleryTabTittleView != null) {
                galleryTabTittleView.setArrowVisibility(4);
                return;
            } else {
                kotlin.jvm.internal.o.o("galleryTitleView");
                throw null;
            }
        }
        GalleryTabTittleView galleryTabTittleView2 = emojiMediaPickerUI.f92674e;
        if (galleryTabTittleView2 == null) {
            kotlin.jvm.internal.o.o("galleryTitleView");
            throw null;
        }
        galleryTabTittleView2.setArrowVisibility(0);
        GalleryTabTittleView galleryTabTittleView3 = emojiMediaPickerUI.f92674e;
        if (galleryTabTittleView3 != null) {
            galleryTabTittleView3.a();
        } else {
            kotlin.jvm.internal.o.o("galleryTitleView");
            throw null;
        }
    }
}

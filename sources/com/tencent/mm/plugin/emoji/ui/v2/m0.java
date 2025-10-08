package com.tencent.mm.plugin.emoji.ui.v2;

import android.content.res.Resources;
import android.graphics.Matrix;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.e2;
import androidx.viewpager.widget.ViewPager;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.MMTabView;
import com.tencent.mm.ui.mogic.WxViewPager;
import rg0.j1;

/* loaded from: classes9.dex */
public class m0 extends e2 implements ViewPager.OnPageChangeListener, h0 {

    /* renamed from: d, reason: collision with root package name */
    public final WxViewPager f92861d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f92862e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ EmojiStoreV2UI f92863f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(EmojiStoreV2UI emojiStoreV2UI, FragmentActivity fragmentActivity, WxViewPager wxViewPager, boolean z16) throws Resources.NotFoundException {
        super(fragmentActivity.getSupportFragmentManager(), 0);
        this.f92863f = emojiStoreV2UI;
        this.f92862e = false;
        this.f92862e = z16;
        this.f92861d = wxViewPager;
        wxViewPager.setAdapter(this);
        wxViewPager.setOnPageChangeListener(this);
        wxViewPager.setCurrentItem(emojiStoreV2UI.f92823i);
        EmojiStoreV2TabView emojiStoreV2TabView = emojiStoreV2UI.f92820f;
        if (emojiStoreV2TabView != null) {
            emojiStoreV2TabView.setOnTabClickListener(this);
        }
    }

    @Override // androidx.viewpager.widget.a
    public int getCount() {
        return this.f92862e ? 2 : 1;
    }

    @Override // androidx.fragment.app.e2
    public Fragment getItem(int i16) {
        return this.f92863f.K6(i16);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i16) {
        if (i16 == 0) {
            EmojiStoreV2UI emojiStoreV2UI = this.f92863f;
            if (emojiStoreV2UI.K6(emojiStoreV2UI.f92823i) != null) {
                EmojiStoreV2BaseFragment emojiStoreV2BaseFragmentK6 = emojiStoreV2UI.K6(emojiStoreV2UI.f92823i);
                if (emojiStoreV2BaseFragmentK6.f92731q == null || emojiStoreV2BaseFragmentK6.f92735u == null || !emojiStoreV2BaseFragmentK6.V()) {
                    return;
                }
                emojiStoreV2BaseFragmentK6.f92735u.m();
            }
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i16, float f16, int i17) {
        EmojiStoreV2TabView emojiStoreV2TabView = this.f92863f.f92820f;
        if (emojiStoreV2TabView != null) {
            float f17 = emojiStoreV2TabView.f92806d * (i16 + f16);
            Matrix matrix = emojiStoreV2TabView.f92811i;
            matrix.setTranslate(f17, 0.0f);
            emojiStoreV2TabView.f92810h.setImageMatrix(matrix);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i16) {
        MMTabView mMTabView;
        EmojiStoreV2UI emojiStoreV2UI = this.f92863f;
        emojiStoreV2UI.f92823i = i16;
        EmojiStoreV2TabView emojiStoreV2TabView = emojiStoreV2UI.f92820f;
        if (emojiStoreV2TabView != null) {
            emojiStoreV2TabView.setTo(i16);
        }
        if (emojiStoreV2UI.f92823i != 1 || emojiStoreV2UI.f92825n) {
            return;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12090, new Object[0]);
        j1.u().d().x(y2.USERINFO_EMOJI_STORE_NEW_ORIGINAL_BOOLEAN, Boolean.FALSE);
        EmojiStoreV2TabView emojiStoreV2TabView2 = emojiStoreV2UI.f92820f;
        if (emojiStoreV2TabView2 != null && (mMTabView = emojiStoreV2TabView2.f92813n) != null) {
            mMTabView.f185341e.setVisibility(4);
        }
        emojiStoreV2UI.f92825n = true;
    }
}

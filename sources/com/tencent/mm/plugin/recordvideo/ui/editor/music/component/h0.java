package com.tencent.mm.plugin.recordvideo.ui.editor.music.component;

import androidx.viewpager.widget.ViewPager;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerSearchFragment;

/* loaded from: classes12.dex */
public final class h0 implements ViewPager.OnPageChangeListener {

    /* renamed from: d */
    public final /* synthetic */ i0 f146955d;

    public h0(i0 i0Var) {
        this.f146955d = i0Var;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i16) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i16, float f16, int i17) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i16) {
        i0 i0Var = this.f146955d;
        Object obj = i0Var.R.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        MusicPickerSearchFragment musicPickerSearchFragment = (MusicPickerSearchFragment) obj;
        String str = i0Var.P;
        if (kotlin.jvm.internal.o.b(i0Var.T, musicPickerSearchFragment)) {
            return;
        }
        MusicPickerSearchFragment musicPickerSearchFragment2 = i0Var.T;
        musicPickerSearchFragment.o0();
        i0Var.T = musicPickerSearchFragment;
    }
}

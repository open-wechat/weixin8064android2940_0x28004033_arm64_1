package com.tencent.mm.plugin.game.ui.chat_tab;

import androidx.viewpager.widget.ViewPager;

/* loaded from: classes9.dex */
public class f implements ViewPager.OnPageChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatRoomTabUI f132826d;

    public f(ChatRoomTabUI chatRoomTabUI) {
        this.f132826d = chatRoomTabUI;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i16) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i16, float f16, int i17) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i16) {
        if (i16 == 1) {
            xu2.c cVar = this.f132826d.f132662p.f132706f;
            kotlin.jvm.internal.o.d(cVar);
            cVar.f427683b.k1();
        }
    }
}

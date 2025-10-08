package com.tencent.mm.plugin.topstory.ui.home;

import androidx.viewpager.widget.ViewPager;
import com.tencent.mm.plugin.topstory.ui.widget.TopStoryViewPager;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class z0 implements ViewPager.OnPageChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f165139d;

    public z0(j jVar) {
        this.f165139d = jVar;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i16) {
        StringBuilder sb6 = new StringBuilder("onPageScrollStateChanged:");
        sb6.append(i16);
        sb6.append(", canHideFakeIv:");
        j jVar = this.f165139d;
        sb6.append(jVar.V);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryHomeUIComponentImpl", sb6.toString(), null);
        if (i16 == 0) {
            if (!jVar.V) {
                jVar.V = true;
            } else {
                jVar.f165032z.postDelayed(new y0(this, jVar.I), 100L);
            }
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i16, float f16, int i17) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryHomeUIComponentImpl", "onPageSelected:" + i16, null);
        j jVar = this.f165139d;
        TopStoryViewPager topStoryViewPager = jVar.f165032z;
        ((o94.y) ((ArrayList) jVar.f165017q).get(i16)).getClass();
        topStoryViewPager.setUseCustomScrollIntercept(true);
        jVar.e(i16, true);
        if (jVar.G.k(i16).a()) {
            return;
        }
        jVar.G.k(i16).b();
    }
}

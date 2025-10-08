package com.tencent.mm.plugin.finder.live.widget;

import androidx.viewpager.widget.ViewPager;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class g7 implements ViewPager.OnPageChangeListener {

    /* renamed from: d */
    public final /* synthetic */ h7 f111882d;

    public g7(h7 h7Var) {
        this.f111882d = h7Var;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i16) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i16, float f16, int i17) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i16) throws JSONException {
        h7 h7Var = this.f111882d;
        h7Var.U = i16;
        h7Var.R();
        h7Var.U(i16);
    }
}

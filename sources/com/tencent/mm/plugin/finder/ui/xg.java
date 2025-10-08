package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import android.widget.LinearLayout;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderViewPager;
import com.tencent.mm.view.HardTouchableLayout;

/* loaded from: classes6.dex */
public final class xg extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderSettingsUI f122254d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xg(FinderSettingsUI finderSettingsUI) {
        super(0);
        this.f122254d = finderSettingsUI;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById = this.f122254d.findViewById(R.id.f41915hv4);
        LinearLayout linearLayout = (LinearLayout) viewFindViewById;
        int i16 = R.id.nup;
        TabLayout tabLayout = (TabLayout) q5.b.a(viewFindViewById, R.id.nup);
        if (tabLayout != null) {
            i16 = R.id.nuq;
            HardTouchableLayout hardTouchableLayout = (HardTouchableLayout) q5.b.a(viewFindViewById, R.id.nuq);
            if (hardTouchableLayout != null) {
                i16 = R.id.p16;
                FinderViewPager finderViewPager = (FinderViewPager) q5.b.a(viewFindViewById, R.id.p16);
                if (finderViewPager != null) {
                    return new y32.k(linearLayout, linearLayout, tabLayout, hardTouchableLayout, finderViewPager);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewFindViewById.getResources().getResourceName(i16)));
    }
}

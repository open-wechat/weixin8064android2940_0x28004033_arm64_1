package com.tencent.mm.plugin.finder.viewmodel.component;

import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.plugin.finder.view.FinderEdgeTransparentView;

/* loaded from: classes2.dex */
public final class uk implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TabLayout f128024d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f128025e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ fl f128026f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FinderEdgeTransparentView f128027g;

    public uk(TabLayout tabLayout, int i16, fl flVar, FinderEdgeTransparentView finderEdgeTransparentView) {
        this.f128024d = tabLayout;
        this.f128025e = i16;
        this.f128026f = flVar;
        this.f128027g = finderEdgeTransparentView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TabLayout tabLayout = this.f128024d;
        int selectedTabPosition = tabLayout.getSelectedTabPosition();
        ea.i iVarK = tabLayout.k(selectedTabPosition);
        if (iVarK != null) {
            iVarK.b();
        }
        int i16 = this.f128025e;
        if (selectedTabPosition >= 0 && selectedTabPosition < i16) {
            tabLayout.scrollTo((int) (((selectedTabPosition + 1) / i16) * tabLayout.getMeasuredWidth()), 0);
        }
        tabLayout.setOnScrollChangeListener(new tk(this.f128026f, this.f128027g, tabLayout));
    }
}

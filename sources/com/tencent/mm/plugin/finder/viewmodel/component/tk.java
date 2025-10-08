package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.plugin.finder.view.FinderEdgeTransparentView;
import com.tencent.mm.plugin.finder.view.FinderHomeTabRedDotTipsBubbleView;

/* loaded from: classes2.dex */
public final class tk implements View.OnScrollChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ fl f127929a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FinderEdgeTransparentView f127930b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ TabLayout f127931c;

    public tk(fl flVar, FinderEdgeTransparentView finderEdgeTransparentView, TabLayout tabLayout) {
        this.f127929a = flVar;
        this.f127930b = finderEdgeTransparentView;
        this.f127931c = tabLayout;
    }

    @Override // android.view.View.OnScrollChangeListener
    public final void onScrollChange(View view, int i16, int i17, int i18, int i19) {
        je0.b bVar = new je0.b();
        bVar.c(view);
        bVar.b(i16);
        bVar.b(i17);
        bVar.b(i18);
        bVar.b(i19);
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC$setTabLayoutScroll$1$2$1", "android/view/View$OnScrollChangeListener", "onScrollChange", "(Landroid/view/View;IIII)V", this, bVar.a());
        fl.Y3(this.f127929a, this.f127930b, this.f127931c, 0, 0, 12, null);
        AppCompatActivity activity = this.f127929a.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        FinderHomeTabFragment fragment = ((FinderHomeUIC) d05.z.f207384a.a(activity).a(FinderHomeUIC.class)).getActiveFragment();
        kotlin.jvm.internal.o.g(fragment, "fragment");
        com.tencent.mm.plugin.finder.convert.pf pfVar = ((l1) d05.z.f207384a.b(fragment).a(l1.class)).f126962i;
        if (pfVar != null) {
            int iAbs = Math.abs(i16 - i18);
            FinderHomeTabRedDotTipsBubbleView finderHomeTabRedDotTipsBubbleView = pfVar.f98566r;
            if (finderHomeTabRedDotTipsBubbleView != null && finderHomeTabRedDotTipsBubbleView.getVisibility() == 0 && iAbs >= ((Number) ((oh5.n) pfVar.f98570v).getValue()).intValue()) {
                Runnable runnable = pfVar.f98562n;
                if (runnable != null) {
                    pfVar.f98563o.removeCallbacks(runnable);
                }
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullMergedHeaderConvert", "onTabScroll tipsLayoutDismiss", null);
                finderHomeTabRedDotTipsBubbleView.a(false);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC$setTabLayoutScroll$1$2$1", "android/view/View$OnScrollChangeListener", "onScrollChange", "(Landroid/view/View;IIII)V");
    }
}

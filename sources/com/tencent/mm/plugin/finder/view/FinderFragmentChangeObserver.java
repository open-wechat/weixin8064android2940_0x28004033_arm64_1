package com.tencent.mm.plugin.finder.view;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.ViewPager;
import com.tencent.mm.plugin.finder.feed.ui.FinderProfileUI;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderVideoRecycler;
import com.tencent.mm.ui.MMActivity;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b&\u0018\u0000 \u00102\u00020\u00012\u00020\u0002:\u0001\u0011R\u0017\u0010\u0004\u001a\u00020\u00038\u0006\u00a2\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0016\u0010\u000f\u001a\u00020\f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u000f\u0010\u000e\u00a8\u0006\u0012"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/FinderFragmentChangeObserver;", "Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;", "Lcom/tencent/mm/plugin/finder/view/r9;", "Lcom/tencent/mm/ui/MMActivity;", EnvConsts.ACTIVITY_MANAGER_SRVNAME, "Lcom/tencent/mm/ui/MMActivity;", "getActivity", "()Lcom/tencent/mm/ui/MMActivity;", "", "Lcom/tencent/mm/plugin/finder/ui/fragment/FinderHomeTabFragment;", "fragments", "Ljava/util/List;", "", "lastIndex", "I", "lastType", "Companion", "com/tencent/mm/plugin/finder/view/s9", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public abstract class FinderFragmentChangeObserver implements ViewPager.OnPageChangeListener, r9 {
    public static final s9 Companion = new s9(null);
    public static final String TAG = "Finder.FragmentChangeObserver";
    private final MMActivity activity;
    private final List<FinderHomeTabFragment> fragments;
    private int lastIndex;
    private int lastType;

    public FinderFragmentChangeObserver(MMActivity activity, List fragments) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(fragments, "fragments");
        this.activity = activity;
        this.fragments = fragments;
        this.lastIndex = -1;
        this.lastType = -1;
    }

    public final void a() {
        int i16 = 0;
        for (Object obj : this.fragments) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            FinderHomeTabFragment finderHomeTabFragment = (FinderHomeTabFragment) obj;
            if (this.lastIndex == i16) {
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).t4(finderHomeTabFragment);
                finderHomeTabFragment.U();
                l(false, i16, finderHomeTabFragment);
                ((FinderVideoRecycler) d05.u.f207372a.e(dz0.w6.class).a(FinderVideoRecycler.class)).N3(t9.f125051d);
            }
            i16 = i17;
        }
    }

    public final void b() {
        int i16 = this.lastIndex;
        i(i16, i16, this.lastType, this.fragments.get(i16).f121580p);
        FinderHomeTabFragment finderHomeTabFragment = (FinderHomeTabFragment) ph5.n0.Y(this.fragments, this.lastIndex);
        if (finderHomeTabFragment != null) {
            FragmentActivity activity = finderHomeTabFragment.getActivity();
            if (activity != null) {
                if (this.lastIndex == -1) {
                    Activity activityYa = ((com.tencent.mm.plugin.finder.service.l3) ((pp2.b8) bv4.n0.c(pp2.b8.class))).ya();
                    if (activityYa == null) {
                        activityYa = finderHomeTabFragment.getActivity();
                    }
                    if (kotlin.jvm.internal.o.b(activity, activityYa)) {
                        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).d1(finderHomeTabFragment);
                    }
                } else {
                    ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).d1(finderHomeTabFragment);
                }
            }
            finderHomeTabFragment.T();
            l(true, this.lastIndex, finderHomeTabFragment);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i16) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i16, float f16, int i17) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i16) {
        if (i16 >= 0 && i16 < this.fragments.size()) {
            MMActivity mMActivity = this.activity;
            FinderProfileUI finderProfileUI = mMActivity instanceof FinderProfileUI ? (FinderProfileUI) mMActivity : null;
            boolean zT6 = finderProfileUI != null ? finderProfileUI.T6() : false;
            String name = this.fragments.get(i16).getClass().getName();
            ((yc2.h0) ((pp2.qa) bv4.n0.c(pp2.qa.class))).getClass();
            String str = (String) yc2.h0.f433913i.H.get(name);
            if (!zT6 && str != null) {
                ux1.o.f376767j = name;
            }
        }
        int i17 = this.lastIndex;
        if (i17 != i16) {
            f2(i17, i16, this.lastType, this.fragments.get(i16).f121580p);
            int i18 = 0;
            FinderHomeTabFragment finderHomeTabFragment = null;
            for (Object obj : this.fragments) {
                int i19 = i18 + 1;
                if (i18 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                FinderHomeTabFragment finderHomeTabFragment2 = (FinderHomeTabFragment) obj;
                if (i16 == i18) {
                    finderHomeTabFragment = finderHomeTabFragment2;
                } else if (this.lastIndex == i18) {
                    finderHomeTabFragment2.U();
                    l(false, i18, finderHomeTabFragment2);
                }
                if (i16 != i18) {
                    ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).t4(finderHomeTabFragment2);
                }
                i18 = i19;
            }
            i(this.lastIndex, i16, this.lastType, this.fragments.get(i16).f121580p);
            if (finderHomeTabFragment != null) {
                FragmentActivity activity = finderHomeTabFragment.getActivity();
                if (activity != null) {
                    if (this.lastIndex == -1) {
                        Activity activityYa = ((com.tencent.mm.plugin.finder.service.l3) ((pp2.b8) bv4.n0.c(pp2.b8.class))).ya();
                        if (activityYa == null) {
                            activityYa = finderHomeTabFragment.getActivity();
                        }
                        if (kotlin.jvm.internal.o.b(activity, activityYa)) {
                            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).d1(finderHomeTabFragment);
                        }
                    } else {
                        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).d1(finderHomeTabFragment);
                    }
                }
                finderHomeTabFragment.T();
                l(true, i16, finderHomeTabFragment);
            }
        }
        this.lastIndex = i16;
        this.lastType = this.fragments.get(i16).f121580p;
    }
}

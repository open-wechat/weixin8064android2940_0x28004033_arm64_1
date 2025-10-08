package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.plugin.finder.view.FinderFragmentChangeObserver;
import com.tencent.mm.plugin.finder.view.tabcomp.IFinderTabProvider;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.view.HardTouchableLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\b\u000b\u0010\fB\u0011\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\r\u00a2\u0006\u0004\b\u000b\u0010\u000fR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b\u00a8\u0006\u0010"}, d2 = {"Lcom/tencent/mm/plugin/finder/viewmodel/component/FinderTabUIC;", "Lcom/tencent/mm/ui/component/UIComponent;", "Lcom/tencent/mm/plugin/finder/view/tabcomp/IFinderTabProvider;", "tabProvider", "Lcom/tencent/mm/plugin/finder/view/tabcomp/IFinderTabProvider;", "R3", "()Lcom/tencent/mm/plugin/finder/view/tabcomp/IFinderTabProvider;", "setTabProvider", "(Lcom/tencent/mm/plugin/finder/view/tabcomp/IFinderTabProvider;)V", "Landroidx/appcompat/app/AppCompatActivity;", EnvConsts.ACTIVITY_MANAGER_SRVNAME, "<init>", "(Landroidx/appcompat/app/AppCompatActivity;)V", "Landroidx/fragment/app/Fragment;", "fragment", "(Landroidx/fragment/app/Fragment;)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public abstract class FinderTabUIC extends UIComponent {

    /* renamed from: d */
    public int f125646d;

    /* renamed from: e */
    public boolean f125647e;

    /* renamed from: f */
    public boolean f125648f;

    /* renamed from: g */
    public TabLayout f125649g;

    /* renamed from: h */
    public ViewPager f125650h;

    /* renamed from: i */
    public WxRecyclerView f125651i;

    /* renamed from: m */
    public on2.b f125652m;

    /* renamed from: n */
    public po2.b0 f125653n;

    /* renamed from: o */
    public final CopyOnWriteArraySet f125654o;

    /* renamed from: p */
    public List f125655p;

    /* renamed from: q */
    public List f125656q;

    /* renamed from: r */
    public po2.z f125657r;

    /* renamed from: s */
    public po2.a0 f125658s;

    /* renamed from: t */
    public FinderFragmentChangeObserver f125659t;
    public IFinderTabProvider tabProvider;

    /* renamed from: u */
    public final boolean f125660u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderTabUIC(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f125646d = -1;
        this.f125647e = true;
        this.f125654o = new CopyOnWriteArraySet();
        com.tencent.mm.plugin.finder.storage.a20 a20Var = com.tencent.mm.plugin.finder.storage.a20.f118939a;
        this.f125660u = ((Number) ((o32.g) ((oh5.n) com.tencent.mm.plugin.finder.storage.a20.f119153o4).getValue()).p()).intValue() == 1;
    }

    public static /* synthetic */ void D3(FinderTabUIC finderTabUIC, int i16, po2.i iVar, FinderHomeTabFragment finderHomeTabFragment, boolean z16, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addTabAndFragment");
        }
        if ((i17 & 8) != 0) {
            z16 = false;
        }
        finderTabUIC.C3(i16, iVar, finderHomeTabFragment, z16);
    }

    public static void E3(FinderTabUIC finderTabUIC, po2.i tab, FinderHomeTabFragment fragment, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addTabAndFragment");
        }
        if ((i16 & 4) != 0) {
            z16 = false;
        }
        finderTabUIC.getClass();
        kotlin.jvm.internal.o.g(tab, "tab");
        kotlin.jvm.internal.o.g(fragment, "fragment");
        finderTabUIC.C3(finderTabUIC.T3().size(), tab, fragment, z16);
    }

    public static /* synthetic */ void b4(FinderTabUIC finderTabUIC, int i16, int i17, int i18, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: removeTabAndFragment");
        }
        if ((i18 & 2) != 0) {
            i17 = -1;
        }
        finderTabUIC.a4(i16, i17);
    }

    public static /* synthetic */ void d4(FinderTabUIC finderTabUIC, int i16, int i17, int i18, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: removeTabAndFragmentByTabType");
        }
        if ((i18 & 2) != 0) {
            i17 = -1;
        }
        finderTabUIC.c4(i16, i17);
    }

    public static /* synthetic */ void h4(FinderTabUIC finderTabUIC, int i16, boolean z16, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: selectTab");
        }
        if ((i17 & 2) != 0) {
            z16 = false;
        }
        finderTabUIC.g4(i16, z16);
    }

    public void B3(po2.i iVar, int i16) {
        TabLayout tabLayout = this.f125649g;
        if (tabLayout != null) {
            ea.i iVarL = tabLayout.l();
            if (iVar != null) {
                iVarL.d(iVar.a());
                iVar.c((ViewGroup) iVarL.f219940f);
                iVar.e(false);
                if (iVar instanceof po2.k) {
                    iVarL.c(((po2.k) iVar).i(getContext()));
                }
            }
            iVarL.f219935a = iVar;
            if (i16 >= 0) {
                tabLayout.c(iVarL, i16, tabLayout.f26172d.isEmpty());
            } else {
                tabLayout.b(iVarL);
            }
        }
    }

    public final void C3(int i16, po2.i tab, FinderHomeTabFragment fragment, boolean z16) {
        int size;
        boolean z17;
        int i17;
        kotlin.jvm.internal.o.g(tab, "tab");
        kotlin.jvm.internal.o.g(fragment, "fragment");
        if (!this.f125648f || !kotlin.jvm.internal.m0.g(T3())) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderTabUIC", "addTabAndFragment param error", null);
            return;
        }
        if (i16 <= T3().size()) {
            size = i16;
        } else {
            StringBuilder sb6 = new StringBuilder("reoderTabPos ");
            com.tencent.mm.plugin.finder.profile.uic.ag agVar = tab instanceof com.tencent.mm.plugin.finder.profile.uic.ag ? (com.tencent.mm.plugin.finder.profile.uic.ag) tab : null;
            sb6.append(agVar != null ? Integer.valueOf(agVar.f329214i) : null);
            sb6.append(" pos from:");
            sb6.append(i16);
            sb6.append(" to:");
            sb6.append(T3().size());
            sb6.append('!');
            com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderTabUIC", sb6.toString(), null);
            size = T3().size();
        }
        if (this.f125660u && (i17 = tab.f329204b) >= 0 && i17 < Integer.MAX_VALUE) {
            Iterator it = T3().iterator();
            int i18 = 0;
            while (true) {
                if (it.hasNext()) {
                    Object next = it.next();
                    int i19 = i18 + 1;
                    if (i18 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    if (((po2.i) next).f329204b > tab.f329204b) {
                        StringBuilder sb7 = new StringBuilder("reoderTabPos ");
                        com.tencent.mm.plugin.finder.profile.uic.ag agVar2 = tab instanceof com.tencent.mm.plugin.finder.profile.uic.ag ? (com.tencent.mm.plugin.finder.profile.uic.ag) tab : null;
                        sb7.append(agVar2 != null ? Integer.valueOf(agVar2.f329214i) : null);
                        sb7.append(" pos from:");
                        sb7.append(size);
                        sb7.append(" to:");
                        sb7.append(i18);
                        sb7.append('!');
                        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderTabUIC", sb7.toString(), null);
                        size = i18;
                    } else {
                        i18 = i19;
                    }
                } else {
                    StringBuilder sb8 = new StringBuilder("reoderTabPos  ");
                    com.tencent.mm.plugin.finder.profile.uic.ag agVar3 = tab instanceof com.tencent.mm.plugin.finder.profile.uic.ag ? (com.tencent.mm.plugin.finder.profile.uic.ag) tab : null;
                    sb8.append(agVar3 != null ? Integer.valueOf(agVar3.f329214i) : null);
                    sb8.append(" priority is max, pos from:");
                    sb8.append(size);
                    sb8.append(" to:");
                    sb8.append(T3().size());
                    sb8.append('!');
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderTabUIC", sb8.toString(), null);
                    size = T3().size();
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderTabUIC", "after reoderTabPos position from:" + i16 + " to " + size, null);
        if (size >= 0 && size <= T3().size()) {
            int iL3 = L3();
            tab.f329203a = size;
            kotlin.jvm.internal.m0.b(T3()).add(size, tab);
            if (this.f125649g != null) {
                B3(tab, size);
            }
            on2.b bVar = this.f125652m;
            if (bVar != null) {
                z17 = false;
                bVar.a(new on2.a(0, size), fragment);
            } else {
                z17 = false;
            }
            if (z16) {
                h4(this, size, z17, 2, null);
            } else if (iL3 >= size) {
                g4(iL3 + 1, true);
            }
        }
        J3();
    }

    public void F3() {
        TabLayout tabLayout = this.f125649g;
        if (tabLayout != null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderTabUIC", "ajustIndicator:" + tabLayout.getTabCount(), null);
            if (tabLayout.getTabCount() <= 1) {
                return;
            }
            tabLayout.post(new z60(this));
        }
    }

    public void G3() {
        ea.i iVarK;
        TabLayout tabLayout = this.f125649g;
        if (tabLayout != null) {
            int tabCount = tabLayout.getTabCount();
            ViewGroup viewGroupN3 = N3();
            if (viewGroupN3 != null) {
                boolean z16 = false;
                for (int i16 = 0; i16 < tabCount; i16++) {
                    TabLayout tabLayout2 = this.f125649g;
                    Object obj = (tabLayout2 == null || (iVarK = tabLayout2.k(i16)) == null) ? null : iVarK.f219935a;
                    kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.view.tabcomp.FinderBaseTab");
                    int[] iArrB = ((po2.i) obj).b();
                    if (iArrB[0] > 0 || iArrB[1] > 0) {
                        j4(viewGroupN3, i16, is4.a.b(viewGroupN3.getContext(), iArrB[0]), is4.a.b(viewGroupN3.getContext(), iArrB[1]));
                        z16 = true;
                    }
                }
                if (z16) {
                    viewGroupN3.requestLayout();
                }
            }
        }
    }

    public void I3() {
        TabLayout tabLayout = this.f125649g;
        if (tabLayout != null) {
            tabLayout.a(new a70(this, tabLayout));
            int i16 = 0;
            for (Object obj : T3()) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                po2.i iVar = (po2.i) obj;
                iVar.f329203a = i16;
                B3(iVar, -1);
                i16 = i17;
            }
            F3();
        }
    }

    public void J3() {
        if (T3().size() <= 1) {
            HardTouchableLayout hardTouchableLayoutH = Q3().h();
            if (hardTouchableLayoutH == null) {
                return;
            }
            hardTouchableLayoutH.setVisibility(8);
            return;
        }
        HardTouchableLayout hardTouchableLayoutH2 = Q3().h();
        if (hardTouchableLayoutH2 == null) {
            return;
        }
        hardTouchableLayoutH2.setVisibility(0);
    }

    public abstract IFinderTabProvider K3();

    public final int L3() {
        ViewPager viewPager = this.f125650h;
        return viewPager != null ? viewPager.getCurrentItem() : this.f125646d;
    }

    public final List M3() {
        List list = this.f125655p;
        if (list != null) {
            return list;
        }
        kotlin.jvm.internal.o.o("fragments");
        throw null;
    }

    public ViewGroup N3() {
        View childAt;
        TabLayout tabLayout = this.f125649g;
        if (tabLayout == null || (childAt = tabLayout.getChildAt(0)) == null) {
            return null;
        }
        return (ViewGroup) childAt;
    }

    public int O3() {
        TabLayout tabLayout = this.f125649g;
        return tabLayout != null ? tabLayout.getSelectedTabPosition() : this.f125646d;
    }

    public final po2.i P3(int i16) {
        List listT3 = T3();
        if (!(i16 >= 0 && i16 < listT3.size())) {
            listT3 = null;
        }
        if (listT3 != null) {
            return (po2.i) T3().get(i16);
        }
        return null;
    }

    public final po2.a0 Q3() {
        po2.a0 a0Var = this.f125658s;
        if (a0Var != null) {
            return a0Var;
        }
        kotlin.jvm.internal.o.o("tabContainer");
        throw null;
    }

    public final IFinderTabProvider R3() {
        IFinderTabProvider iFinderTabProvider = this.tabProvider;
        if (iFinderTabProvider != null) {
            return iFinderTabProvider;
        }
        kotlin.jvm.internal.o.o("tabProvider");
        throw null;
    }

    public final po2.z S3() {
        po2.z zVar = this.f125657r;
        if (zVar != null) {
            return zVar;
        }
        kotlin.jvm.internal.o.o("tabViewAction");
        throw null;
    }

    public final List T3() {
        List list = this.f125656q;
        if (list != null) {
            return list;
        }
        kotlin.jvm.internal.o.o("tabs");
        throw null;
    }

    public void U3() {
    }

    public void V3() {
    }

    public final void W3() {
        if (this.tabProvider != null) {
            return;
        }
        IFinderTabProvider iFinderTabProviderK3 = K3();
        kotlin.jvm.internal.o.g(iFinderTabProviderK3, "<set-?>");
        this.tabProvider = iFinderTabProviderK3;
        List listFragments = R3().fragments();
        kotlin.jvm.internal.o.g(listFragments, "<set-?>");
        this.f125655p = listFragments;
        List listTabs = R3().tabs();
        kotlin.jvm.internal.o.g(listTabs, "<set-?>");
        this.f125656q = listTabs;
        po2.z zVarTabViewAction = R3().tabViewAction();
        kotlin.jvm.internal.o.g(zVarTabViewAction, "<set-?>");
        this.f125657r = zVarTabViewAction;
        po2.a0 a0VarTabContainer = R3().tabContainer();
        kotlin.jvm.internal.o.g(a0VarTabContainer, "<set-?>");
        this.f125658s = a0VarTabContainer;
        this.f125648f = R3().isDynamic();
        U3();
    }

    public void X3() {
    }

    public void Y3(int i16) {
    }

    public final void a4(int i16, int i17) {
        if (!this.f125648f || !kotlin.jvm.internal.m0.g(T3())) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderTabUIC", "removeTabAndFragment param error", null);
            return;
        }
        if (this.f125648f && i16 >= 0 && i16 < T3().size()) {
            kotlin.jvm.internal.m0.b(T3()).remove(i16);
            e4(i16);
            on2.b bVar = this.f125652m;
            if (bVar != null) {
                bVar.a(new on2.a(2, i16), null);
            }
            if (i17 <= -1 || i17 >= T3().size()) {
                int i18 = i16 - 1;
                if (i18 < 0) {
                    i18 = 0;
                }
                h4(this, i18, false, 2, null);
            } else {
                h4(this, i17, false, 2, null);
            }
        }
        J3();
    }

    public final void c4(int i16, int i17) {
        int iIndexOf = -1;
        for (FinderHomeTabFragment finderHomeTabFragment : M3()) {
            if (finderHomeTabFragment.f121580p == i16) {
                iIndexOf = M3().indexOf(finderHomeTabFragment);
            }
        }
        if (iIndexOf >= 0) {
            a4(iIndexOf, i17);
        }
        J3();
    }

    public void e4(int i16) {
        TabLayout tabLayout = this.f125649g;
        if (tabLayout != null) {
            tabLayout.o(i16);
        }
    }

    public final void f4() {
        ah0.v.T(0L, new h70(this));
    }

    public void g4(int i16, boolean z16) {
        ea.i iVarK;
        TabLayout tabLayout = this.f125649g;
        if (tabLayout != null) {
            if (!(i16 >= 0 && i16 < tabLayout.getTabCount())) {
                tabLayout = null;
            }
            if (tabLayout == null || (iVarK = tabLayout.k(i16)) == null) {
                return;
            }
            if (z16 || !iVarK.a()) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderTabUIC", "selectTab :" + i16, null);
                iVarK.b();
            }
            Y3(i16);
        }
    }

    public final FinderHomeTabFragment getActiveFragment() {
        ViewPager viewPager = this.f125650h;
        int currentItem = viewPager != null ? viewPager.getCurrentItem() : this.f125646d;
        if (currentItem < 0 || currentItem >= M3().size()) {
            currentItem = 0;
        }
        return (FinderHomeTabFragment) M3().get(currentItem);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        W3();
        return Q3().getLayoutId();
    }

    public final void i4(int i16) throws Resources.NotFoundException {
        ViewPager viewPager;
        if (i16 > -1 && (viewPager = this.f125650h) != null) {
            viewPager.setCurrentItem(i16, this.f125647e);
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderTabUIC", "setCurrentPage :" + i16, null);
    }

    public final void j4(ViewGroup viewGroup, int i16, int i17, int i18) {
        if (i17 == 0 && i18 == 0) {
            return;
        }
        if (viewGroup != null) {
            if (!(viewGroup.getChildCount() > i16 && i16 >= 0)) {
                viewGroup = null;
            }
            if (viewGroup != null) {
                View childAt = viewGroup.getChildAt(i16);
                ViewGroup.LayoutParams layoutParams = childAt != null ? childAt.getLayoutParams() : null;
                if (layoutParams instanceof LinearLayout.LayoutParams) {
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                    layoutParams2.leftMargin = i17;
                    layoutParams2.rightMargin = i18;
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderTabUIC", "setMargins : invalidate" + i16, null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchFieldException, Resources.NotFoundException, SecurityException, IllegalArgumentException {
        FragmentManager supportFragmentManager;
        W3();
        if (M3().size() != T3().size()) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderTabUIC", "fragments size must not be equal to tabs", null);
            throw new IllegalArgumentException("FinderTabUIC: fragments size must not be equal to tabs");
        }
        po2.a0 a0VarQ3 = Q3();
        Window window = getActivity().getWindow();
        kotlin.jvm.internal.o.f(window, "getWindow(...)");
        a0VarQ3.c(window);
        if (this.tabProvider != null) {
            this.f125649g = Q3().g();
            this.f125650h = Q3().e();
            this.f125651i = Q3().b();
            V3();
        }
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        ((MMActivity) activity).setTitleBarClickListener(new e70(this), new f70(this));
        View viewF = Q3().f();
        if (viewF != null) {
            viewF.setOnClickListener(new g70(this));
        }
        this.f125659t = new d70(this, getActivity(), M3());
        ViewPager viewPager = this.f125650h;
        if (viewPager != null) {
            if (getFragment() != null) {
                Fragment fragment = getFragment();
                kotlin.jvm.internal.o.d(fragment);
                supportFragmentManager = fragment.getChildFragmentManager();
            } else {
                supportFragmentManager = getActivity().getSupportFragmentManager();
            }
            kotlin.jvm.internal.o.d(supportFragmentManager);
            if (this.f125648f) {
                on2.b bVar = new on2.b(viewPager, supportFragmentManager, kotlin.jvm.internal.m0.b(M3()));
                this.f125652m = bVar;
                viewPager.setAdapter(bVar);
                int size = T3().size() + 3;
                if (size > 5) {
                    size = 5;
                }
                viewPager.setOffscreenPageLimit(size);
            } else {
                viewPager.setAdapter(new on2.f(supportFragmentManager, M3(), 0));
                viewPager.setOffscreenPageLimit(T3().size() + 1);
            }
            FinderFragmentChangeObserver finderFragmentChangeObserver = this.f125659t;
            if (finderFragmentChangeObserver == null) {
                kotlin.jvm.internal.o.o("fragmentChangeObserver");
                throw null;
            }
            viewPager.addOnPageChangeListener(finderFragmentChangeObserver);
            int iIntValue = ((Number) com.tencent.mm.plugin.finder.storage.a20.f118939a.Z0().p()).intValue();
            if (iIntValue > 0) {
                Context context = viewPager.getContext();
                try {
                    Field declaredField = ViewPager.class.getDeclaredField("mScroller");
                    kotlin.jvm.internal.o.f(declaredField, "getDeclaredField(...)");
                    declaredField.setAccessible(true);
                    declaredField.set(viewPager, new j42.c1(context, iIntValue));
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("ViewPagerExt", e16, "", new Object[0]);
                }
            }
        }
        I3();
        HardTouchableLayout hardTouchableLayoutH = Q3().h();
        if (hardTouchableLayoutH != null) {
            hardTouchableLayoutH.setOnDoubleClickListener(new c70(this));
        }
        h4(this, 0, false, 2, null);
        f4();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderTabUIC", "onDestroy", null);
        on2.b bVar = this.f125652m;
        if (bVar != null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.DynamicAdapter", "removePendingActions", null);
            ((ArrayList) bVar.f321094o).clear();
            ((ArrayList) bVar.f321095p).clear();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderTabUIC(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f125646d = -1;
        this.f125647e = true;
        this.f125654o = new CopyOnWriteArraySet();
        com.tencent.mm.plugin.finder.storage.a20 a20Var = com.tencent.mm.plugin.finder.storage.a20.f118939a;
        this.f125660u = ((Number) ((o32.g) ((oh5.n) com.tencent.mm.plugin.finder.storage.a20.f119153o4).getValue()).p()).intValue() == 1;
    }
}

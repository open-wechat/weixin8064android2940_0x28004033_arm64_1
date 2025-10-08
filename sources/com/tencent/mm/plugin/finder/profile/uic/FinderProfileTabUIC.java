package com.tencent.mm.plugin.finder.profile.uic;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.profile.FinderProfileProductFragment;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.ad0;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.plugin.finder.view.FinderViewPager;
import com.tencent.mm.plugin.finder.view.tabcomp.IFinderTabProvider;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.view.HardTouchableLayout;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import kotlin.Metadata;
import wq4.al2;
import wq4.eo2;
import wq4.ir0;
import wq4.jr0;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0005\t\n\u000b\f\rB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\b\u0004\u0010\b\u00a8\u0006\u000e"}, d2 = {"Lcom/tencent/mm/plugin/finder/profile/uic/FinderProfileTabUIC;", "Lcom/tencent/mm/plugin/finder/viewmodel/component/FinderTabUIC;", "Landroidx/appcompat/app/AppCompatActivity;", EnvConsts.ACTIVITY_MANAGER_SRVNAME, "<init>", "(Landroidx/appcompat/app/AppCompatActivity;)V", "Landroidx/fragment/app/Fragment;", "fragment", "(Landroidx/fragment/app/Fragment;)V", "com/tencent/mm/plugin/finder/profile/uic/sf", "com/tencent/mm/plugin/finder/profile/uic/tf", "com/tencent/mm/plugin/finder/profile/uic/ag", "com/tencent/mm/plugin/finder/profile/uic/bg", "com/tencent/mm/plugin/finder/profile/uic/cg", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderProfileTabUIC extends FinderTabUIC {
    public static int G;
    public int A;
    public String B;
    public final String C;
    public final HashMap D;
    public final String E;
    public final String F;

    /* renamed from: v */
    public boolean f116541v;

    /* renamed from: w */
    public final oh5.g f116542w;

    /* renamed from: x */
    public final oh5.g f116543x;

    /* renamed from: y */
    public boolean f116544y;

    /* renamed from: z */
    public boolean f116545z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderProfileTabUIC(AppCompatActivity activity) throws Resources.NotFoundException {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f116542w = oh5.h.a(new jh(this));
        this.f116543x = oh5.h.a(new kh(this));
        String string = getContext().getResources().getString(R.string.f3r);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        this.B = string;
        StringBuilder sb6 = new StringBuilder("[Provider] username=");
        sb6.append(t4());
        sb6.append(" isSelf=");
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        sb6.append(((n2) zVar.a((AppCompatActivity) context).a(n2.class)).isSelf());
        sb6.append(" isSelfFlag=");
        Activity context2 = getContext();
        kotlin.jvm.internal.o.g(context2, "context");
        if (!(context2 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        sb6.append(((n2) zVar.a((AppCompatActivity) context2).a(n2.class)).isSelfFlag());
        sb6.append(" isPrivateAccount=");
        b32.g gVar = b32.h.f11556a;
        sb6.append(j42.r.f(gVar.b(t4())));
        sb6.append(" profileContact=");
        sb6.append(gVar.b(t4()) != null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProfileTabUIC", sb6.toString(), null);
        this.C = np2.c.e(getContext());
        this.D = new HashMap();
        this.E = "wx2bff878c51bab23b";
        this.F = "pages/index/index";
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC
    public void I3() {
        TabLayout tabLayout = this.f125649g;
        if (tabLayout != null) {
            tabLayout.a(new mg(this, tabLayout));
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

    /* JADX WARN: Removed duplicated region for block: B:90:0x009c  */
    @Override // com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void J3() {
        /*
            Method dump skipped, instructions count: 436
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.profile.uic.FinderProfileTabUIC.J3():void");
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC
    public IFinderTabProvider K3() {
        return new tf(this);
    }

    public final void k4(po2.i tab, boolean z16) {
        kotlin.jvm.internal.o.g(tab, "tab");
        HashMap map = this.D;
        int i16 = ((ag) tab).f116601k;
        Integer num = (Integer) map.get(Integer.valueOf(i16));
        if (num != null) {
            FinderProfileEmptyLoadingFragment finderProfileEmptyLoadingFragment = new FinderProfileEmptyLoadingFragment();
            finderProfileEmptyLoadingFragment.f121580p = i16;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProfileTabUIC", "addTabWithEmptyLoadingFragment, tabType: " + i16 + ", tabName: " + s4(i16), null);
            C3(num.intValue(), tab, finderProfileEmptyLoadingFragment, z16);
            Integer num2 = (Integer) map.get(Integer.valueOf(i16));
            if ((num2 != null && num2.intValue() == 0) || map.size() == 1) {
                ah0.v.V(new lh(tab, this));
            }
        }
    }

    public final void l4() {
        HardTouchableLayout hardTouchableLayoutH = Q3().h();
        if (hardTouchableLayoutH != null) {
            hardTouchableLayoutH.setVisibility(8);
        }
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        lb lbVar = (lb) zVar.a((AppCompatActivity) context).e(lb.class);
        View view = lbVar != null ? (View) ((oh5.n) lbVar.f117065p1).getValue() : null;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileTabUIC", "changeTabLayoutToJustWatchedMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileTabUIC", "changeTabLayoutToJustWatchedMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view2 = (View) ((oh5.n) this.f116543x).getValue();
        if (view2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileTabUIC", "changeTabLayoutToJustWatchedMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileTabUIC", "changeTabLayoutToJustWatchedMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        ViewPager viewPager = this.f125650h;
        if (viewPager instanceof FinderViewPager) {
            ((FinderViewPager) viewPager).setEnableSrollHorizontally(false);
        }
    }

    public boolean m4(int i16) {
        boolean z16;
        FinderHomeTabFragment finderHomeTabFragment;
        Iterator it = M3().iterator();
        while (true) {
            if (!it.hasNext()) {
                z16 = false;
                break;
            }
            if (((FinderHomeTabFragment) it.next()).f121580p == i16) {
                z16 = true;
                break;
            }
        }
        if (!z16) {
            return false;
        }
        Iterator it5 = M3().iterator();
        while (true) {
            if (!it5.hasNext()) {
                finderHomeTabFragment = null;
                break;
            }
            finderHomeTabFragment = (FinderHomeTabFragment) it5.next();
            if (finderHomeTabFragment.f121580p == i16) {
                break;
            }
        }
        return (finderHomeTabFragment instanceof FinderProfileEmptyLoadingFragment) ^ true;
    }

    public final void n4() {
        a20 a20Var = a20.f118939a;
        if (!(((Number) ((o32.g) ((oh5.n) a20.f119138n4).getValue()).p()).intValue() == 1)) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProfileTabUIC", "checkShopTab unSupport shop tab!", null);
        } else if (((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).isTeenMode()) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProfileTabUIC", "checkShopTab isTeenMode!", null);
        } else {
            w4(12, new FinderProfileProductFragment());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:383:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x03ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o4(wq4.ft2 r13) {
        /*
            Method dump skipped, instructions count: 1020
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.profile.uic.FinderProfileTabUIC.o4(wq4.ft2):void");
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC, com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchFieldException, Resources.NotFoundException, SecurityException, IllegalArgumentException {
        super.onCreate(bundle);
        ViewPager viewPager = this.f125650h;
        if (viewPager instanceof FinderViewPager) {
            FinderViewPager finderViewPager = (FinderViewPager) viewPager;
            finderViewPager.setOffscreenPageLimit(20);
            finderViewPager.setEnableViewPagerScroll(true);
        }
        J3();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        Intent intent;
        int intExtra;
        AppCompatActivity activity = getActivity();
        if (activity != null && (intent = activity.getIntent()) != null && (45 == (intExtra = intent.getIntExtra("key_enter_profile_type", 0)) || 46 == intExtra || 56 == intExtra || 55 == intExtra || 57 == intExtra)) {
            AppCompatActivity context = getActivity();
            kotlin.jvm.internal.o.g(context, "context");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
            al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
            f60.x xVar = (f60.x) bv4.n0.c(f60.x.class);
            AppCompatActivity activity2 = getActivity();
            oh5.l[] lVarArr = new oh5.l[5];
            qq1.c cVar = qq1.c.MainUI;
            lVarArr[0] = new oh5.l("page_id", String.valueOf(40004));
            lVarArr[1] = new oh5.l("comment_scene", al2VarJ3 != null ? Integer.valueOf(al2VarJ3.getInteger(5)) : null);
            lVarArr[2] = new oh5.l("author_finder_name", t4());
            lVarArr[3] = new oh5.l("newlife_enter_profile_source", Integer.valueOf(intExtra));
            String stringExtra = getActivity().getIntent().getStringExtra("key_search_click_id");
            if (stringExtra == null) {
                stringExtra = "";
            }
            lVarArr[4] = new oh5.l("click_id", stringExtra);
            Map mapJ = ph5.c1.j(lVarArr);
            fc3.n0 n0Var = (fc3.n0) xVar;
            n0Var.getClass();
            if (activity2 != null) {
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Cd(activity2, 48, new fc3.m0(n0Var, mapJ));
            }
        }
        a20 a20Var = a20.f118939a;
        oh5.g gVar = a20.T9;
        if (ah0.v.y(((Number) ((o32.g) ((oh5.n) gVar).getValue()).p()).intValue(), 1)) {
            Activity context2 = getContext();
            kotlin.jvm.internal.o.g(context2, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context2 instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            if (!((n2) zVar.a((AppCompatActivity) context2).a(n2.class)).C3()) {
                ah0.v.V(new lg(this));
            }
        }
        if (ah0.v.y(((Number) ((o32.g) ((oh5.n) gVar).getValue()).p()).intValue(), 2)) {
            Activity context3 = getContext();
            kotlin.jvm.internal.o.g(context3, "context");
            d05.z zVar2 = d05.z.f207384a;
            if (!(context3 instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            if (!((n2) zVar2.a((AppCompatActivity) context3).a(n2.class)).C3()) {
                ah0.v.V(new hg(this));
            }
        }
        Activity context4 = getContext();
        kotlin.jvm.internal.o.g(context4, "context");
        d05.z zVar3 = d05.z.f207384a;
        if (!(context4 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (((n2) zVar3.a((AppCompatActivity) context4).a(n2.class)).isSelf() && this.f116545z) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProfileTabUIC", "checkShopTab after showShopOpGuide!", null);
            this.f116545z = false;
            n4();
        }
        int intExtra2 = G;
        if (intExtra2 <= 0) {
            intExtra2 = getActivity().getIntent().getIntExtra("key_enter_profile_tab", 0);
        }
        if (intExtra2 == 4) {
            int i16 = 0;
            for (Object obj : M3()) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                if (((FinderHomeTabFragment) obj) instanceof FinderProfileDraftFragment) {
                    FinderTabUIC.h4(this, i16, false, 2, null);
                }
                i16 = i17;
            }
        }
        G = 0;
    }

    public final void p4() {
        int intExtra = getIntent().getIntExtra("key_enter_profile_type", 0);
        String strT4 = t4();
        String str = this.C;
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        rg0.j1.d().g(new g32.n6(0, intExtra, strT4, str, null, 0, ((jz) d05.z.f207384a.a(activity).a(jz.class)).J3()));
    }

    public final void q4() {
        int intExtra = getIntent().getIntExtra("key_enter_profile_type", 0);
        String strT4 = t4();
        String str = this.C;
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        rg0.j1.d().g(new g32.o6(0, intExtra, strT4, str, null, 0, ((jz) d05.z.f207384a.a(activity).a(jz.class)).J3()));
    }

    public final FinderHomeTabFragment r4(Class clazz) {
        Object next;
        kotlin.jvm.internal.o.g(clazz, "clazz");
        Iterator it = M3().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (kotlin.jvm.internal.o.b(((FinderHomeTabFragment) next).getClass(), clazz)) {
                break;
            }
        }
        return (FinderHomeTabFragment) next;
    }

    public final String s4(int i16) {
        switch (i16) {
            case 1:
                return getContext().getResources().getString(R.string.ey7);
            case 2:
                return getContext().getResources().getString(R.string.f3r);
            case 3:
                return getContext().getResources().getString(R.string.ezg);
            case 4:
                return getContext().getResources().getString(R.string.ez4);
            case 5:
                return getContext().getResources().getString(R.string.f0g);
            case 6:
                return getContext().getResources().getString(R.string.f0h);
            case 7:
                return getContext().getResources().getString(R.string.f0d);
            case 8:
            case 11:
            default:
                return "";
            case 9:
                return getContext().getResources().getString(R.string.eyu);
            case 10:
                return getContext().getResources().getString(R.string.f06);
            case 12:
                return getContext().getResources().getString(R.string.f03);
            case 13:
                return getContext().getResources().getString(R.string.eyr);
            case 14:
                return getContext().getResources().getString(R.string.lq0);
            case 15:
                return getContext().getResources().getString(R.string.mr5);
            case 16:
                return getContext().getResources().getString(R.string.npa);
        }
    }

    public final String t4() {
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (context instanceof AppCompatActivity) {
            return ((n2) zVar.a((AppCompatActivity) context).a(n2.class)).getUsername();
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    public final boolean u4() {
        jr0 jr0Var;
        LinkedList list;
        eo2 eo2Var;
        if (((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).isTeenMode()) {
            return false;
        }
        a20 a20Var = a20.f118939a;
        boolean z16 = ((Number) ((o32.g) ((oh5.n) a20.Z6).getValue()).p()).intValue() == 1;
        Object obj = null;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProfileTabUIC", "isEmojiEnabled: " + z16, null);
        if (z16) {
            this.A = -1272779573;
        }
        b32.s1 s1VarB = b32.h.f11556a.b(t4());
        if (s1VarB != null && (jr0Var = s1VarB.field_bindInfoList) != null && (list = jr0Var.getList(0)) != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((ir0) next).getInteger(0) == 5) {
                    obj = next;
                    break;
                }
            }
            ir0 ir0Var = (ir0) obj;
            if (ir0Var != null && (eo2Var = (eo2) ir0Var.getCustom(5)) != null) {
                this.A = eo2Var.getInteger(0);
                return true;
            }
        }
        return z16;
    }

    public final void v4(boolean z16) {
        ag agVar;
        TextView textView;
        TextView textView2;
        this.f116541v = z16;
        int color = z16 ? getContext().getResources().getColor(R.color.BW_0_Alpha_0_9_Night_Mode) : getContext().getResources().getColor(R.color.a0c);
        int color2 = z16 ? getContext().getResources().getColor(R.color.BW_0_Alpha_0_5_Night_Mode) : getContext().getResources().getColor(R.color.jj);
        TabLayout tabLayout = this.f125649g;
        if (tabLayout != null) {
            tabLayout.t(color, color2);
        }
        TabLayout tabLayout2 = this.f125649g;
        if (tabLayout2 != null) {
            tabLayout2.setSelectedTabIndicatorColor(color);
        }
        for (androidx.lifecycle.m1 m1Var : M3()) {
            if (m1Var instanceof sf) {
                ((sf) m1Var).h(z16);
            }
        }
        Iterator it = T3().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            po2.i iVar = (po2.i) it.next();
            agVar = iVar instanceof ag ? (ag) iVar : null;
            if (agVar != null && (textView2 = agVar.f329215j) != null) {
                textView2.setTextColor(color2);
            }
        }
        TabLayout tabLayout3 = this.f125649g;
        if (tabLayout3 != null) {
            Object objY = ph5.n0.Y(T3(), tabLayout3.getSelectedTabPosition());
            agVar = objY instanceof ag ? (ag) objY : null;
            if (agVar == null || (textView = agVar.f329215j) == null) {
                return;
            }
            textView.setTextColor(color);
        }
    }

    public final void w4(int i16, FinderHomeTabFragment fragment) {
        kotlin.jvm.internal.o.g(fragment, "fragment");
        Iterator it = T3().iterator();
        int i17 = 0;
        while (true) {
            if (!it.hasNext()) {
                i17 = -1;
                break;
            }
            po2.i iVar = (po2.i) it.next();
            ag agVar = iVar instanceof ag ? (ag) iVar : null;
            if (agVar != null && agVar.f116601k == i16) {
                break;
            } else {
                i17++;
            }
        }
        if (i17 == -1 || M3().contains(fragment)) {
            return;
        }
        fragment.f121580p = i16;
        on2.b bVar = this.f125652m;
        if (bVar != null) {
            Iterator it5 = bVar.f321092m.iterator();
            int i18 = 0;
            while (true) {
                if (!it5.hasNext()) {
                    i18 = -1;
                    break;
                } else {
                    if (((FinderHomeTabFragment) it5.next()).f121580p == i16) {
                        break;
                    } else {
                        i18++;
                    }
                }
            }
            if (i18 != -1) {
                bVar.a(new on2.a(1, i18), fragment);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProfileTabUIC", "error no fragment", null);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderProfileTabUIC(Fragment fragment) throws Resources.NotFoundException {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f116542w = oh5.h.a(new jh(this));
        this.f116543x = oh5.h.a(new kh(this));
        String string = getContext().getResources().getString(R.string.f3r);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        this.B = string;
        StringBuilder sb6 = new StringBuilder("[Provider] username=");
        sb6.append(t4());
        sb6.append(" isSelf=");
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (context instanceof AppCompatActivity) {
            sb6.append(((n2) zVar.a((AppCompatActivity) context).a(n2.class)).isSelf());
            sb6.append(" isSelfFlag=");
            Activity context2 = getContext();
            kotlin.jvm.internal.o.g(context2, "context");
            if (context2 instanceof AppCompatActivity) {
                sb6.append(((n2) zVar.a((AppCompatActivity) context2).a(n2.class)).isSelfFlag());
                sb6.append(" isPrivateAccount=");
                b32.g gVar = b32.h.f11556a;
                sb6.append(j42.r.f(gVar.b(t4())));
                sb6.append(" profileContact=");
                sb6.append(gVar.b(t4()) != null);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProfileTabUIC", sb6.toString(), null);
                this.C = np2.c.e(getContext());
                this.D = new HashMap();
                this.E = "wx2bff878c51bab23b";
                this.F = "pages/index/index";
                return;
            }
            throw new IllegalStateException("Check failed.".toString());
        }
        throw new IllegalStateException("Check failed.".toString());
    }
}

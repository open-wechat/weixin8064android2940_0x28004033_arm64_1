package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.feed.ui.FinderProfileUI;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.plugin.finder.view.FinderFragmentChangeObserver;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class hl extends FinderFragmentChangeObserver {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f126573d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderHomeUIC f126574e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hl(AppCompatActivity appCompatActivity, FinderHomeUIC finderHomeUIC, ArrayList arrayList) {
        super((MMActivity) appCompatActivity, arrayList);
        this.f126573d = appCompatActivity;
        this.f126574e = finderHomeUIC;
        kotlin.jvm.internal.o.e(appCompatActivity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
    }

    @Override // com.tencent.mm.plugin.finder.view.r9
    public void f2(int i16, int i17, int i18, int i19) {
        Iterator it = this.f126574e.f125541n.iterator();
        while (it.hasNext()) {
            ((com.tencent.mm.plugin.finder.view.r9) it.next()).f2(i16, i17, i18, i19);
        }
    }

    @Override // com.tencent.mm.plugin.finder.view.r9
    public void i(int i16, int i17, int i18, int i19) {
        je0.b bVar = new je0.b();
        bVar.b(i16);
        bVar.b(i17);
        bVar.b(i18);
        bVar.b(i19);
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeUIC$fragmentChangeObserver$1", "com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeUIC$fragmentChangeObserver$com/tencent/mm/plugin/finder/view/FinderFragmentChangeObserver", "onFragmentChange", "(IIII)V", this, bVar.a());
        if (i16 != -1) {
            fk2.k1.e(fk2.k1.f230394a, true, false, 2, null);
        }
        FinderHomeUIC finderHomeUIC = this.f126574e;
        to2.l0 l0Var = finderHomeUIC.f125540m;
        l0Var.f366278m = i19;
        l0Var.f366279n = i19;
        finderHomeUIC.getClass();
        AppCompatActivity activity = this.f126573d;
        kotlin.jvm.internal.o.g(activity, "activity");
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(activity).a(fl.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        ((fl) c1VarA).X3(i17);
        Iterator it = finderHomeUIC.f125541n.iterator();
        while (it.hasNext()) {
            ((com.tencent.mm.plugin.finder.view.r9) it.next()).i(i16, i17, i18, i19);
        }
        if (finderHomeUIC.M3()) {
            AppCompatActivity activity2 = finderHomeUIC.getActivity();
            kotlin.jvm.internal.o.g(activity2, "activity");
            ((x90) d05.z.f207384a.a(activity2).a(x90.class)).C3();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeUIC$fragmentChangeObserver$1", "com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeUIC$fragmentChangeObserver$com/tencent/mm/plugin/finder/view/FinderFragmentChangeObserver", "onFragmentChange", "(IIII)V");
    }

    @Override // com.tencent.mm.plugin.finder.view.r9
    public void l(boolean z16, int i16, FinderHomeTabFragment fragment) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Boolean.valueOf(z16));
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(fragment);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeUIC$fragmentChangeObserver$1", "com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeUIC$fragmentChangeObserver$com/tencent/mm/plugin/finder/view/FinderFragmentChangeObserver", "onUserVisibleFragmentChange", "(ZILcom/tencent/mm/plugin/finder/ui/fragment/FinderHomeTabFragment;)V", this, array);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        if (z16) {
            AppCompatActivity appCompatActivity = this.f126573d;
            FinderProfileUI finderProfileUI = appCompatActivity instanceof FinderProfileUI ? (FinderProfileUI) appCompatActivity : null;
            boolean zT6 = finderProfileUI != null ? finderProfileUI.T6() : false;
            String name = fragment.getClass().getName();
            ((yc2.h0) ((pp2.qa) bv4.n0.c(pp2.qa.class))).getClass();
            String str = (String) yc2.h0.f433913i.H.get(name);
            if (!zT6 && str != null) {
                ux1.o.f376767j = fragment.getClass().getName();
            }
        }
        Iterator it = this.f126574e.f125541n.iterator();
        while (it.hasNext()) {
            ((com.tencent.mm.plugin.finder.view.r9) it.next()).l(z16, i16, fragment);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeUIC$fragmentChangeObserver$1", "com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeUIC$fragmentChangeObserver$com/tencent/mm/plugin/finder/view/FinderFragmentChangeObserver", "onUserVisibleFragmentChange", "(ZILcom/tencent/mm/plugin/finder/ui/fragment/FinderHomeTabFragment;)V");
    }

    @Override // com.tencent.mm.plugin.finder.view.FinderFragmentChangeObserver, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i16) {
        Iterator it = this.f126574e.f125541n.iterator();
        while (it.hasNext()) {
            ((com.tencent.mm.plugin.finder.view.r9) it.next()).onPageScrollStateChanged(i16);
        }
    }

    @Override // com.tencent.mm.plugin.finder.view.FinderFragmentChangeObserver, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i16, float f16, int i17) {
        Iterator it = this.f126574e.f125541n.iterator();
        while (it.hasNext()) {
            ((com.tencent.mm.plugin.finder.view.r9) it.next()).onPageScrolled(i16, f16, i17);
        }
    }
}

package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class jl extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderHomeUIC f126788d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jl(FinderHomeUIC finderHomeUIC) {
        super(0);
        this.f126788d = finderHomeUIC;
    }

    @Override // di5.a
    public Object invoke() {
        FinderHomeUIC finderHomeUIC = this.f126788d;
        boolean zIsFinishing = finderHomeUIC.getActivity().isFinishing();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.HomeUIC", "initOtherTabFragment: isActivityFinishing=" + zIsFinishing, null);
        if (!zIsFinishing) {
            FinderHomeTabFragment activeFragment = finderHomeUIC.getActiveFragment();
            androidx.viewpager.widget.a adapter = finderHomeUIC.I3().f429283b.getAdapter();
            on2.f fVar = adapter instanceof on2.f ? (on2.f) adapter : null;
            if (fVar != null) {
                ArrayList fragments = finderHomeUIC.getFragments();
                ArrayList arrayList = new ArrayList();
                for (Object obj : fragments) {
                    if (!kotlin.jvm.internal.o.b((FinderHomeTabFragment) obj, activeFragment)) {
                        arrayList.add(obj);
                    }
                }
                com.tencent.mm.sdk.platformtools.m2.j("FinderFragmentPagerAdapter", "setFragmentMaxLifeToResume: fragmentSize=" + arrayList.size(), null);
                if (!arrayList.isEmpty()) {
                    FragmentManager fragmentManager = fVar.f321101i;
                    if (fragmentManager.isStateSaved()) {
                        com.tencent.mm.sdk.platformtools.m2.s("FinderFragmentPagerAdapter", "setFragmentMaxLifeToResume: fragmentManager is save state", null);
                    } else {
                        try {
                            androidx.fragment.app.i2 i2VarBeginTransaction = fragmentManager.beginTransaction();
                            kotlin.jvm.internal.o.f(i2VarBeginTransaction, "beginTransaction(...)");
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                Fragment fragment = (Fragment) it.next();
                                StringBuilder sb6 = new StringBuilder();
                                sb6.append("setFragmentMaxLifeToResume: tabType=");
                                FinderHomeTabFragment finderHomeTabFragment = fragment instanceof FinderHomeTabFragment ? (FinderHomeTabFragment) fragment : null;
                                sb6.append(finderHomeTabFragment != null ? Integer.valueOf(finderHomeTabFragment.f121580p) : null);
                                sb6.append(", attachedFragmentManager=");
                                sb6.append(fragment.getFragmentManager());
                                sb6.append(", currentFragmentManager=");
                                sb6.append(fragmentManager);
                                com.tencent.mm.sdk.platformtools.m2.j("FinderFragmentPagerAdapter", sb6.toString(), null);
                                i2VarBeginTransaction.m(fragment, androidx.lifecycle.n.RESUMED);
                            }
                            i2VarBeginTransaction.d();
                        } catch (Throwable th6) {
                            com.tencent.mm.sdk.platformtools.m2.n("FinderFragmentPagerAdapter", th6, "setFragmentMaxLifeToResume: ", new Object[0]);
                            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                        }
                    }
                }
            }
        }
        return oh5.f0.f319900a;
    }
}

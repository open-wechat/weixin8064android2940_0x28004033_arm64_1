package com.tencent.mm.plugin.finder.ui.sample;

import androidx.lifecycle.c1;
import com.tencent.mm.plugin.finder.ui.sample.FinderSampleTabUI;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC;
import d05.z;
import kotlin.jvm.internal.o;
import po2.k;

/* loaded from: classes2.dex */
public final class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderSampleDynamicTabUI f122067d;

    public b(FinderSampleDynamicTabUI finderSampleDynamicTabUI) {
        this.f122067d = finderSampleDynamicTabUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderSampleDynamicTabUI activity = this.f122067d;
        o.g(activity, "activity");
        c1 c1VarA = z.f207384a.a(activity).a(vl2.a.class);
        o.f(c1VarA, "get(...)");
        k kVar = new k("B1");
        FinderSampleTabUI.FinderSampleTabFragment finderSampleTabFragment = new FinderSampleTabUI.FinderSampleTabFragment();
        finderSampleTabFragment.f121578n = 301;
        FinderTabUIC.E3((FinderTabUIC) c1VarA, kVar, finderSampleTabFragment, false, 4, null);
        o.g(activity, "activity");
        c1 c1VarA2 = z.f207384a.a(activity).a(vl2.a.class);
        o.f(c1VarA2, "get(...)");
        k kVar2 = new k("B2");
        FinderSampleTabUI.FinderSampleTabFragment finderSampleTabFragment2 = new FinderSampleTabUI.FinderSampleTabFragment();
        finderSampleTabFragment2.f121578n = 302;
        FinderTabUIC.E3((FinderTabUIC) c1VarA2, kVar2, finderSampleTabFragment2, false, 4, null);
        o.g(activity, "activity");
        c1 c1VarA3 = z.f207384a.a(activity).a(vl2.a.class);
        o.f(c1VarA3, "get(...)");
        k kVar3 = new k("B3");
        FinderSampleTabUI.FinderSampleTabFragment finderSampleTabFragment3 = new FinderSampleTabUI.FinderSampleTabFragment();
        finderSampleTabFragment3.f121578n = 303;
        FinderTabUIC.E3((FinderTabUIC) c1VarA3, kVar3, finderSampleTabFragment3, false, 4, null);
    }
}

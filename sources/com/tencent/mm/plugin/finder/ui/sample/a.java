package com.tencent.mm.plugin.finder.ui.sample;

import androidx.lifecycle.c1;
import com.tencent.mm.plugin.finder.ui.sample.FinderSampleTabUI;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC;
import d05.z;
import kotlin.jvm.internal.o;
import po2.k;

/* loaded from: classes2.dex */
public final class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderSampleDynamicTabUI f122066d;

    public a(FinderSampleDynamicTabUI finderSampleDynamicTabUI) {
        this.f122066d = finderSampleDynamicTabUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderSampleDynamicTabUI activity = this.f122066d;
        o.g(activity, "activity");
        c1 c1VarA = z.f207384a.a(activity).a(vl2.a.class);
        o.f(c1VarA, "get(...)");
        k kVar = new k("A1");
        FinderSampleTabUI.FinderSampleTabFragment finderSampleTabFragment = new FinderSampleTabUI.FinderSampleTabFragment();
        finderSampleTabFragment.f121578n = 201;
        FinderTabUIC.D3((FinderTabUIC) c1VarA, 1, kVar, finderSampleTabFragment, false, 8, null);
        o.g(activity, "activity");
        c1 c1VarA2 = z.f207384a.a(activity).a(vl2.a.class);
        o.f(c1VarA2, "get(...)");
        k kVar2 = new k("A2");
        FinderSampleTabUI.FinderSampleTabFragment finderSampleTabFragment2 = new FinderSampleTabUI.FinderSampleTabFragment();
        finderSampleTabFragment2.f121578n = 202;
        FinderTabUIC.D3((FinderTabUIC) c1VarA2, 2, kVar2, finderSampleTabFragment2, false, 8, null);
    }
}

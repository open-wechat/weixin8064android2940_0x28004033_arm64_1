package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes2.dex */
public final class ll implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderHomeUIC f127025d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f127026e;

    public ll(FinderHomeUIC finderHomeUIC, int i16) {
        this.f127025d = finderHomeUIC;
        this.f127026e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderHomeUIC finderHomeUIC = this.f127025d;
        AppCompatActivity activity = finderHomeUIC.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(activity).a(fl.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        int i16 = this.f127026e;
        ((fl) c1VarA).X3(finderHomeUIC.G3(i16));
        finderHomeUIC.f125542o.onPageSelected(finderHomeUIC.G3(i16));
        finderHomeUIC.B3();
    }
}

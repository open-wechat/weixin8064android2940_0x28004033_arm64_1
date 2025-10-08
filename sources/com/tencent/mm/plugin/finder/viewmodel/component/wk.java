package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes2.dex */
public final class wk implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fl f128204d;

    public wk(fl flVar) {
        this.f128204d = flVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AppCompatActivity activity = this.f128204d.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        int iC3 = ((FinderHomeUIC) d05.z.f207384a.a(activity).a(FinderHomeUIC.class)).C3();
        fl flVar = this.f128204d;
        if (flVar.D || iC3 == 3) {
            fl.a4(flVar, false, null, false, 6, null);
        } else {
            flVar.E = true;
        }
    }
}

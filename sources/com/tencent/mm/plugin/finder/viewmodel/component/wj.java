package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes2.dex */
public final class wj implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fl f128203d;

    public wj(fl flVar) {
        this.f128203d = flVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AppCompatActivity activity = this.f128203d.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((FinderHomeUIC) d05.z.f207384a.a(activity).a(FinderHomeUIC.class)).getActiveFragment().X();
    }
}

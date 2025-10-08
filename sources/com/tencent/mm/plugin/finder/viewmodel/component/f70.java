package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes2.dex */
public final class f70 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderTabUIC f126314d;

    public f70(FinderTabUIC finderTabUIC) {
        this.f126314d = finderTabUIC;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderTabUIC finderTabUIC = this.f126314d;
        finderTabUIC.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderTabUIC", "onActionbarClick", null);
        po2.i iVarP3 = finderTabUIC.P3(finderTabUIC.O3());
        if (iVarP3 != null) {
            finderTabUIC.S3();
            AppCompatActivity context = finderTabUIC.getActivity();
            kotlin.jvm.internal.o.g(context, "context");
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderTabViewAction", "onTabClick : " + iVarP3.f329203a, null);
        }
    }
}

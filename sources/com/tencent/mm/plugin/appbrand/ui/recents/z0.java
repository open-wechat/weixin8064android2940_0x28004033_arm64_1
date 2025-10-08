package com.tencent.mm.plugin.appbrand.ui.recents;

import com.tencent.mm.R;
import tw4.u7;

/* loaded from: classes8.dex */
public class z0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f84948d;

    public z0(a1 a1Var) {
        this.f84948d = a1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        a1 a1Var = this.f84948d;
        if (a1Var.f84797g.f84825p.getContext() == null) {
            return;
        }
        u7.h(a1Var.f84797g.f84825p.getContext(), a1Var.f84797g.f84825p.getContext().getResources().getString(R.string.f46303s0));
    }
}

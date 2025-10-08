package com.tencent.mm.plugin.appbrand.ui.recents;

import com.tencent.mm.R;

/* loaded from: classes8.dex */
public class x0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f84942d;

    public x0(a1 a1Var) {
        this.f84942d = a1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        a1 a1Var = this.f84942d;
        if (a1Var.f84797g.f84825p.getActivity() == null) {
            return;
        }
        tw4.e1.D(a1Var.f84797g.f84825p.getActivity(), a1Var.f84797g.f84825p.getResources().getString(R.string.f46076ky, Integer.valueOf(a1Var.f84797g.f84825p.f84771h)), "", a1Var.f84797g.f84825p.getResources().getString(R.string.f46478x1), false, null);
    }
}

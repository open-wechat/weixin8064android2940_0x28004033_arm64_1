package com.tencent.mm.plugin.appbrand.ui.recents;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public class g0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o1 f84853d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppBrandLauncherRecentsList f84854e;

    public g0(AppBrandLauncherRecentsList appBrandLauncherRecentsList, o1 o1Var) {
        this.f84854e = appBrandLauncherRecentsList;
        this.f84853d = o1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (!x8.L0(this.f84854e.f84788z)) {
            int size = this.f84854e.f84788z.size();
            this.f84854e.f84788z.clear();
            this.f84854e.f84787y.notifyItemRangeRemoved(0, size);
        }
        this.f84854e.f84788z.addAll(this.f84853d);
        this.f84854e.f84787y.notifyItemRangeInserted(0, this.f84853d.size());
        synchronized (this.f84854e.R) {
            this.f84854e.R.notifyAll();
        }
    }
}

package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;

/* loaded from: classes.dex */
public final class ii0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ni0 f107009d;

    public ii0(ni0 ni0Var) {
        this.f107009d = ni0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f107009d.f107571p;
        if (view == null || view.getVisibility() != 0) {
            return;
        }
        view.animate().alpha(0.0f).withEndAction(new hi0(view)).start();
    }
}

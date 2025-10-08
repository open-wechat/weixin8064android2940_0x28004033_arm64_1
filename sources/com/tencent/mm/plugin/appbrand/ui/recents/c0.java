package com.tencent.mm.plugin.appbrand.ui.recents;

import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes8.dex */
public class c0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.recyclerview.widget.c0 f84814d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d0 f84815e;

    public c0(d0 d0Var, androidx.recyclerview.widget.c0 c0Var) {
        this.f84815e = d0Var;
        this.f84814d = c0Var;
    }

    @Override // java.lang.Runnable
    public void run() throws SecurityException, IllegalArgumentException {
        d0 d0Var = this.f84815e;
        o1 o1Var = d0Var.f84834f.f84788z;
        o1 o1Var2 = d0Var.f84833e;
        synchronized (o1Var) {
            o1Var.h(o1Var2.f84905d, o1Var2.f84906e);
        }
        x3.m(-8);
        this.f84814d.b(this.f84815e.f84834f.f84787y);
        AppBrandLauncherRecentsList.X(this.f84815e.f84834f);
    }
}

package com.tencent.mm.plugin.webview.ui.tools.widget;

/* loaded from: classes6.dex */
public final class z3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n4 f177460d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Runnable f177461e;

    public z3(n4 n4Var, Runnable runnable) {
        this.f177460d = n4Var;
        this.f177461e = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f177460d.h();
        Runnable runnable = this.f177461e;
        if (runnable != null) {
            runnable.run();
        }
    }
}

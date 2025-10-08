package com.tencent.mm.plugin.appbrand.widget.input;

import com.tencent.mm.pointers.PBool;

/* loaded from: classes12.dex */
public class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PBool f86430d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Runnable f86431e;

    public v(p0 p0Var, PBool pBool, Runnable runnable) {
        this.f86430d = pBool;
        this.f86431e = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f86430d.value) {
            return;
        }
        this.f86431e.run();
    }
}

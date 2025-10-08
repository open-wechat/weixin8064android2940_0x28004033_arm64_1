package com.tencent.mm.plugin.appbrand.page;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public class g4 implements q4 {

    /* renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f81578d = new AtomicBoolean(false);

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Runnable f81579e;

    public g4(g3 g3Var, Runnable runnable) {
        this.f81579e = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f81578d.getAndSet(true)) {
            return;
        }
        this.f81579e.run();
    }
}

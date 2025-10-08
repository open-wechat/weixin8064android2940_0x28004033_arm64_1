package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public final class s2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f89058d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sj1.a0 f89059e;

    public s2(long j16, sj1.a0 a0Var) {
        this.f89058d = j16;
        this.f89059e = a0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        x2.f89098b.put(Long.valueOf(this.f89058d), new WeakReference(this.f89059e));
    }
}

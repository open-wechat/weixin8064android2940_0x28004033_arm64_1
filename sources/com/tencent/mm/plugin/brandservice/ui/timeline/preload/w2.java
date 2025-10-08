package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

/* loaded from: classes6.dex */
public final class w2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f89092d;

    public w2(long j16) {
        this.f89092d = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        x2.f89098b.remove(Long.valueOf(this.f89092d));
    }
}

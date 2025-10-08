package com.tencent.mm.plugin.appbrand.media.record;

/* loaded from: classes15.dex */
public class w implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f80908d;

    public w(a0 a0Var) {
        this.f80908d = a0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f80908d.f80845c) {
            this.f80908d.a();
        }
    }
}

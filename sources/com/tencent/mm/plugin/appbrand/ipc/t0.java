package com.tencent.mm.plugin.appbrand.ipc;

/* loaded from: classes8.dex */
public class t0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ androidx.lifecycle.y f74024d;

    /* renamed from: e */
    public final /* synthetic */ ResultReceiverFixLeak$ResultReceiverLifecycleWrapper f74025e;

    public t0(ResultReceiverFixLeak$ResultReceiverLifecycleWrapper resultReceiverFixLeak$ResultReceiverLifecycleWrapper, androidx.lifecycle.y yVar) {
        this.f74025e = resultReceiverFixLeak$ResultReceiverLifecycleWrapper;
        this.f74024d = yVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f74024d.getLifecycle().a(this.f74025e);
    }
}

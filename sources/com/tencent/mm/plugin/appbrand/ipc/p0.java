package com.tencent.mm.plugin.appbrand.ipc;

import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;

/* loaded from: classes13.dex */
public class p0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MainProcessTask f74018d;

    public p0(MainProcessTask.a aVar, MainProcessTask mainProcessTask) {
        this.f74018d = mainProcessTask;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f74018d.w();
    }
}

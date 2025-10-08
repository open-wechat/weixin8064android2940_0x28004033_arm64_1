package com.tencent.mm.plugin.appbrand.report.quality;

/* loaded from: classes8.dex */
public class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ QualitySessionRuntime f83086d;

    public d(QualitySessionRuntime qualitySessionRuntime) {
        this.f83086d = qualitySessionRuntime;
    }

    @Override // java.lang.Runnable
    public void run() {
        fd.a0 a0Var = (fd.a0) je.g.a("MemoryInspector.getMemoryMB", new fd.z(fd.b0.INST));
        this.f83086d.f83060x = a0Var == null ? 0 : a0Var.f227805a;
    }
}

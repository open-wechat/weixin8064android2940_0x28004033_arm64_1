package com.tencent.matrix.lifecycle;

/* loaded from: classes11.dex */
public final class u implements j {
    @Override // com.tencent.matrix.lifecycle.k
    public void off() {
        vi.j.c(f0.f34108c.a(), "ForegroundServiceLifecycleOwner: OFF", new Object[0]);
    }

    @Override // com.tencent.matrix.lifecycle.k
    public void on() {
        vi.j.c(f0.f34108c.a(), "ForegroundServiceLifecycleOwner: ON", new Object[0]);
    }

    @Override // com.tencent.matrix.lifecycle.j
    public boolean serial() {
        return true;
    }
}

package com.tencent.matrix.lifecycle;

/* loaded from: classes11.dex */
public final class a0 implements j {
    @Override // com.tencent.matrix.lifecycle.k
    public void off() {
        vi.j.c(f0.f34108c.a(), "ON_PROCESS_EXIT_DEEP_BACKGROUND", new Object[0]);
    }

    @Override // com.tencent.matrix.lifecycle.k
    public void on() {
        vi.j.c(f0.f34108c.a(), "ON_PROCESS_ENTER_DEEP_BACKGROUND", new Object[0]);
    }

    @Override // com.tencent.matrix.lifecycle.j
    public boolean serial() {
        return true;
    }
}

package com.tencent.matrix.lifecycle;

/* loaded from: classes11.dex */
public final class b0 implements j {
    @Override // com.tencent.matrix.lifecycle.k
    public void off() {
        vi.j.c(f0.f34108c.a(), "ON_APP_UI_EXIT_FOREGROUND scene: " + com.tencent.matrix.lifecycle.supervisor.d0.f34247k.a(), new Object[0]);
    }

    @Override // com.tencent.matrix.lifecycle.k
    public void on() {
        vi.j.c(f0.f34108c.a(), "ON_APP_UI_ENTER_FOREGROUND scene: " + com.tencent.matrix.lifecycle.supervisor.d0.f34247k.a(), new Object[0]);
    }

    @Override // com.tencent.matrix.lifecycle.j
    public boolean serial() {
        return true;
    }
}

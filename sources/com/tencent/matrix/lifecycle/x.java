package com.tencent.matrix.lifecycle;

/* loaded from: classes11.dex */
public final class x implements j {
    @Override // com.tencent.matrix.lifecycle.k
    public void off() {
        String strA = f0.f34108c.a();
        StringBuilder sb6 = new StringBuilder("ON_PROCESS_UI_STOPPED scene: ");
        String str = com.tencent.matrix.lifecycle.owners.f0.f34132a;
        sb6.append(com.tencent.matrix.lifecycle.owners.f0.f34148q);
        vi.j.c(strA, sb6.toString(), new Object[0]);
    }

    @Override // com.tencent.matrix.lifecycle.k
    public void on() {
        String strA = f0.f34108c.a();
        StringBuilder sb6 = new StringBuilder("ON_PROCESS_UI_STARTED scene: ");
        String str = com.tencent.matrix.lifecycle.owners.f0.f34132a;
        sb6.append(com.tencent.matrix.lifecycle.owners.f0.f34148q);
        vi.j.c(strA, sb6.toString(), new Object[0]);
    }

    @Override // com.tencent.matrix.lifecycle.j
    public boolean serial() {
        return true;
    }
}

package com.tencent.matrix.lifecycle;

/* loaded from: classes10.dex */
public final class b1 implements k, j {

    /* renamed from: d */
    public final /* synthetic */ StatefulOwnerKt$shadow$1 f34101d;

    public b1(StatefulOwnerKt$shadow$1 statefulOwnerKt$shadow$1) {
        this.f34101d = statefulOwnerKt$shadow$1;
    }

    @Override // com.tencent.matrix.lifecycle.k
    public void off() {
        this.f34101d.turnOff();
    }

    @Override // com.tencent.matrix.lifecycle.k
    public void on() {
        this.f34101d.turnOn();
    }

    @Override // com.tencent.matrix.lifecycle.j
    public boolean serial() {
        return this.f34101d.$serial;
    }
}

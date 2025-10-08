package com.tencent.matrix.lifecycle;

/* loaded from: classes10.dex */
public final class a1 implements k, j {

    /* renamed from: d */
    public final k f34100d;

    public a1(StatefulOwnerKt$reverse$1 statefulOwnerKt$reverse$1, k origin) {
        kotlin.jvm.internal.o.g(origin, "origin");
        this.f34100d = origin;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a1)) {
            return false;
        }
        return kotlin.jvm.internal.o.b(this.f34100d, ((a1) obj).f34100d);
    }

    public int hashCode() {
        return this.f34100d.hashCode();
    }

    @Override // com.tencent.matrix.lifecycle.k
    public void off() {
        this.f34100d.on();
    }

    @Override // com.tencent.matrix.lifecycle.k
    public void on() {
        this.f34100d.off();
    }

    @Override // com.tencent.matrix.lifecycle.j
    public boolean serial() {
        k kVar = this.f34100d;
        if (kVar instanceof j) {
            return ((j) kVar).serial();
        }
        return false;
    }

    public String toString() {
        return this.f34100d.toString();
    }
}

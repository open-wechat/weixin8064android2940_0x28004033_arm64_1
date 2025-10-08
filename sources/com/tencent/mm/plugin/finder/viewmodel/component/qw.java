package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes5.dex */
public final class qw {

    /* renamed from: a, reason: collision with root package name */
    public t21.h f127536a;

    public qw(t21.h hVar) {
        this.f127536a = hVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof qw) && kotlin.jvm.internal.o.b(this.f127536a, ((qw) obj).f127536a);
    }

    public int hashCode() {
        t21.h hVar = this.f127536a;
        if (hVar == null) {
            return 0;
        }
        return hVar.hashCode();
    }

    public String toString() {
        return "DeviceInfo(device=" + this.f127536a + ')';
    }
}

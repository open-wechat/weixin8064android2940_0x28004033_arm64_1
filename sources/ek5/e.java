package ek5;

import kk5.o0;
import kk5.z0;
import kotlin.jvm.internal.o;

/* loaded from: classes14.dex */
public class e implements g, h {

    /* renamed from: a, reason: collision with root package name */
    public final ti5.g f221962a;

    public e(ti5.g classDescriptor, e eVar) {
        o.g(classDescriptor, "classDescriptor");
        this.f221962a = classDescriptor;
    }

    public boolean equals(Object obj) {
        e eVar = obj instanceof e ? (e) obj : null;
        return o.b(this.f221962a, eVar != null ? eVar.f221962a : null);
    }

    @Override // ek5.g
    public o0 getType() {
        z0 z0VarK = this.f221962a.k();
        o.f(z0VarK, "getDefaultType(...)");
        return z0VarK;
    }

    public int hashCode() {
        return this.f221962a.hashCode();
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("Class{");
        z0 z0VarK = this.f221962a.k();
        o.f(z0VarK, "getDefaultType(...)");
        sb6.append(z0VarK);
        sb6.append('}');
        return sb6.toString();
    }
}

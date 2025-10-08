package qe0;

import androidx.lifecycle.f1;

/* loaded from: classes3.dex */
public final class a0 implements f1 {

    /* renamed from: a, reason: collision with root package name */
    public final androidx.lifecycle.y f335830a;

    public a0(androidx.lifecycle.y owner) {
        kotlin.jvm.internal.o.g(owner, "owner");
        this.f335830a = owner;
    }

    @Override // androidx.lifecycle.f1
    public androidx.lifecycle.c1 a(Class modelClass) {
        kotlin.jvm.internal.o.g(modelClass, "modelClass");
        if (modelClass.isAssignableFrom(u0.class)) {
            return new u0(this.f335830a);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}

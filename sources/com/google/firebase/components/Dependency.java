package com.google.firebase.components;

/* loaded from: classes11.dex */
public final class Dependency {

    /* renamed from: a, reason: collision with root package name */
    public final Class f26280a;

    public Dependency(Class cls, int i16, int i17) {
        if (cls == null) {
            throw new NullPointerException("Null dependency interface.");
        }
        this.f26280a = cls;
    }

    public static Dependency required(Class<?> cls) {
        return new Dependency(cls, 1, 0);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Dependency) {
            return this.f26280a == ((Dependency) obj).f26280a;
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f26280a.hashCode() ^ 1000003) * 1000003) ^ 1) * 1000003) ^ 0;
    }

    public final String toString() {
        return "Dependency{interface=" + this.f26280a + ", required=true, direct=true}";
    }
}

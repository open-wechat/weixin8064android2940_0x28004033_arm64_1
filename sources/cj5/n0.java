package cj5;

import java.util.Map;

/* loaded from: classes14.dex */
public final class n0 {

    /* renamed from: a, reason: collision with root package name */
    public final w0 f24317a;

    /* renamed from: b, reason: collision with root package name */
    public final w0 f24318b;

    /* renamed from: c, reason: collision with root package name */
    public final Map f24319c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f24320d;

    public n0(w0 globalLevel, w0 w0Var, Map userDefinedLevelForSpecificAnnotation, int i16, kotlin.jvm.internal.i iVar) {
        w0Var = (i16 & 2) != 0 ? null : w0Var;
        userDefinedLevelForSpecificAnnotation = (i16 & 4) != 0 ? ph5.q0.f327432d : userDefinedLevelForSpecificAnnotation;
        kotlin.jvm.internal.o.g(globalLevel, "globalLevel");
        kotlin.jvm.internal.o.g(userDefinedLevelForSpecificAnnotation, "userDefinedLevelForSpecificAnnotation");
        this.f24317a = globalLevel;
        this.f24318b = w0Var;
        this.f24319c = userDefinedLevelForSpecificAnnotation;
        oh5.h.a(new m0(this));
        w0 w0Var2 = w0.f24369e;
        this.f24320d = globalLevel == w0Var2 && w0Var == w0Var2 && userDefinedLevelForSpecificAnnotation.isEmpty();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n0)) {
            return false;
        }
        n0 n0Var = (n0) obj;
        return this.f24317a == n0Var.f24317a && this.f24318b == n0Var.f24318b && kotlin.jvm.internal.o.b(this.f24319c, n0Var.f24319c);
    }

    public int hashCode() {
        int iHashCode = this.f24317a.hashCode() * 31;
        w0 w0Var = this.f24318b;
        return ((iHashCode + (w0Var == null ? 0 : w0Var.hashCode())) * 31) + this.f24319c.hashCode();
    }

    public String toString() {
        return "Jsr305Settings(globalLevel=" + this.f24317a + ", migrationLevel=" + this.f24318b + ", userDefinedLevelForSpecificAnnotation=" + this.f24319c + ')';
    }
}

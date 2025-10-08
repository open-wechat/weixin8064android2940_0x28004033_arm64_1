package com.tencent.mm.plugin.appbrand.jsapi.media;

/* loaded from: classes5.dex */
public final class z7 implements q1 {

    /* renamed from: a, reason: collision with root package name */
    public final long f77323a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f77324b;

    /* renamed from: c, reason: collision with root package name */
    public final p1 f77325c;

    public z7(long j16, boolean z16, p1 p1Var) {
        this.f77323a = j16;
        this.f77324b = z16;
        this.f77325c = p1Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.media.q1
    public boolean a() {
        return this.f77324b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z7)) {
            return false;
        }
        z7 z7Var = (z7) obj;
        return this.f77323a == z7Var.f77323a && this.f77324b == z7Var.f77324b && kotlin.jvm.internal.o.b(this.f77325c, z7Var.f77325c);
    }

    public int hashCode() {
        int iHashCode = ((Long.hashCode(this.f77323a) * 31) + Boolean.hashCode(this.f77324b)) * 31;
        p1 p1Var = this.f77325c;
        return iHashCode + (p1Var == null ? 0 : p1Var.hashCode());
    }

    public String toString() {
        return "Session(sessionId=" + this.f77323a + ", gainFocus=" + this.f77324b + ", onAudioFocusChange=" + this.f77325c + ')';
    }
}

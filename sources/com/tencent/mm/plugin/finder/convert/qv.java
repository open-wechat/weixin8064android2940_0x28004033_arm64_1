package com.tencent.mm.plugin.finder.convert;

/* loaded from: classes2.dex */
public final class qv {

    /* renamed from: a, reason: collision with root package name */
    public final rv f98702a;

    /* renamed from: b, reason: collision with root package name */
    public final String f98703b;

    /* renamed from: c, reason: collision with root package name */
    public final int f98704c;

    /* renamed from: d, reason: collision with root package name */
    public final int f98705d;

    /* renamed from: e, reason: collision with root package name */
    public final int f98706e;

    /* renamed from: f, reason: collision with root package name */
    public final sf2.n6 f98707f;

    public qv(rv type, String content, int i16, int i17, int i18, sf2.n6 n6Var) {
        kotlin.jvm.internal.o.g(type, "type");
        kotlin.jvm.internal.o.g(content, "content");
        this.f98702a = type;
        this.f98703b = content;
        this.f98704c = i16;
        this.f98705d = i17;
        this.f98706e = i18;
        this.f98707f = n6Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qv)) {
            return false;
        }
        qv qvVar = (qv) obj;
        return this.f98702a == qvVar.f98702a && kotlin.jvm.internal.o.b(this.f98703b, qvVar.f98703b) && this.f98704c == qvVar.f98704c && this.f98705d == qvVar.f98705d && this.f98706e == qvVar.f98706e && kotlin.jvm.internal.o.b(this.f98707f, qvVar.f98707f);
    }

    public int hashCode() {
        int iHashCode = ((((((((this.f98702a.hashCode() * 31) + this.f98703b.hashCode()) * 31) + Integer.hashCode(this.f98704c)) * 31) + Integer.hashCode(this.f98705d)) * 31) + Integer.hashCode(this.f98706e)) * 31;
        sf2.n6 n6Var = this.f98707f;
        return iHashCode + (n6Var == null ? 0 : n6Var.hashCode());
    }

    public String toString() {
        return "ElementData(type=" + this.f98702a + ", content=" + this.f98703b + ", color=" + this.f98704c + ", width=" + this.f98705d + ", availableWidth=" + this.f98706e + ", modModel=" + this.f98707f + ')';
    }
}

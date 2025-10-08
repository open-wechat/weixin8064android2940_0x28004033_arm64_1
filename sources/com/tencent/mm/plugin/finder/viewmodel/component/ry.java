package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes5.dex */
public final class ry {

    /* renamed from: a, reason: collision with root package name */
    public final String f127706a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f127707b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f127708c;

    /* renamed from: d, reason: collision with root package name */
    public final String f127709d;

    public ry(String str, boolean z16, boolean z17, String face_verify_url) {
        kotlin.jvm.internal.o.g(face_verify_url, "face_verify_url");
        this.f127706a = str;
        this.f127707b = z16;
        this.f127708c = z17;
        this.f127709d = face_verify_url;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ry)) {
            return false;
        }
        ry ryVar = (ry) obj;
        return kotlin.jvm.internal.o.b(this.f127706a, ryVar.f127706a) && this.f127707b == ryVar.f127707b && this.f127708c == ryVar.f127708c && kotlin.jvm.internal.o.b(this.f127709d, ryVar.f127709d);
    }

    public int hashCode() {
        String str = this.f127706a;
        return ((((((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.f127707b)) * 31) + Boolean.hashCode(this.f127708c)) * 31) + this.f127709d.hashCode();
    }

    public String toString() {
        return "{isSuccess=" + this.f127707b + " need_face_verify=" + this.f127708c + " face_verify_url=" + this.f127709d + " username=" + this.f127706a + '}';
    }
}

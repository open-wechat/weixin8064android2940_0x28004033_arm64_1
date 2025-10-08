package jq0;

/* loaded from: classes6.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final ao0.r f282056a;

    /* renamed from: b, reason: collision with root package name */
    public final float f282057b;

    public h(ao0.r flag, float f16) {
        kotlin.jvm.internal.o.g(flag, "flag");
        this.f282056a = flag;
        this.f282057b = f16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return kotlin.jvm.internal.o.b(this.f282056a, hVar.f282056a) && Float.compare(this.f282057b, hVar.f282057b) == 0;
    }

    public int hashCode() {
        return (this.f282056a.hashCode() * 31) + Float.hashCode(this.f282057b);
    }

    public String toString() {
        return "SnapFlag(flag=" + this.f282056a + ", snapValue=" + this.f282057b + ')';
    }
}

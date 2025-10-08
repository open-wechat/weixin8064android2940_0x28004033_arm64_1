package qe0;

/* loaded from: classes3.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final h f335863a;

    /* renamed from: b, reason: collision with root package name */
    public final int f335864b;

    /* renamed from: c, reason: collision with root package name */
    public final int f335865c;

    public e(h doodleType, int i16, int i17) {
        kotlin.jvm.internal.o.g(doodleType, "doodleType");
        this.f335863a = doodleType;
        this.f335864b = i16;
        this.f335865c = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f335863a == eVar.f335863a && this.f335864b == eVar.f335864b && this.f335865c == eVar.f335865c;
    }

    public int hashCode() {
        return (((this.f335863a.hashCode() * 31) + Integer.hashCode(this.f335864b)) * 31) + Integer.hashCode(this.f335865c);
    }

    public String toString() {
        return "DoodleBean(doodleType=" + this.f335863a + ", color=" + this.f335864b + ", index=" + this.f335865c + ')';
    }

    public /* synthetic */ e(h hVar, int i16, int i17, int i18, kotlin.jvm.internal.i iVar) {
        this(hVar, (i18 & 2) != 0 ? 0 : i16, (i18 & 4) != 0 ? 0 : i17);
    }
}

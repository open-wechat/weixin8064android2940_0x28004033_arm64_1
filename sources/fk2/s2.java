package fk2;

/* loaded from: classes2.dex */
public final class s2 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f230620a;

    /* renamed from: b, reason: collision with root package name */
    public sf2.j5 f230621b;

    /* renamed from: c, reason: collision with root package name */
    public int f230622c;

    public s2(boolean z16, sf2.j5 j5Var, int i16, int i17, kotlin.jvm.internal.i iVar) {
        z16 = (i17 & 1) != 0 ? false : z16;
        j5Var = (i17 & 2) != 0 ? null : j5Var;
        i16 = (i17 & 4) != 0 ? 0 : i16;
        this.f230620a = z16;
        this.f230621b = j5Var;
        this.f230622c = i16;
    }

    public final void a(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RefreshReporter", "tab_" + i16 + " refreshCount from " + this.f230622c + " to " + (this.f230622c + 1), null);
        this.f230622c = this.f230622c + 1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s2)) {
            return false;
        }
        s2 s2Var = (s2) obj;
        return this.f230620a == s2Var.f230620a && kotlin.jvm.internal.o.b(this.f230621b, s2Var.f230621b) && this.f230622c == s2Var.f230622c;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.f230620a) * 31;
        sf2.j5 j5Var = this.f230621b;
        return ((iHashCode + (j5Var == null ? 0 : j5Var.hashCode())) * 31) + Integer.hashCode(this.f230622c);
    }

    public String toString() {
        return "ReportInfo(doubleTouchEventHappen=" + this.f230620a + ", doubleTouchFeed=" + this.f230621b + ", refreshCount=" + this.f230622c + ')';
    }
}

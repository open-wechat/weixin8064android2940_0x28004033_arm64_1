package sf2;

/* loaded from: classes2.dex */
public final class q4 {

    /* renamed from: a, reason: collision with root package name */
    public o4 f355534a;

    /* renamed from: b, reason: collision with root package name */
    public long f355535b;

    /* renamed from: c, reason: collision with root package name */
    public r4 f355536c;

    /* renamed from: d, reason: collision with root package name */
    public int f355537d;

    /* renamed from: e, reason: collision with root package name */
    public long f355538e;

    /* renamed from: f, reason: collision with root package name */
    public vi2.u f355539f;

    public q4(o4 showState, long j16, r4 postState, int i16, long j17, vi2.u source, int i17, kotlin.jvm.internal.i iVar) {
        showState = (i17 & 1) != 0 ? o4.f355505e : showState;
        j16 = (i17 & 2) != 0 ? 0L : j16;
        postState = (i17 & 4) != 0 ? r4.f355565d : postState;
        i16 = (i17 & 8) != 0 ? 0 : i16;
        j17 = (i17 & 16) != 0 ? 0L : j17;
        source = (i17 & 32) != 0 ? vi2.u.f382392e : source;
        kotlin.jvm.internal.o.g(showState, "showState");
        kotlin.jvm.internal.o.g(postState, "postState");
        kotlin.jvm.internal.o.g(source, "source");
        this.f355534a = showState;
        this.f355535b = j16;
        this.f355536c = postState;
        this.f355537d = i16;
        this.f355538e = j17;
        this.f355539f = source;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q4)) {
            return false;
        }
        q4 q4Var = (q4) obj;
        return this.f355534a == q4Var.f355534a && this.f355535b == q4Var.f355535b && this.f355536c == q4Var.f355536c && this.f355537d == q4Var.f355537d && this.f355538e == q4Var.f355538e && this.f355539f == q4Var.f355539f;
    }

    public int hashCode() {
        return (((((((((this.f355534a.hashCode() * 31) + Long.hashCode(this.f355535b)) * 31) + this.f355536c.hashCode()) * 31) + Integer.hashCode(this.f355537d)) * 31) + Long.hashCode(this.f355538e)) * 31) + this.f355539f.hashCode();
    }

    public String toString() {
        return "showState:" + this.f355534a + " localId:" + this.f355535b + " postState:" + this.f355536c + " progress:" + this.f355537d;
    }
}

package y62;

/* loaded from: classes3.dex */
public final class wc {

    /* renamed from: a, reason: collision with root package name */
    public String f432060a;

    /* renamed from: b, reason: collision with root package name */
    public int f432061b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f432062c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f432063d;

    public wc(String id6, int i16, boolean z16, boolean z17) {
        kotlin.jvm.internal.o.g(id6, "id");
        this.f432060a = id6;
        this.f432061b = i16;
        this.f432062c = z16;
        this.f432063d = z17;
    }

    public final void a(String id6, qb2.id idVar) {
        kotlin.jvm.internal.o.g(id6, "id");
        this.f432060a = id6;
        this.f432061b = idVar != null ? idVar.q() : 0;
        this.f432062c = idVar != null ? idVar.n() : false;
        this.f432063d = idVar != null ? idVar.f() : false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wc)) {
            return false;
        }
        wc wcVar = (wc) obj;
        return kotlin.jvm.internal.o.b(this.f432060a, wcVar.f432060a) && this.f432061b == wcVar.f432061b && this.f432062c == wcVar.f432062c && this.f432063d == wcVar.f432063d;
    }

    public int hashCode() {
        return (((((this.f432060a.hashCode() * 31) + Integer.hashCode(this.f432061b)) * 31) + Boolean.hashCode(this.f432062c)) * 31) + Boolean.hashCode(this.f432063d);
    }

    public String toString() {
        return "SubLikeMsg(id=" + this.f432060a + ", likeCount=" + this.f432061b + ", selfLike=" + this.f432062c + ", selfOp=" + this.f432063d + ')';
    }
}

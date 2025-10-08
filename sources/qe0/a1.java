package qe0;

/* loaded from: classes3.dex */
public final class a1 extends n {

    /* renamed from: b, reason: collision with root package name */
    public final l f335831b;

    /* renamed from: c, reason: collision with root package name */
    public p f335832c;

    /* renamed from: d, reason: collision with root package name */
    public final String f335833d;

    /* renamed from: e, reason: collision with root package name */
    public final int f335834e;

    /* renamed from: f, reason: collision with root package name */
    public final int f335835f;

    /* renamed from: g, reason: collision with root package name */
    public final String f335836g;

    /* renamed from: h, reason: collision with root package name */
    public gf0.f f335837h;

    /* renamed from: i, reason: collision with root package name */
    public String f335838i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(l editType, p handleType, String str, int i16, int i17, String font, gf0.f fVar, String str2) {
        super(editType, handleType, str2, fVar);
        kotlin.jvm.internal.o.g(editType, "editType");
        kotlin.jvm.internal.o.g(handleType, "handleType");
        kotlin.jvm.internal.o.g(font, "font");
        this.f335831b = editType;
        this.f335832c = handleType;
        this.f335833d = str;
        this.f335834e = i16;
        this.f335835f = i17;
        this.f335836g = font;
        this.f335837h = fVar;
        this.f335838i = str2;
    }

    @Override // qe0.n
    public gf0.f a() {
        return this.f335837h;
    }

    @Override // qe0.n
    public p b() {
        return this.f335832c;
    }

    @Override // qe0.n
    public String c() {
        return this.f335838i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a1)) {
            return false;
        }
        a1 a1Var = (a1) obj;
        return this.f335831b == a1Var.f335831b && this.f335832c == a1Var.f335832c && kotlin.jvm.internal.o.b(this.f335833d, a1Var.f335833d) && this.f335834e == a1Var.f335834e && this.f335835f == a1Var.f335835f && kotlin.jvm.internal.o.b(this.f335836g, a1Var.f335836g) && kotlin.jvm.internal.o.b(this.f335837h, a1Var.f335837h) && kotlin.jvm.internal.o.b(this.f335838i, a1Var.f335838i);
    }

    public int hashCode() {
        int iHashCode = ((this.f335831b.hashCode() * 31) + this.f335832c.hashCode()) * 31;
        String str = this.f335833d;
        int iHashCode2 = (((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.f335834e)) * 31) + Integer.hashCode(this.f335835f)) * 31) + this.f335836g.hashCode()) * 31;
        gf0.f fVar = this.f335837h;
        int iHashCode3 = (iHashCode2 + (fVar == null ? 0 : fVar.hashCode())) * 31;
        String str2 = this.f335838i;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "TextEditData(editType=" + this.f335831b + ", handleType=" + this.f335832c + ", text=" + this.f335833d + ", color=" + this.f335834e + ", bgColor=" + this.f335835f + ", font=" + this.f335836g + ", emojiItem=" + this.f335837h + ", lastEditId=" + this.f335838i + ')';
    }
}

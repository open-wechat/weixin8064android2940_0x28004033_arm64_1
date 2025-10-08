package f73;

/* loaded from: classes14.dex */
public final class o0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f226468a;

    /* renamed from: b, reason: collision with root package name */
    public final int f226469b;

    /* renamed from: c, reason: collision with root package name */
    public final int f226470c;

    /* renamed from: d, reason: collision with root package name */
    public int f226471d;

    /* renamed from: e, reason: collision with root package name */
    public String f226472e;

    /* renamed from: f, reason: collision with root package name */
    public String f226473f;

    /* renamed from: g, reason: collision with root package name */
    public final String f226474g;

    public o0(String contextId, int i16, int i17, int i18, String description, String specFormat, String mediaId) {
        kotlin.jvm.internal.o.g(contextId, "contextId");
        kotlin.jvm.internal.o.g(description, "description");
        kotlin.jvm.internal.o.g(specFormat, "specFormat");
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        this.f226468a = contextId;
        this.f226469b = i16;
        this.f226470c = i17;
        this.f226471d = i18;
        this.f226472e = description;
        this.f226473f = specFormat;
        this.f226474g = mediaId;
    }

    public final void a(String str) {
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.f226472e = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o0)) {
            return false;
        }
        o0 o0Var = (o0) obj;
        return kotlin.jvm.internal.o.b(this.f226468a, o0Var.f226468a) && this.f226469b == o0Var.f226469b && this.f226470c == o0Var.f226470c && this.f226471d == o0Var.f226471d && kotlin.jvm.internal.o.b(this.f226472e, o0Var.f226472e) && kotlin.jvm.internal.o.b(this.f226473f, o0Var.f226473f) && kotlin.jvm.internal.o.b(this.f226474g, o0Var.f226474g);
    }

    public int hashCode() {
        return (((((((((((this.f226468a.hashCode() * 31) + Integer.hashCode(this.f226469b)) * 31) + Integer.hashCode(this.f226470c)) * 31) + Integer.hashCode(this.f226471d)) * 31) + this.f226472e.hashCode()) * 31) + this.f226473f.hashCode()) * 31) + this.f226474g.hashCode();
    }

    public String toString() {
        return this.f226471d + '.' + j42.w.k(this.f226472e, 0, 0, 3, null) + '.' + this.f226473f;
    }
}

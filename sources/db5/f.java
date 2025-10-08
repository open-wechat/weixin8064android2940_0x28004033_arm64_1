package db5;

/* loaded from: classes14.dex */
public final class f {

    /* renamed from: e, reason: collision with root package name */
    public static final f f209858e = new f(0.0f, 0.0f, 0.0f, 0.0f);

    /* renamed from: a, reason: collision with root package name */
    public final float f209859a;

    /* renamed from: b, reason: collision with root package name */
    public final float f209860b;

    /* renamed from: c, reason: collision with root package name */
    public final float f209861c;

    /* renamed from: d, reason: collision with root package name */
    public final float f209862d;

    public f(float f16, float f17, float f18, float f19) {
        this.f209859a = f16;
        this.f209860b = f17;
        this.f209861c = f18;
        this.f209862d = f19;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Float.compare(this.f209859a, fVar.f209859a) == 0 && Float.compare(this.f209860b, fVar.f209860b) == 0 && Float.compare(this.f209861c, fVar.f209861c) == 0 && Float.compare(this.f209862d, fVar.f209862d) == 0;
    }

    public int hashCode() {
        return (((((Float.hashCode(this.f209859a) * 31) + Float.hashCode(this.f209860b)) * 31) + Float.hashCode(this.f209861c)) * 31) + Float.hashCode(this.f209862d);
    }

    public String toString() {
        return "ContainerWhitespace(left=" + this.f209859a + ", top=" + this.f209860b + ", right=" + this.f209861c + ", bottom=" + this.f209862d + ')';
    }
}

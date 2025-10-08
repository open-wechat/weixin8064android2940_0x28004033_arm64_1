package qb2;

/* loaded from: classes3.dex */
public final class qa {

    /* renamed from: a, reason: collision with root package name */
    public int f334825a;

    /* renamed from: b, reason: collision with root package name */
    public int f334826b;

    /* renamed from: c, reason: collision with root package name */
    public int f334827c;

    /* renamed from: d, reason: collision with root package name */
    public int f334828d;

    public qa(int i16, int i17, int i18, int i19) {
        this.f334825a = i16;
        this.f334826b = i17;
        this.f334827c = i18;
        this.f334828d = i19;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qa)) {
            return false;
        }
        qa qaVar = (qa) obj;
        return this.f334825a == qaVar.f334825a && this.f334826b == qaVar.f334826b && this.f334827c == qaVar.f334827c && this.f334828d == qaVar.f334828d;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.f334825a) * 31) + Integer.hashCode(this.f334826b)) * 31) + Integer.hashCode(this.f334827c)) * 31) + Integer.hashCode(this.f334828d);
    }

    public String toString() {
        return "VideoQuality(encResEnum=" + this.f334825a + ", capFps=" + this.f334826b + ", encBR=" + this.f334827c + ", encBRMin=" + this.f334828d + ')';
    }
}

package ix4;

/* loaded from: classes14.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public float f274985a;

    /* renamed from: b, reason: collision with root package name */
    public float f274986b;

    /* renamed from: c, reason: collision with root package name */
    public float f274987c;

    /* renamed from: d, reason: collision with root package name */
    public long f274988d;

    public c(float f16, float f17, float f18, long j16) {
        this.f274985a = f16;
        this.f274986b = f17;
        this.f274987c = f18;
        this.f274988d = j16;
    }

    public static c a(c cVar, float f16, float f17, float f18, long j16, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            f16 = cVar.f274985a;
        }
        if ((i16 & 2) != 0) {
            f17 = cVar.f274986b;
        }
        float f19 = f17;
        if ((i16 & 4) != 0) {
            f18 = cVar.f274987c;
        }
        float f26 = f18;
        if ((i16 & 8) != 0) {
            j16 = cVar.f274988d;
        }
        cVar.getClass();
        return new c(f16, f19, f26, j16);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Float.compare(this.f274985a, cVar.f274985a) == 0 && Float.compare(this.f274986b, cVar.f274986b) == 0 && Float.compare(this.f274987c, cVar.f274987c) == 0 && this.f274988d == cVar.f274988d;
    }

    public int hashCode() {
        return (((((Float.hashCode(this.f274985a) * 31) + Float.hashCode(this.f274986b)) * 31) + Float.hashCode(this.f274987c)) * 31) + Long.hashCode(this.f274988d);
    }

    public String toString() {
        return "FpsInfo(fps=" + this.f274985a + ", refresh=" + this.f274986b + ", sensitivity=" + this.f274987c + ", animTime=" + this.f274988d + ')';
    }

    public /* synthetic */ c(float f16, float f17, float f18, long j16, int i16, kotlin.jvm.internal.i iVar) {
        this((i16 & 1) != 0 ? 0.0f : f16, (i16 & 2) != 0 ? 0.0f : f17, (i16 & 4) == 0 ? f18 : 0.0f, (i16 & 8) != 0 ? 0L : j16);
    }
}

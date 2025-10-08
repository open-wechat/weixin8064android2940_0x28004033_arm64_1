package s64;

/* loaded from: classes12.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final int f352266a;

    /* renamed from: b, reason: collision with root package name */
    public final int f352267b;

    /* renamed from: c, reason: collision with root package name */
    public final int f352268c;

    /* renamed from: d, reason: collision with root package name */
    public final int f352269d;

    /* renamed from: e, reason: collision with root package name */
    public final long f352270e;

    /* renamed from: f, reason: collision with root package name */
    public final String f352271f;

    /* renamed from: g, reason: collision with root package name */
    public final int f352272g;

    public b(int i16, int i17, int i18, int i19, long j16, String desc, int i26) {
        kotlin.jvm.internal.o.g(desc, "desc");
        this.f352266a = i16;
        this.f352267b = i17;
        this.f352268c = i18;
        this.f352269d = i19;
        this.f352270e = j16;
        this.f352271f = desc;
        this.f352272g = i26;
    }

    public static b a(b bVar, int i16, int i17, int i18, int i19, long j16, String str, int i26, int i27, Object obj) {
        int i28 = (i27 & 1) != 0 ? bVar.f352266a : i16;
        int i29 = (i27 & 2) != 0 ? bVar.f352267b : i17;
        int i36 = (i27 & 4) != 0 ? bVar.f352268c : i18;
        int i37 = (i27 & 8) != 0 ? bVar.f352269d : i19;
        long j17 = (i27 & 16) != 0 ? bVar.f352270e : j16;
        String desc = (i27 & 32) != 0 ? bVar.f352271f : str;
        int i38 = (i27 & 64) != 0 ? bVar.f352272g : i26;
        bVar.getClass();
        kotlin.jvm.internal.o.g(desc, "desc");
        return new b(i28, i29, i36, i37, j17, desc, i38);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f352266a == bVar.f352266a && this.f352267b == bVar.f352267b && this.f352268c == bVar.f352268c && this.f352269d == bVar.f352269d && this.f352270e == bVar.f352270e && kotlin.jvm.internal.o.b(this.f352271f, bVar.f352271f) && this.f352272g == bVar.f352272g;
    }

    public int hashCode() {
        return (((((((((((Integer.hashCode(this.f352266a) * 31) + Integer.hashCode(this.f352267b)) * 31) + Integer.hashCode(this.f352268c)) * 31) + Integer.hashCode(this.f352269d)) * 31) + Long.hashCode(this.f352270e)) * 31) + this.f352271f.hashCode()) * 31) + Integer.hashCode(this.f352272g);
    }

    public String toString() {
        return "CdnTaskContext(actionType=" + this.f352266a + ", downloadType=" + this.f352267b + ", commentScene=" + this.f352268c + ", downloadStrategy=" + this.f352269d + ", durationMs=" + this.f352270e + ", desc=" + this.f352271f + ", preloadStage=" + this.f352272g + ')';
    }

    public /* synthetic */ b(int i16, int i17, int i18, int i19, long j16, String str, int i26, int i27, kotlin.jvm.internal.i iVar) {
        this(i16, i17, i18, i19, (i27 & 16) != 0 ? 0L : j16, (i27 & 32) != 0 ? "" : str, (i27 & 64) != 0 ? 0 : i26);
    }

    public b() {
        this(-1, -1, -1, -1, -1L, "", 0, 64, null);
    }
}

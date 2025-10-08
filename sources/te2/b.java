package te2;

/* loaded from: classes6.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public String f363865a;

    /* renamed from: b, reason: collision with root package name */
    public final String f363866b;

    /* renamed from: c, reason: collision with root package name */
    public final int f363867c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f363868d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f363869e;

    /* renamed from: f, reason: collision with root package name */
    public final int f363870f;

    /* renamed from: g, reason: collision with root package name */
    public int f363871g;

    /* renamed from: h, reason: collision with root package name */
    public final String f363872h;

    public b(String title, String desc, int i16, boolean z16, boolean z17, int i17, int i18, String unableDesc) {
        kotlin.jvm.internal.o.g(title, "title");
        kotlin.jvm.internal.o.g(desc, "desc");
        kotlin.jvm.internal.o.g(unableDesc, "unableDesc");
        this.f363865a = title;
        this.f363866b = desc;
        this.f363867c = i16;
        this.f363868d = z16;
        this.f363869e = z17;
        this.f363870f = i17;
        this.f363871g = i18;
        this.f363872h = unableDesc;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return kotlin.jvm.internal.o.b(this.f363865a, bVar.f363865a) && kotlin.jvm.internal.o.b(this.f363866b, bVar.f363866b) && this.f363867c == bVar.f363867c && this.f363868d == bVar.f363868d && this.f363869e == bVar.f363869e && this.f363870f == bVar.f363870f && this.f363871g == bVar.f363871g && kotlin.jvm.internal.o.b(this.f363872h, bVar.f363872h);
    }

    public int hashCode() {
        return (((((((((((((this.f363865a.hashCode() * 31) + this.f363866b.hashCode()) * 31) + Integer.hashCode(this.f363867c)) * 31) + Boolean.hashCode(this.f363868d)) * 31) + Boolean.hashCode(this.f363869e)) * 31) + Integer.hashCode(this.f363870f)) * 31) + Integer.hashCode(this.f363871g)) * 31) + this.f363872h.hashCode();
    }

    public String toString() {
        return "title:" + this.f363865a + "-:desc:" + this.f363866b + "-type:" + this.f363867c + "-state:" + this.f363868d + "-choose:" + this.f363869e + "-timeLimit:" + this.f363870f;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public b(String str, String str2, int i16, boolean z16, boolean z17, int i17, int i18, String str3, int i19, kotlin.jvm.internal.i iVar) {
        int i26;
        String str4 = (i19 & 1) != 0 ? "" : str;
        String str5 = (i19 & 2) != 0 ? "" : str2;
        int i27 = (i19 & 4) != 0 ? 0 : i16;
        boolean z18 = (i19 & 8) != 0 ? false : z16;
        boolean z19 = (i19 & 16) == 0 ? z17 : false;
        if ((i19 & 32) != 0) {
            e.f363896r.getClass();
            i26 = e.f363897s;
        } else {
            i26 = i17;
        }
        this(str4, str5, i27, z18, z19, i26, (i19 & 64) != 0 ? 180 : i18, (i19 & 128) == 0 ? str3 : "");
    }
}

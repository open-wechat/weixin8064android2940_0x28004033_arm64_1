package tt;

/* loaded from: classes7.dex */
public final class d0 {

    /* renamed from: a, reason: collision with root package name */
    public final long f366880a;

    /* renamed from: b, reason: collision with root package name */
    public final h0 f366881b;

    /* renamed from: c, reason: collision with root package name */
    public final f0 f366882c;

    /* renamed from: d, reason: collision with root package name */
    public final String f366883d;

    /* renamed from: e, reason: collision with root package name */
    public int f366884e;

    /* renamed from: f, reason: collision with root package name */
    public String f366885f;

    /* renamed from: g, reason: collision with root package name */
    public final long f366886g;

    public d0(long j16, h0 taskType, f0 status, String display, int i16, String progressHint, long j17) {
        kotlin.jvm.internal.o.g(taskType, "taskType");
        kotlin.jvm.internal.o.g(status, "status");
        kotlin.jvm.internal.o.g(display, "display");
        kotlin.jvm.internal.o.g(progressHint, "progressHint");
        this.f366880a = j16;
        this.f366881b = taskType;
        this.f366882c = status;
        this.f366883d = display;
        this.f366884e = i16;
        this.f366885f = progressHint;
        this.f366886g = j17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return this.f366880a == d0Var.f366880a && this.f366881b == d0Var.f366881b && this.f366882c == d0Var.f366882c && kotlin.jvm.internal.o.b(this.f366883d, d0Var.f366883d) && this.f366884e == d0Var.f366884e && kotlin.jvm.internal.o.b(this.f366885f, d0Var.f366885f) && this.f366886g == d0Var.f366886g;
    }

    public int hashCode() {
        return (((((((((((Long.hashCode(this.f366880a) * 31) + this.f366881b.hashCode()) * 31) + this.f366882c.hashCode()) * 31) + this.f366883d.hashCode()) * 31) + Integer.hashCode(this.f366884e)) * 31) + this.f366885f.hashCode()) * 31) + Long.hashCode(this.f366886g);
    }

    public String toString() {
        return "RoamSettingsDisplayInfo(pkgId=" + this.f366880a + ", taskType=" + this.f366881b + ", status=" + this.f366882c + ", display=" + this.f366883d + ", progress=" + this.f366884e + ", progressHint=" + this.f366885f + ", msgTime=" + this.f366886g + ')';
    }
}

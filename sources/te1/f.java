package te1;

/* loaded from: classes13.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final String f363802a;

    /* renamed from: b, reason: collision with root package name */
    public final String f363803b;

    /* renamed from: c, reason: collision with root package name */
    public final String f363804c;

    /* renamed from: d, reason: collision with root package name */
    public final String f363805d;

    /* renamed from: e, reason: collision with root package name */
    public final int f363806e;

    /* renamed from: f, reason: collision with root package name */
    public final long f363807f;

    /* renamed from: g, reason: collision with root package name */
    public final String f363808g;

    /* renamed from: h, reason: collision with root package name */
    public final String f363809h;

    /* renamed from: i, reason: collision with root package name */
    public final int f363810i;

    /* renamed from: j, reason: collision with root package name */
    public final long f363811j;

    /* renamed from: k, reason: collision with root package name */
    public final int f363812k;

    public f(String AppId, String roomId, String enterPath, String enterPathAutoAccept, int i16, long j16, String name, String roomType, int i17, long j17, int i18) {
        kotlin.jvm.internal.o.g(AppId, "AppId");
        kotlin.jvm.internal.o.g(roomId, "roomId");
        kotlin.jvm.internal.o.g(enterPath, "enterPath");
        kotlin.jvm.internal.o.g(enterPathAutoAccept, "enterPathAutoAccept");
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(roomType, "roomType");
        this.f363802a = AppId;
        this.f363803b = roomId;
        this.f363804c = enterPath;
        this.f363805d = enterPathAutoAccept;
        this.f363806e = i16;
        this.f363807f = j16;
        this.f363808g = name;
        this.f363809h = roomType;
        this.f363810i = i17;
        this.f363811j = j17;
        this.f363812k = i18;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return kotlin.jvm.internal.o.b(this.f363802a, fVar.f363802a) && kotlin.jvm.internal.o.b(this.f363803b, fVar.f363803b) && kotlin.jvm.internal.o.b(this.f363804c, fVar.f363804c) && kotlin.jvm.internal.o.b(this.f363805d, fVar.f363805d) && this.f363806e == fVar.f363806e && this.f363807f == fVar.f363807f && kotlin.jvm.internal.o.b(this.f363808g, fVar.f363808g) && kotlin.jvm.internal.o.b(this.f363809h, fVar.f363809h) && this.f363810i == fVar.f363810i && this.f363811j == fVar.f363811j && this.f363812k == fVar.f363812k;
    }

    public int hashCode() {
        return (((((((((((((((((((this.f363802a.hashCode() * 31) + this.f363803b.hashCode()) * 31) + this.f363804c.hashCode()) * 31) + this.f363805d.hashCode()) * 31) + Integer.hashCode(this.f363806e)) * 31) + Long.hashCode(this.f363807f)) * 31) + this.f363808g.hashCode()) * 31) + this.f363809h.hashCode()) * 31) + Integer.hashCode(this.f363810i)) * 31) + Long.hashCode(this.f363811j)) * 31) + Integer.hashCode(this.f363812k);
    }

    public String toString() {
        return "EnterWxaVoipCallingTask(AppId=" + this.f363802a + ", roomId=" + this.f363803b + ", enterPath=" + this.f363804c + ", enterPathAutoAccept=" + this.f363805d + ", versionType=" + this.f363806e + ", callingInstanceId=" + this.f363807f + ", name=" + this.f363808g + ", roomType=" + this.f363809h + ", expireTime=" + this.f363810i + ", msgId=" + this.f363811j + ", createTime=" + this.f363812k + ')';
    }
}

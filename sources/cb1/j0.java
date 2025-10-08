package cb1;

/* loaded from: classes8.dex */
public final class j0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f21565a;

    /* renamed from: b, reason: collision with root package name */
    public int f21566b;

    /* renamed from: c, reason: collision with root package name */
    public final int f21567c;

    /* renamed from: d, reason: collision with root package name */
    public final long f21568d;

    /* renamed from: e, reason: collision with root package name */
    public final int f21569e;

    /* renamed from: f, reason: collision with root package name */
    public long f21570f;

    /* renamed from: g, reason: collision with root package name */
    public final Object f21571g;

    /* renamed from: h, reason: collision with root package name */
    public int f21572h;

    /* renamed from: i, reason: collision with root package name */
    public final long f21573i;

    /* renamed from: j, reason: collision with root package name */
    public di5.a f21574j;

    public j0(int i16, int i17, int i18, long j16, int i19, long j17, Object obj, int i26, long j18, di5.a aVar, int i27, kotlin.jvm.internal.i iVar) {
        int i28;
        int i29 = (i27 & 1) != 0 ? 0 : i16;
        int i36 = (i27 & 2) != 0 ? Integer.MIN_VALUE : i17;
        int i37 = (i27 & 4) != 0 ? 0 : i18;
        long j19 = (i27 & 8) != 0 ? 0L : j16;
        if ((i27 & 16) != 0) {
            z0 z0Var = z0.f21722e;
            i28 = 1;
        } else {
            i28 = i19;
        }
        long j26 = (i27 & 32) != 0 ? 0L : j17;
        Object obj2 = (i27 & 64) != 0 ? null : obj;
        int i38 = (i27 & 128) == 0 ? i26 : 0;
        long j27 = (i27 & 256) == 0 ? j18 : 0L;
        di5.a aVar2 = (i27 & 512) == 0 ? aVar : null;
        this.f21565a = i29;
        this.f21566b = i36;
        this.f21567c = i37;
        this.f21568d = j19;
        this.f21569e = i28;
        this.f21570f = j26;
        this.f21571g = obj2;
        this.f21572h = i38;
        this.f21573i = j27;
        this.f21574j = aVar2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j0)) {
            return false;
        }
        j0 j0Var = (j0) obj;
        return this.f21565a == j0Var.f21565a && this.f21566b == j0Var.f21566b && this.f21567c == j0Var.f21567c && this.f21568d == j0Var.f21568d && this.f21569e == j0Var.f21569e && this.f21570f == j0Var.f21570f && kotlin.jvm.internal.o.b(this.f21571g, j0Var.f21571g) && this.f21572h == j0Var.f21572h && this.f21573i == j0Var.f21573i && kotlin.jvm.internal.o.b(this.f21574j, j0Var.f21574j);
    }

    public int hashCode() {
        int iHashCode = ((((((((((Integer.hashCode(this.f21565a) * 31) + Integer.hashCode(this.f21566b)) * 31) + Integer.hashCode(this.f21567c)) * 31) + Long.hashCode(this.f21568d)) * 31) + Integer.hashCode(this.f21569e)) * 31) + Long.hashCode(this.f21570f)) * 31;
        Object obj = this.f21571g;
        int iHashCode2 = (((((iHashCode + (obj == null ? 0 : obj.hashCode())) * 31) + Integer.hashCode(this.f21572h)) * 31) + Long.hashCode(this.f21573i)) * 31;
        di5.a aVar = this.f21574j;
        return iHashCode2 + (aVar != null ? aVar.hashCode() : 0);
    }

    public String toString() {
        return "CapsuleAnimatorEvent(eventType=" + this.f21565a + ", targetState=" + this.f21566b + ", priority=" + this.f21567c + ", pendingTime=" + this.f21568d + ", type=" + this.f21569e + ", enqueueTime=" + this.f21570f + ", data=" + this.f21571g + ", dispatchState=" + this.f21572h + ", showTime=" + this.f21573i + ", onFirstExecute=" + this.f21574j + ')';
    }
}

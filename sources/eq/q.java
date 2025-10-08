package eq;

/* loaded from: classes4.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final long f223066a;

    /* renamed from: b, reason: collision with root package name */
    public final int f223067b;

    /* renamed from: c, reason: collision with root package name */
    public final int f223068c;

    /* renamed from: d, reason: collision with root package name */
    public String f223069d;

    public q(long j16, int i16, int i17, String preloadSessionId, int i18, kotlin.jvm.internal.i iVar) {
        j16 = (i18 & 1) != 0 ? 0L : j16;
        i16 = (i18 & 2) != 0 ? 0 : i16;
        i17 = (i18 & 4) != 0 ? 0 : i17;
        preloadSessionId = (i18 & 8) != 0 ? "-1" : preloadSessionId;
        kotlin.jvm.internal.o.g(preloadSessionId, "preloadSessionId");
        this.f223066a = j16;
        this.f223067b = i16;
        this.f223068c = i17;
        this.f223069d = preloadSessionId;
    }
}

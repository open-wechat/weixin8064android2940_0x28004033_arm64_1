package vl1;

/* loaded from: classes10.dex */
public final class g0 {

    /* renamed from: a, reason: collision with root package name */
    public String f384234a;

    /* renamed from: b, reason: collision with root package name */
    public long f384235b;

    /* renamed from: c, reason: collision with root package name */
    public long f384236c;

    public g0(String username, long j16, long j17, int i16, kotlin.jvm.internal.i iVar) {
        username = (i16 & 1) != 0 ? "" : username;
        j16 = (i16 & 2) != 0 ? 0L : j16;
        j17 = (i16 & 4) != 0 ? 0L : j17;
        kotlin.jvm.internal.o.g(username, "username");
        this.f384234a = username;
        this.f384235b = j16;
        this.f384236c = j17;
    }
}

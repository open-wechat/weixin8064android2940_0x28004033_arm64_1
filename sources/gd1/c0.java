package gd1;

/* loaded from: classes14.dex */
public final class c0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f237534a;

    /* renamed from: b, reason: collision with root package name */
    public long f237535b;

    /* renamed from: c, reason: collision with root package name */
    public long f237536c;

    public c0(String srcUrl, String downloadId, long j16, long j17, int i16, kotlin.jvm.internal.i iVar) {
        j16 = (i16 & 4) != 0 ? 0L : j16;
        j17 = (i16 & 8) != 0 ? -1L : j17;
        kotlin.jvm.internal.o.g(srcUrl, "srcUrl");
        kotlin.jvm.internal.o.g(downloadId, "downloadId");
        this.f237534a = srcUrl;
        this.f237535b = j16;
        this.f237536c = j17;
    }
}

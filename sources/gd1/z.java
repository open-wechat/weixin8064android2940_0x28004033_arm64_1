package gd1;

/* loaded from: classes14.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public long f237593a;

    /* renamed from: b, reason: collision with root package name */
    public long f237594b;

    public z(String srcUrl, String downloadId, String cachePath, long j16, long j17, int i16, kotlin.jvm.internal.i iVar) {
        j16 = (i16 & 8) != 0 ? 0L : j16;
        j17 = (i16 & 16) != 0 ? 0L : j17;
        kotlin.jvm.internal.o.g(srcUrl, "srcUrl");
        kotlin.jvm.internal.o.g(downloadId, "downloadId");
        kotlin.jvm.internal.o.g(cachePath, "cachePath");
        this.f237593a = j16;
        this.f237594b = j17;
    }
}

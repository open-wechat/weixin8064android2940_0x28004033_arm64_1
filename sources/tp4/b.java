package tp4;

import java.io.IOException;

/* loaded from: classes.dex */
public final class b extends IOException {

    /* renamed from: d, reason: collision with root package name */
    public final long f366500d;

    /* renamed from: e, reason: collision with root package name */
    public final long f366501e;

    public b(long j16, long j17) {
        super(String.format("contentLength: %d, requestRange:%d", Long.valueOf(j16), Long.valueOf(j17)));
        this.f366500d = j16;
        this.f366501e = j17;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "FileSizeOutOfRangeException{contentLength=" + this.f366500d + ", requestRange=" + this.f366501e + '}';
    }
}

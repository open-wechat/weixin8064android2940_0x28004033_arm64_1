package nu0;

import java.io.Serializable;

/* loaded from: classes14.dex */
public class e implements Serializable {

    /* renamed from: d, reason: collision with root package name */
    public final long f314705d;

    /* renamed from: e, reason: collision with root package name */
    public final long f314706e;

    /* renamed from: f, reason: collision with root package name */
    public final int f314707f;

    /* renamed from: g, reason: collision with root package name */
    public final long f314708g;

    public e(long j16, long j17, int i16, long j18) {
        this.f314705d = 0L;
        this.f314706e = 0L;
        this.f314707f = 0;
        this.f314705d = j16;
        this.f314706e = j17;
        this.f314707f = i16;
        this.f314708g = j18;
    }

    public String toString() {
        return String.format("serverTime:%s,time:%s,type:%s,recvTime:%s", b.c(this.f314705d), b.c(this.f314706e), Integer.valueOf(this.f314707f), Long.valueOf(this.f314708g));
    }
}

package go3;

/* loaded from: classes13.dex */
public abstract class b1 {

    /* renamed from: a, reason: collision with root package name */
    public Boolean f254836a;

    /* renamed from: b, reason: collision with root package name */
    public long f254837b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f254838c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f254839d;

    /* renamed from: e, reason: collision with root package name */
    public long f254840e;

    /* renamed from: f, reason: collision with root package name */
    public long f254841f;

    /* renamed from: g, reason: collision with root package name */
    public long f254842g;

    public b1(Boolean bool, long j16, int i16, kotlin.jvm.internal.i iVar) {
        bool = (i16 & 1) != 0 ? null : bool;
        j16 = (i16 & 2) != 0 ? -1L : j16;
        this.f254836a = bool;
        this.f254837b = j16;
        this.f254840e = -1L;
        this.f254841f = -1L;
        this.f254842g = -1L;
    }

    public String toString() {
        return "taskCalled: " + this.f254836a + ", cost: " + this.f254837b + ", threadScheduleCost: " + this.f254840e + ", startCallTimestamp: " + this.f254841f + ", taskFinishTimestamp: " + this.f254842g + ", hasException: " + this.f254838c + ", updated: " + this.f254839d;
    }
}

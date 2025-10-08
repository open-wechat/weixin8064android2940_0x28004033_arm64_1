package og;

/* loaded from: classes8.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public Object f319437a;

    /* renamed from: c, reason: collision with root package name */
    public long f319439c;

    /* renamed from: d, reason: collision with root package name */
    public long f319440d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f319441e;

    /* renamed from: b, reason: collision with root package name */
    public final Object f319438b = new Object();

    /* renamed from: f, reason: collision with root package name */
    public final Runnable f319442f = new e(this);

    public f(long j16, Object obj, boolean z16) {
        this.f319441e = false;
        this.f319437a = obj;
        this.f319441e = z16;
    }

    public abstract Object a();

    public void b(Object obj) {
        hg.i.b("MicroMsg.SDK.SyncTask", "setResultFinish ", new Object[0]);
        this.f319437a = obj;
        synchronized (this.f319438b) {
            hg.i.b("MicroMsg.SDK.SyncTask", "setResultFinish synchronized", new Object[0]);
            this.f319438b.notify();
        }
    }
}

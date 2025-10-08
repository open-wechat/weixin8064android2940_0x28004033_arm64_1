package k83;

/* loaded from: classes13.dex */
public final class v3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d4 f287656d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f287657e;

    public v3(d4 d4Var, boolean z16) {
        this.f287656d = d4Var;
        this.f287657e = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((rd5.t0) rd5.t0.f344539d).B(new u3(this.f287656d, this.f287657e));
    }
}

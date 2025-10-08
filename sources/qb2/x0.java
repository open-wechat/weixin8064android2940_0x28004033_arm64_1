package qb2;

/* loaded from: classes.dex */
public final class x0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.x0 f335091d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f335092e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e4 f335093f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.s f335094g;

    public x0(kotlinx.coroutines.x0 x0Var, boolean z16, e4 e4Var, di5.s sVar) {
        this.f335091d = x0Var;
        this.f335092e = z16;
        this.f335093f = e4Var;
        this.f335094g = sVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kotlinx.coroutines.l.d(this.f335091d, null, kotlinx.coroutines.z0.UNDISPATCHED, new w0(this.f335092e, this.f335093f, this.f335094g, null), 1, null);
    }
}

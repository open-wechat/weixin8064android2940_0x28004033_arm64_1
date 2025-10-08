package af1;

/* loaded from: classes8.dex */
public final class g implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ s f2842d;

    /* renamed from: e */
    public final /* synthetic */ boolean f2843e;

    public g(s sVar, boolean z16) {
        this.f2842d = sVar;
        this.f2843e = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f2842d.f2872e.o(this.f2843e);
        s sVar = this.f2842d;
        sVar.f2872e.setSurface(this.f2843e ? null : sVar.f2878n);
    }
}

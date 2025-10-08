package ag1;

/* loaded from: classes14.dex */
public final class o implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ z f3039d;

    /* renamed from: e */
    public final /* synthetic */ long f3040e;

    /* renamed from: f */
    public final /* synthetic */ r f3041f;

    /* renamed from: g */
    public final /* synthetic */ long f3042g;

    public o(z zVar, long j16, r rVar, long j17) {
        this.f3039d = zVar;
        this.f3040e = j16;
        this.f3041f = rVar;
        this.f3042g = j17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z zVar = this.f3039d;
        y yVar = new y(zVar, zVar.run(), this.f3040e);
        r rVar = this.f3041f;
        rVar.f3045a.put(Long.valueOf(this.f3042g), yVar);
        rVar.f3049e.c();
    }
}

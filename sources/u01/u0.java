package u01;

/* loaded from: classes9.dex */
public final class u0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f368753d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f368754e;

    public u0(int i16, di5.l lVar) {
        this.f368753d = i16;
        this.f368754e = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte[] bArrD = v0.d(this.f368753d);
        di5.l lVar = this.f368754e;
        if (lVar != null) {
            lVar.invoke(bArrD);
        }
    }
}

package u01;

/* loaded from: classes9.dex */
public final class t0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f368750d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f368751e;

    public t0(int i16, di5.l lVar) {
        this.f368750d = i16;
        this.f368751e = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte[] bArrC = v0.c(this.f368750d);
        di5.l lVar = this.f368751e;
        if (lVar != null) {
            lVar.invoke(bArrC);
        }
    }
}

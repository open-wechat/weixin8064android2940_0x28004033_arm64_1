package u01;

/* loaded from: classes9.dex */
public final class s0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f368747d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f368748e;

    public s0(int i16, di5.l lVar) {
        this.f368747d = i16;
        this.f368748e = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte[] bArrB = v0.b(this.f368747d);
        di5.l lVar = this.f368748e;
        if (lVar != null) {
            lVar.invoke(bArrB);
        }
    }
}

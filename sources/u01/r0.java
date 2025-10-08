package u01;

/* loaded from: classes9.dex */
public final class r0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f368744d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f368745e;

    public r0(int i16, di5.l lVar) {
        this.f368744d = i16;
        this.f368745e = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte[] bArrA = v0.a(this.f368744d);
        di5.l lVar = this.f368745e;
        if (lVar != null) {
            lVar.invoke(bArrA);
        }
    }
}

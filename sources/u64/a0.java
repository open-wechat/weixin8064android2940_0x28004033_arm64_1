package u64;

/* loaded from: classes10.dex */
public final class a0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f370283d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h0 f370284e;

    public a0(di5.l lVar, h0 h0Var) {
        this.f370283d = lVar;
        this.f370284e = h0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        di5.l lVar = this.f370283d;
        if (lVar != null) {
            lVar.invoke(this.f370284e.f370320o);
        }
    }
}

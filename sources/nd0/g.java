package nd0;

/* loaded from: classes12.dex */
public final class g implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ i f310026d;

    /* renamed from: e */
    public final /* synthetic */ float f310027e;

    public g(i iVar, float f16) {
        this.f310026d = iVar;
        this.f310027e = f16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z zVar = this.f310026d.f310036n;
        if (zVar != null) {
            zVar.a(this.f310027e);
        }
    }
}

package nd0;

/* loaded from: classes12.dex */
public final class f implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ i f310024d;

    /* renamed from: e */
    public final /* synthetic */ float f310025e;

    public f(i iVar, float f16) {
        this.f310024d = iVar;
        this.f310025e = f16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z zVar = this.f310024d.f310036n;
        if (zVar != null) {
            zVar.a(this.f310025e);
        }
    }
}

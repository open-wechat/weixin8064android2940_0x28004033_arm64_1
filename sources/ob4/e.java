package ob4;

/* loaded from: classes13.dex */
public final class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ g f317698d;

    public e(g gVar) {
        this.f317698d = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = this.f317698d.B * 2048;
        g gVar = this.f317698d;
        di5.p pVar = gVar.f270858e;
        if (pVar != null) {
        }
        g gVar2 = this.f317698d;
        gVar2.F += gVar2.D * 1000;
    }
}

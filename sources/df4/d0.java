package df4;

/* loaded from: classes6.dex */
public final class d0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ af4.o f210955d;

    public d0(af4.o oVar) {
        this.f210955d = oVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        af4.o oVar = this.f210955d;
        if (oVar != null) {
            oVar.onSuccess(Boolean.TRUE);
        }
    }
}

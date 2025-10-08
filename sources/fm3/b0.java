package fm3;

/* loaded from: classes15.dex */
public final class b0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f231803d;

    public b0(y yVar) {
        this.f231803d = yVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        y yVar = this.f231803d;
        if (yVar != null) {
            yVar.onStart();
        }
    }
}

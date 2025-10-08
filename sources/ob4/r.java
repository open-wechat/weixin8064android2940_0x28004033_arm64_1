package ob4;

/* loaded from: classes13.dex */
public final class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f317729d;

    public r(y yVar) {
        this.f317729d = yVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        y yVar = this.f317729d;
        di5.r rVar = yVar.f317754s;
        if (rVar != null) {
            rVar.E("", yVar.f317756u, Boolean.TRUE, -1);
        }
    }
}

package jf2;

/* loaded from: classes2.dex */
public final class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f279639d;

    public n(p pVar) {
        this.f279639d = pVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p pVar = this.f279639d;
        pVar.f279642b.f279627d.requestInit(false);
        pVar.f279642b.f279627d.requestRefresh();
    }
}

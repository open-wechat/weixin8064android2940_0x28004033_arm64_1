package wh0;

/* loaded from: classes11.dex */
public final class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f391958d;

    public i(p pVar) {
        this.f391958d = pVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p pVar = this.f391958d;
        pVar.T.d();
        pVar.T.c(0L, 20000L);
    }
}

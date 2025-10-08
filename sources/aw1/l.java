package aw1;

/* loaded from: classes10.dex */
public class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f10066d;

    public l(n nVar) {
        this.f10066d = nVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        n nVar = this.f10066d;
        nVar.f10074f = true;
        nVar.getClass();
        ((a) nVar.f10073e).c(-1L, -1, -2, "TimeOut", null);
    }

    public String toString() {
        return super.toString() + "|mAsyncTimeOut";
    }
}

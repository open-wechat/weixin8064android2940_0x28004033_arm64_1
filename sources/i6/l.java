package i6;

import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;

/* loaded from: classes15.dex */
public final class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f267156d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Callable f267157e;

    public l(g gVar, n nVar, Callable callable) {
        this.f267156d = nVar;
        this.f267157e = callable;
    }

    @Override // java.lang.Runnable
    public void run() throws Exception {
        boolean z16;
        n nVar = this.f267156d;
        try {
            if (nVar.f267166a.c(this.f267157e.call())) {
            } else {
                throw new IllegalStateException("Cannot set the result of a completed task.");
            }
        } catch (CancellationException unused) {
            m mVar = nVar.f267166a;
            synchronized (mVar.f267161a) {
                if (mVar.f267162b) {
                    z16 = false;
                } else {
                    mVar.f267162b = true;
                    mVar.f267161a.notifyAll();
                    mVar.b();
                    z16 = true;
                }
                if (!z16) {
                    throw new IllegalStateException("Cannot cancel a completed task.");
                }
            }
        } catch (Exception e16) {
            nVar.a(e16);
        }
    }
}

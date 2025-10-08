package i6;

import java.util.concurrent.CancellationException;

/* loaded from: classes15.dex */
public final class k implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ n f267153d;

    /* renamed from: e */
    public final /* synthetic */ h f267154e;

    /* renamed from: f */
    public final /* synthetic */ m f267155f;

    public k(g gVar, n nVar, h hVar, m mVar) {
        this.f267153d = nVar;
        this.f267154e = hVar;
        this.f267155f = mVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16;
        n nVar = this.f267153d;
        try {
            if (nVar.f267166a.c(this.f267154e.a(this.f267155f))) {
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

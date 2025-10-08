package i6;

/* loaded from: classes15.dex */
public class n {

    /* renamed from: a, reason: collision with root package name */
    public final m f267166a = new m();

    public void a(Exception exc) {
        boolean z16;
        m mVar = this.f267166a;
        synchronized (mVar.f267161a) {
            if (mVar.f267162b) {
                z16 = false;
            } else {
                mVar.f267162b = true;
                mVar.f267164d = exc;
                mVar.f267161a.notifyAll();
                mVar.b();
                z16 = true;
            }
        }
        if (!z16) {
            throw new IllegalStateException("Cannot set the error on a completed task.");
        }
    }
}

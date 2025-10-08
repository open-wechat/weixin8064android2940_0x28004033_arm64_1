package xo2;

/* loaded from: classes7.dex */
public final class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f425734d;

    public n(o oVar) {
        this.f425734d = oVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        di5.a aVar = this.f425734d.f425736b;
        if (aVar != null) {
            aVar.invoke();
        }
    }
}

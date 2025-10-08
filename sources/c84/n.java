package c84;

/* loaded from: classes9.dex */
public final class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f20882d;

    public n(r rVar) {
        this.f20882d = rVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a84.a aVar = this.f20882d.f20893a;
        if (aVar != null) {
            a84.a.a(aVar, 10, null, 2, null);
        }
    }
}

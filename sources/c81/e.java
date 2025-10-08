package c81;

/* loaded from: classes6.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f20681d;

    public e(m mVar) {
        this.f20681d = mVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        m mVar = this.f20681d;
        mVar.f20728h.a(mVar.f20651e, new c(this), null, new d(this));
    }
}

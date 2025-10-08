package g14;

/* loaded from: classes15.dex */
public class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f235117d;

    public f(g gVar) {
        this.f235117d = gVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        m mVar = this.f235117d.f235118a;
        mVar.f235125j = false;
        m.h(mVar, true);
    }
}

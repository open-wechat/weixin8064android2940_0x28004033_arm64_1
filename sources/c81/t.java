package c81;

/* loaded from: classes6.dex */
public class t implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f20785d;

    public t(v vVar) {
        this.f20785d = vVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        v vVar = this.f20785d;
        if (vVar.f20795e.getPageView().Q0() != null) {
            vVar.f20795e.getPageView().Q0().g();
            db1.e eVar = (db1.e) vVar.f20795e.getPageView().P0(db1.e.class);
            if (eVar != null) {
                eVar.e(null);
            }
        }
    }
}

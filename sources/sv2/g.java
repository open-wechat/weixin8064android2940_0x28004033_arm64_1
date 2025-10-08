package sv2;

/* loaded from: classes13.dex */
public class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f359359d;

    public g(h hVar) {
        this.f359359d = hVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        h hVar = this.f359359d;
        hVar.f359360a.finish();
        hVar.f359360a.overridePendingTransition(0, 0);
    }
}

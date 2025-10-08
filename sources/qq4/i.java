package qq4;

/* loaded from: classes13.dex */
public class i implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Exception f339120d;

    /* renamed from: e */
    public final /* synthetic */ l f339121e;

    public i(l lVar, Exception exc) {
        this.f339121e = lVar;
        this.f339120d = exc;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f339121e.f339125d.a(this.f339120d);
    }
}

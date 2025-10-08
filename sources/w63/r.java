package w63;

/* loaded from: classes13.dex */
public class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f389316d;

    public r(u uVar) {
        this.f389316d = uVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f389316d.f389341t == null) {
            return;
        }
        u uVar = this.f389316d;
        uVar.E = true;
        uVar.m();
    }
}

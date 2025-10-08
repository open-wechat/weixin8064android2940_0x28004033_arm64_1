package uz1;

/* loaded from: classes13.dex */
public class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f377021d;

    public d(q qVar) {
        this.f377021d = qVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        q qVar = this.f377021d;
        qVar.C.setVisibility(8);
        qVar.D.setVisibility(8);
        qVar.F = true;
    }
}

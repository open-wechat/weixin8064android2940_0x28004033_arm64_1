package k83;

/* loaded from: classes13.dex */
public class o4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f287544d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a5 f287545e;

    public o4(a5 a5Var, boolean z16) {
        this.f287545e = a5Var;
        this.f287544d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        a5 a5Var = this.f287545e;
        a5Var.A.setChecked(this.f287544d);
        a5Var.y();
    }
}

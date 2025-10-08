package k83;

/* loaded from: classes13.dex */
public final class u3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d4 f287649d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f287650e;

    public u3(d4 d4Var, boolean z16) {
        this.f287649d = d4Var;
        this.f287650e = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d4 d4Var = this.f287649d;
        q3 q3Var = d4Var.f287347d;
        if (q3Var == null || d4Var.f287350g || q3Var == null) {
            return;
        }
        q3Var.c(this.f287650e);
    }
}

package k83;

/* loaded from: classes13.dex */
public final class b4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d4 f287314d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f287315e;

    public b4(d4 d4Var, String str) {
        this.f287314d = d4Var;
        this.f287315e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d4 d4Var = this.f287314d;
        q3 q3Var = d4Var.f287347d;
        String str = this.f287315e;
        if (q3Var != null) {
            q3Var.m(str);
        }
        q3 q3Var2 = d4Var.f287347d;
        if (q3Var2 != null) {
            q3Var2.o(str);
        }
        d4Var.n(true);
    }
}

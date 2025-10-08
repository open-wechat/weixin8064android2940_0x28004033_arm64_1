package m42;

/* loaded from: classes9.dex */
public final class r1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f302386d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v1 f302387e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f302388f;

    public r1(String str, v1 v1Var, int i16) {
        this.f302386d = str;
        this.f302387e = v1Var;
        this.f302388f = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.f302386d;
        boolean z16 = str == null || str.length() == 0;
        int i16 = this.f302388f;
        v1 v1Var = this.f302387e;
        if (z16) {
            a2.a(v1Var.b(), i16, false, 2, null);
            return;
        }
        a2.a(v1Var.a(), i16, false, 2, null);
        v1Var.f302412k = i16;
        h1.f302308a.b(v1Var.f302410i, v1Var.f302411j, v1Var.f302413l, i16);
    }
}

package uk2;

/* loaded from: classes3.dex */
public final class y0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qd2.m0 f373891d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f373892e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h1 f373893f;

    public y0(qd2.m0 m0Var, int i16, h1 h1Var) {
        this.f373891d = m0Var;
        this.f373892e = i16;
        this.f373893f = h1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb6 = new StringBuilder("locate product ");
        qd2.m0 m0Var = this.f373891d;
        sb6.append(m0Var.f335608x);
        sb6.append(" at position ");
        sb6.append(this.f373892e);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveShoppingListPlugin", sb6.toString(), null);
        this.f373893f.M.Q(-1, m0Var.f335606v, 7);
    }
}

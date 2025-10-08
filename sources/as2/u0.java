package as2;

/* loaded from: classes7.dex */
public final class u0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f8990d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f8991e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l1 f8992f;

    public u0(int i16, int i17, l1 l1Var) {
        this.f8990d = i16;
        this.f8991e = i17;
        this.f8992f = l1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = this.f8990d;
        for (int i17 = i16; i17 < this.f8991e; i17++) {
            if (i16 >= 0) {
                l1 l1Var = this.f8992f;
                if (i16 < l1Var.f8960q.size()) {
                    l1.d(l1Var, ((yr2.c) l1Var.f8960q.get(i16)).f438946d);
                }
            }
        }
    }
}

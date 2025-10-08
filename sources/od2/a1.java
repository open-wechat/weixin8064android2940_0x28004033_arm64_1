package od2;

/* loaded from: classes3.dex */
public final class a1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f317974d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g1 f317975e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u0 f317976f;

    public a1(int i16, g1 g1Var, u0 u0Var) {
        this.f317974d = i16;
        this.f317975e = g1Var;
        this.f317976f = u0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        di5.l lVar;
        g1 g1Var = this.f317975e;
        int i16 = g1Var.f318180r;
        int i17 = this.f317974d;
        int i18 = i17 - i16;
        g1Var.f318180r = i17;
        int[] iArr = new int[2];
        u0 u0Var = this.f317976f;
        u0Var.itemView.getLocationInWindow(iArr);
        di5.q qVar = g1Var.f318178p;
        if (qVar != null) {
            qVar.invoke(Integer.valueOf(iArr[1] + u0Var.f318597h.getHeight()), Boolean.valueOf(g1Var.f318182t), Integer.valueOf(i18));
        }
        if (i17 == g1Var.f318174i.size() - 2 && (lVar = g1Var.f318179q) != null) {
            lVar.invoke(Integer.valueOf(g1Var.f318174i.size() - 2));
        }
        u0Var.f318597h.postDelayed(new z0(u0Var), 300L);
        g1Var.f318182t = true;
    }
}

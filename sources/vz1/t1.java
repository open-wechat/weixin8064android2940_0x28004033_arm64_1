package vz1;

/* loaded from: classes13.dex */
public class t1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ w1 f387441d;

    public t1(w1 w1Var) {
        this.f387441d = w1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        w1 w1Var;
        ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().N9();
        this.f387441d.f387463d = System.currentTimeMillis();
        w1 w1Var2 = this.f387441d;
        long j16 = w1Var2.f387463d;
        long j17 = w1Var2.f387462c;
        w1 w1Var3 = this.f387441d;
        w1Var3.f387463d = -1L;
        w1Var3.f387462c = -1L;
        synchronized (w1Var3.f387464e) {
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERFINO_FAV_HAS_DB_DATATOTALLENGTH_BOOLEAN, Boolean.TRUE);
            w1Var = this.f387441d;
            w1Var.f387460a = false;
        }
        w1Var.f387466g.sendEmptyMessage(0);
    }
}

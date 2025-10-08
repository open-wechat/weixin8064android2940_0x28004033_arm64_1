package bd4;

/* loaded from: classes13.dex */
public final class b1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ c1 f14538d;

    public b1(c1 c1Var) {
        this.f14538d = c1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.plugin.voip.ui.g gVar = (com.tencent.mm.plugin.voip.ui.g) this.f14538d.C.get();
        if (gVar != null) {
            gVar.U(true);
        }
    }
}

package ep1;

/* loaded from: classes10.dex */
public class y0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l1 f222917d;

    public y0(l1 l1Var) {
        this.f222917d = l1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        l1 l1Var = this.f222917d;
        if (l1Var.f222791d != null && l1Var.f222794g && l1Var.f222792e == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2fRcvVoiceListener", "this play may error", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(699L, 1L, 1L, false);
        }
    }
}

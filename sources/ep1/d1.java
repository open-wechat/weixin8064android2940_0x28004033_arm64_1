package ep1;

/* loaded from: classes10.dex */
public class d1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k1 f222728a;

    public d1(l1 l1Var, k1 k1Var) {
        this.f222728a = k1Var;
    }

    public void a() {
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.idkeyStat(1143L, 41L, 1L, false);
        boolean z16 = bp1.f.ga().f17285d;
        k1 k1Var = this.f222728a;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2fRcvVoiceListener", "play isForground", null);
            if (k1Var.f222783d) {
                g0Var.c(14404, 1, k1Var.f222782c, "", "", Integer.valueOf(k1Var.f222781b), "", "", "", com.tencent.mm.plugin.collect.model.voice.m.d().e());
                return;
            } else {
                g0Var.c(14404, 1, k1Var.f222782c, "", "", Integer.valueOf(k1Var.f222781b));
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2fRcvVoiceListener", "play isBackground", null);
        if (k1Var.f222783d) {
            g0Var.c(14404, 2, k1Var.f222782c, "", "", Integer.valueOf(k1Var.f222781b), "", "", "", com.tencent.mm.plugin.collect.model.voice.m.d().e());
        } else {
            g0Var.c(14404, 2, k1Var.f222782c, "", "", Integer.valueOf(k1Var.f222781b));
        }
    }
}

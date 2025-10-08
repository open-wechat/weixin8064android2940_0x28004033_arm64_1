package u75;

/* loaded from: classes13.dex */
public final class k4 implements f4.a {

    /* renamed from: a */
    public final /* synthetic */ m4 f371033a;

    public k4(m4 m4Var) {
        this.f371033a = m4Var;
    }

    @Override // f4.a
    public void accept(Object obj) {
        jt.r0 r0Var = (jt.r0) obj;
        StringBuilder sb6 = new StringBuilder("audioRouteConsumer ");
        sb6.append(r0Var.f284106c);
        sb6.append(" ==== ");
        int i16 = r0Var.f284104a;
        sb6.append(i16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMP.CoreV1", sb6.toString(), null);
        int i17 = r0Var.f284106c;
        if (i17 == 1) {
            de4.e eVar = new de4.e();
            eVar.c(r0Var.f284107d);
            eVar.e(r0Var.a());
            eVar.f(de4.f.a(i16));
            eVar.d(true);
            m4 m4Var = this.f371033a;
            m4Var.f371053c = i16;
            com.tencent.mm.plugin.voipmp.platform.f0.f167272b.q(eVar, new h4(m4Var, r0Var));
            return;
        }
        if (i17 != 2) {
            if (i17 != 3) {
                return;
            }
            de4.e eVar2 = new de4.e();
            eVar2.c(r0Var.f284107d);
            eVar2.e(r0Var.a());
            eVar2.f(de4.f.a(i16));
            eVar2.d(false);
            com.tencent.mm.plugin.voipmp.platform.f0.f167272b.p(eVar2, i4.f371001a);
            return;
        }
        de4.e eVar3 = new de4.e();
        String str = r0Var.f284107d;
        if (str == null) {
            str = "";
        }
        eVar3.c(str);
        eVar3.e(r0Var.a());
        eVar3.f(de4.f.a(i16));
        eVar3.d(false);
        com.tencent.mm.plugin.voipmp.platform.f0.f167272b.r(eVar3, j4.f371022a);
    }
}

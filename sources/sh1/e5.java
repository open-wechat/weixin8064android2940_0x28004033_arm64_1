package sh1;

import com.tencent.mm.repairer.config.roambackup.RepairerConfigRoamAutoBackupMsgBeforeTime;

/* loaded from: classes7.dex */
public final class e5 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ long f356210d;

    /* renamed from: e */
    public final /* synthetic */ int f356211e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.wechat.aff.affroam.g f356212f;

    public e5(long j16, int i16, com.tencent.wechat.aff.affroam.g gVar) {
        this.f356210d = j16;
        this.f356211e = i16;
        this.f356212f = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.plugin.backup.roambackup.q0 q0Var = com.tencent.mm.plugin.backup.roambackup.q0.f87256a;
        long j16 = this.f356210d;
        int i16 = this.f356211e;
        com.tencent.wechat.aff.affroam.l1 l1VarB = com.tencent.mm.plugin.backup.roambackup.u.f87310a.b(j16);
        if (l1VarB != null) {
            long jBa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ba(iw1.c0.clicfg_roam_autobackup_check_interval, 900L);
            long jBa2 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ba(iw1.c0.clicfg_roam_autobackup_interval, 86400L);
            long j17 = v55.c1.f378898a.j(new RepairerConfigRoamAutoBackupMsgBeforeTime());
            com.tencent.mm.sdk.platformtools.m2.j("RoamBackupExpt", "Exp value of clicfg_roam_autobackup_msg_before_time is " + j17, null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewRoamBackupManager", "setup auto backup event: checkInterval=" + jBa + ", interval=" + jBa2 + ", reserveTime=" + j17 + ", pkgId=" + j16, null);
            com.tencent.wechat.aff.affroam.e eVar = new com.tencent.wechat.aff.affroam.e();
            eVar.f202424h = i16;
            eVar.f202422f = 60L;
            eVar.f202421e = jBa;
            eVar.f202420d = jBa2;
            eVar.f202423g = j17;
            l1VarB.h(eVar);
        }
        jh1.i1 i1Var = jh1.i1.f279987a;
        com.tencent.wechat.aff.affroam.g pkgInfo = this.f356212f;
        kotlin.jvm.internal.o.g(pkgInfo, "pkgInfo");
        synchronized (i1Var.c()) {
            long j18 = pkgInfo.f202440d;
            jh1.j0 j0Var = (jh1.j0) i1Var.c().get(Long.valueOf(j18));
            if ((j0Var instanceof jh1.f0) && ((jh1.f0) j0Var).b()) {
                com.tencent.mm.sdk.platformtools.m2.s("TaskManager", "There is a running task=" + ((jh1.f0) j0Var).hashCode() + " for pkgId=" + j18, null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("TaskManager", "Ready remove and start new task, pkgId=" + j18, null);
                i1Var.c().put(Long.valueOf(j18), new jh1.g0(j18));
                i1Var.g(pkgInfo);
                jh1.d1 d1Var = jh1.d1.f279930d;
            }
        }
    }
}

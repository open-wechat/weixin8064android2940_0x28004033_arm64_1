package jh1;

import com.tencent.mm.repairer.config.roambackup.RepairerConfigRoamAutoBackupMsgBeforeTime;
import com.tencent.mm.repairer.config.roambackup.RepairerConfigRoamBackupMsgBeforeTime;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class o0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f280001d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.wechat.aff.affroam.g f280002e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f280003f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f280004g;

    public o0(v0 v0Var, com.tencent.wechat.aff.affroam.g gVar, di5.a aVar, kotlin.jvm.internal.f0 f0Var) {
        this.f280001d = v0Var;
        this.f280002e = gVar;
        this.f280003f = aVar;
        this.f280004g = f0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j16;
        if (this.f280001d.f279943b == com.tencent.wechat.aff.affroam.r0.AFFROAM_TASK_TYPE_AUTO_BACKUP) {
            j16 = v55.c1.f378898a.j(new RepairerConfigRoamAutoBackupMsgBeforeTime());
            m2.j("RoamBackupExpt", "Exp value of clicfg_roam_autobackup_msg_before_time is " + j16, null);
        } else {
            j16 = v55.c1.f378898a.j(new RepairerConfigRoamBackupMsgBeforeTime());
            m2.j("RoamBackupExpt", "Exp value of clicfg_roam_backup_msg_before_time is " + j16, null);
        }
        long j17 = this.f280002e.f202440d;
        m2.j("BackupPackageHelper", "Post new task to ThreadPool", null);
        de5.c cVarR = ((rd5.t0) rd5.t0.f344539d).r(new zg1.b(j17, j16 * 1000));
        kotlin.jvm.internal.o.d(cVarR);
        try {
            this.f280001d.f279959r = cVarR.get();
            this.f280001d.f279958q = this.f280003f;
            rd5.u0 u0Var = rd5.t0.f344539d;
            final v0 v0Var = this.f280001d;
            ((rd5.t0) u0Var).h(new Runnable() { // from class: jh1.n0
                @Override // java.lang.Runnable
                public final void run() {
                    v0Var.i();
                }
            }, v0Var.f280022w);
        } catch (Exception e16) {
            m2.j("MicroMsg.RoamBackupTask", "exception=" + e16 + ", try call calc directly", null);
            this.f280004g.f292775d = 104;
        }
    }
}

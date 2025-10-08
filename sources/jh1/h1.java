package jh1;

import com.tencent.mm.repairer.config.roambackup.RepairerConfigEnableRoamBackup;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes7.dex */
public final class h1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final h1 f279967d = new h1();

    public h1() {
        super(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v9, types: [java.lang.Object, jh1.c1, jh1.f0] */
    /* JADX WARN: Type inference failed for: r14v3, types: [java.lang.Object, jh1.f0, jh1.v0] */
    @Override // di5.a
    public Object invoke() {
        g0 g0Var;
        List list = null;
        boolean z16 = false;
        m2.j("TaskManager", "Init task cache", null);
        i1.f279988b = true;
        HashMap map = new HashMap();
        int iC = qy1.d.g().c(new RepairerConfigEnableRoamBackup());
        m2.j("RoamBackupExpt", "Exp value of clicfg_unify_enable_new_roam_backup is " + iC, null);
        if (iC == 1) {
            ArrayList<com.tencent.wechat.aff.affroam.p0> arrayListC = com.tencent.mm.plugin.backup.roambackup.u.f87310a.d().c();
            kotlin.jvm.internal.o.d(arrayListC);
            for (com.tencent.wechat.aff.affroam.p0 p0Var : arrayListC) {
                long j16 = p0Var.f202535e;
                m2.j("TaskManager", "Find a incompleteTasks for pkgId=" + j16 + ", status=" + p0Var.f202537g + ", type=" + p0Var.f202543p, null);
                Long lValueOf = Long.valueOf(j16);
                com.tencent.wechat.aff.affroam.r0 type = p0Var.f202543p;
                if (type == com.tencent.wechat.aff.affroam.r0.AFFROAM_TASK_TYPE_RESTORE) {
                    int i16 = c1.f279923y;
                    m2.j("MicroMsg.RoamRestoreTask", "fromIncompleteTask pkgId=" + p0Var.f202535e + ", taskType=" + p0Var.f202543p, null);
                    com.tencent.wechat.aff.affroam.g gVarK = com.tencent.mm.plugin.backup.roambackup.q0.f87256a.k(p0Var.f202535e);
                    if (gVarK == null) {
                        g0Var = null;
                    } else {
                        ?? c1Var = new c1(gVarK, list, 2, z16 ? 1 : 0);
                        c1Var.f279945d = p0Var.f202538h;
                        com.tencent.wechat.aff.affroam.q0 state = p0Var.f202537g;
                        kotlin.jvm.internal.o.f(state, "state");
                        c1Var.r(state);
                        c1Var.f279957p = true;
                        c1Var.f279959r = p0Var;
                        c1Var.f279958q = new w0(c1Var);
                        c1Var.h();
                        m2.j("MicroMsg.RoamRestoreTask", "Complete fromIncompleteTask.buildBackupTask(), pkgId=" + c1Var.f279950i, null);
                        g0Var = c1Var;
                    }
                    if (g0Var == null) {
                        g0Var = new g0(j16);
                    }
                } else if (type == com.tencent.wechat.aff.affroam.r0.AFFROAM_TASK_TYPE_BACKUP) {
                    int i17 = v0.f280021y;
                    kotlin.jvm.internal.o.f(type, "type");
                    m2.j("MicroMsg.RoamBackupTask", "fromIncompleteTask pkgId=" + p0Var.f202535e + ", taskType=" + type, null);
                    com.tencent.wechat.aff.affroam.g gVarK2 = com.tencent.mm.plugin.backup.roambackup.q0.f87256a.k(p0Var.f202535e);
                    if (gVarK2 == null) {
                        g0Var = null;
                    } else {
                        ?? v0Var = new v0(gVarK2, type);
                        v0Var.f279945d = p0Var.f202538h;
                        com.tencent.wechat.aff.affroam.q0 state2 = p0Var.f202537g;
                        kotlin.jvm.internal.o.f(state2, "state");
                        v0Var.r(state2);
                        v0Var.f279957p = true;
                        v0Var.f279959r = p0Var;
                        v0Var.f279958q = new k0(v0Var);
                        v0Var.h();
                        m2.j("MicroMsg.RoamBackupTask", "Complete fromIncompleteTask.buildBackupTask(), pkgId=" + v0Var.f279950i, null);
                        g0Var = v0Var;
                    }
                    if (g0Var == null) {
                        g0Var = new g0(j16);
                    }
                } else {
                    g0Var = new g0(j16);
                }
                map.put(lValueOf, g0Var);
            }
        }
        return map;
    }
}

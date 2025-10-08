package fg1;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import hg1.o0;

/* loaded from: classes14.dex */
public class x implements hg1.h {

    /* renamed from: d */
    public final /* synthetic */ c0 f229038d;

    public x(c0 c0Var) {
        this.f229038d = c0Var;
    }

    @Override // hg1.h
    public void a(boolean z16, int i16, byte[] bArr, int i17) {
        int i18;
        int i19 = c.i().j().f228972a;
        Object[] objArr = new Object[6];
        objArr[0] = Boolean.valueOf(z16);
        objArr[1] = Integer.valueOf(i16);
        objArr[2] = Integer.valueOf(i17);
        objArr[3] = Integer.valueOf(bArr == null ? -1 : bArr.length);
        objArr[4] = Boolean.valueOf(c0.f228958n);
        objArr[5] = Integer.valueOf(i19);
        m2.j("MicroMsg.BackupPcServer", "onBackupPcServerNotify isLocal[%b], type[%d], seq[%d], buf[%d], isBackupFinish[%b], commandMode:[%d]", objArr);
        c0 c0Var = this.f229038d;
        if (z16 && bArr != null) {
            if (10011 == i16) {
                c.i().j().f228979h = false;
                zf1.g gVarE = c.i().e();
                gVarE.getClass();
                boolean z17 = x8.f182599a;
                int i26 = gVarE.f444539a;
                m2.j("MicroMsg.BackupPcServer", "onBackupPcServerNotify local disconnect, backupPcState[%d]", Integer.valueOf(i26));
                if (i26 != -21) {
                    if (i26 != 1) {
                        if (i26 != 4) {
                            if (i26 != -5) {
                                if (i26 == -4) {
                                    c0Var.e(true);
                                    return;
                                } else if (i26 != 11) {
                                    if (i26 != 12 && i26 != 14) {
                                        if (i26 != 15) {
                                            return;
                                        }
                                        c.i().h().e();
                                        return;
                                    }
                                }
                            }
                        }
                        if (!c.i().j().f228984m || c0.f228958n) {
                            m2.j("MicroMsg.BackupPcServer", "onBackupPcServerNotify not support reconnect, disconnect", null);
                            c0Var.e(true);
                            c.i().h().e();
                            c.i().e().f444539a = -4;
                            c0Var.g(-4);
                            g0.INSTANCE.idkeyStat(400L, 9L, 1L, false);
                            c0Var.d(13737, 3);
                            return;
                        }
                        o0 o0Var = hg1.i.f261359r;
                        i18 = o0Var != null ? o0Var.f261401b : 0;
                        if (i18 != 0) {
                            if (i18 == 1) {
                                m2.j("MicroMsg.BackupPcServer", "onBackupPcServerNotify already start reconnect, state[%d]", Integer.valueOf(i18));
                                return;
                            } else if (i18 != 2) {
                                return;
                            }
                        }
                        m2.j("MicroMsg.BackupPcServer", "onBackupPcServerNotify startBackupReconnectHandler, reconnectState[%d]", Integer.valueOf(i18));
                        c0Var.d(13737, 19);
                        c0Var.f228964e = true;
                        hg1.i.Z(c.i().j().f228991t);
                        return;
                    }
                    c.i().h().e();
                    c.i().e().f444539a = -100;
                    c0Var.g(-100);
                    return;
                }
                c.i().h().e();
                return;
            }
            return;
        }
        if (1 == i19 || 3 == i19) {
            if (i16 == 10) {
                qg1.i iVar = new qg1.i();
                try {
                    iVar.parseFrom(bArr);
                } catch (Exception e16) {
                    m2.n("MicroMsg.BackupPcServer", e16, "onBackupPcServerNotify buf to BackupHeartBeatResponse error.", new Object[0]);
                }
                m2.j("MicroMsg.BackupPcServer", "onBackupPcServerNotify receive heartbeatResp, ack[%d]", Long.valueOf(iVar.f336779d));
                return;
            }
            if (i16 == 5) {
                m2.j("MicroMsg.BackupPcServer", "onBackupPcServerNotify receive cancelReq", null);
                c0Var.e(true);
                c.i().e().f444539a = -100;
                boolean z18 = x8.f182599a;
                c0Var.g(-100);
                g0.INSTANCE.idkeyStat(400L, 51L, 1L, false);
                c0Var.d(13737, 5);
                return;
            }
            if (i16 == 18) {
                qg1.f fVar = new qg1.f();
                try {
                    fVar.parseFrom(bArr);
                } catch (Exception e17) {
                    m2.n("MicroMsg.BackupPcServer", e17, "onBackupPcServerNotify buf to BackupCommandResponse error.", new Object[0]);
                }
                m2.j("MicroMsg.BackupPcServer", "onBackupPcServerNotify receive commandResp, cmd[%d]", Integer.valueOf(fVar.f336752d));
                if (fVar.f336752d == 9) {
                    o0 o0Var2 = hg1.i.f261359r;
                    i18 = o0Var2 != null ? o0Var2.f261401b : 0;
                    if (i18 != 1) {
                        m2.j("MicroMsg.BackupPcServer", "onBackupPcServerNotify reconnect is started, ignore. state[%d]", Integer.valueOf(i18));
                        return;
                    }
                    if (o0Var2 != null) {
                        o0Var2.f261401b = 2;
                    }
                    m2.j("MicroMsg.BackupPcServer", "onBackupPcServerNotify reconnect success, start resendSceneMap", null);
                    c0Var.d(13737, 20);
                    hg1.i.d0();
                    c.i().e().f444539a = 14;
                    boolean z19 = x8.f182599a;
                    c0Var.g(14);
                    hg1.i.f261352h.postAtFrontOfQueue(new hg1.d(new w(this)));
                    return;
                }
                return;
            }
            if (i16 == 17) {
                qg1.e eVar = new qg1.e();
                try {
                    eVar.parseFrom(bArr);
                } catch (Exception e18) {
                    m2.n("MicroMsg.BackupPcServer", e18, "onBackupPcServerNotify buf to BackupCommandRequest error.", new Object[0]);
                }
                m2.j("MicroMsg.BackupPcServer", "onBackupPcServerNotify receive commandReq, cmd[%d]", Integer.valueOf(eVar.f336744d));
                if (eVar.f336744d == 10) {
                    zf1.g gVarE2 = c.i().e();
                    gVarE2.getClass();
                    boolean z26 = x8.f182599a;
                    int i27 = gVarE2.f444539a;
                    m2.j("MicroMsg.BackupPcServer", "onBackupPcServerNotify pc request disconnect, backupPcState[%d]", Integer.valueOf(i27));
                    if (i27 == 12 || i27 == 14) {
                        c0Var.e(true);
                        c.i().h().e();
                        c.i().e().f444539a = -4;
                        c0Var.g(-4);
                        g0 g0Var = g0.INSTANCE;
                        g0Var.idkeyStat(400L, 51L, 1L, false);
                        c0Var.d(13737, 5);
                        long j16 = c0Var.f228962c.f3071m;
                        long jCurrentTimeMillis = (j16 != 0 ? System.currentTimeMillis() - j16 : 0L) / 1000;
                        g0Var.c(13737, 3, Long.valueOf(c0Var.f228962c.f3070l / 1024), Long.valueOf(jCurrentTimeMillis), 1);
                        m2.j("MicroMsg.BackupPcServer", "onBackupPcServerNotify transfer disconnect, backupDataSize[%d kb], backupCostTime[%d s]", Long.valueOf(c0Var.f228962c.f3070l / 1024), Long.valueOf(jCurrentTimeMillis));
                    }
                }
            }
        }
    }
}

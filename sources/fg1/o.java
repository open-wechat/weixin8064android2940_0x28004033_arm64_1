package fg1;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import hg1.o0;
import rg0.j1;

/* loaded from: classes14.dex */
public class o implements hg1.h {

    /* renamed from: d */
    public final /* synthetic */ t f229010d;

    public o(t tVar) {
        this.f229010d = tVar;
    }

    @Override // hg1.h
    public void a(boolean z16, int i16, byte[] bArr, int i17) {
        Object[] objArr = new Object[4];
        objArr[0] = Boolean.valueOf(z16);
        objArr[1] = Integer.valueOf(i16);
        objArr[2] = Integer.valueOf(i17);
        objArr[3] = Integer.valueOf(bArr == null ? 0 : bArr.length);
        m2.j("MicroMsg.BackupPcRecoverServer", "onBackupPcRecoverServerNotify isLocal[%b], type[%d], seq[%d], buflen[%d]", objArr);
        t tVar = this.f229010d;
        if (z16 && 10011 == i16) {
            tVar.getClass();
            zf1.g gVarE = c.i().e();
            gVarE.getClass();
            boolean z17 = x8.f182599a;
            int i18 = gVarE.f444539a;
            m2.j("MicroMsg.BackupPcRecoverServer", "networkDisconnectNotify local disconnect, backupPcState[%d], isRecoverFinish[%b]", Integer.valueOf(i18), Boolean.valueOf(t.f229017w));
            if (i18 != -21 && i18 != -13) {
                if (i18 != 1) {
                    if (i18 != 4) {
                        if (i18 == 27) {
                            c.i().h().e();
                            if (c.i().j().i()) {
                                return;
                            }
                            c.i().e().f444539a = -100;
                            tVar.D(-100);
                            return;
                        }
                        if (i18 != -5) {
                            if (i18 != -4) {
                                switch (i18) {
                                }
                                return;
                            } else {
                                tVar.b(true, false, 0);
                                return;
                            }
                        }
                    }
                    if (!c.i().j().f228984m || t.f229017w) {
                        m2.j("MicroMsg.BackupPcRecoverServer", "networkDisconnectNotify not support reconnect, disconnect", null);
                        tVar.b(true, false, -4);
                        c.i().h().e();
                        g0.INSTANCE.idkeyStat(400L, 17L, 1L, false);
                        tVar.a(13737, 3);
                        return;
                    }
                    o0 o0Var = hg1.i.f261359r;
                    int i19 = o0Var != null ? o0Var.f261401b : 0;
                    if (i19 != 0) {
                        if (i19 == 1) {
                            m2.j("MicroMsg.BackupPcRecoverServer", "networkDisconnectNotify already start reconnect, state[%d]", Integer.valueOf(i19));
                            return;
                        } else if (i19 != 2) {
                            return;
                        }
                    }
                    m2.j("MicroMsg.BackupPcRecoverServer", "networkDisconnectNotify startBackupReconnectHandler, reconnectState[%d]", Integer.valueOf(i19));
                    tVar.a(13737, 19);
                    tVar.f229033u = true;
                    hg1.i.Z(c.i().j().f228991t);
                    return;
                }
                c.i().h().e();
                c.i().e().f444539a = -100;
                tVar.D(-100);
                return;
            }
            c.i().h().e();
            return;
        }
        if (i16 == 5) {
            m2.j("MicroMsg.BackupPcRecoverServer", "onBackupPcRecoverServerNotify receive cancelReq.", null);
            tVar.b(true, false, -100);
            g0.INSTANCE.idkeyStat(400L, 52L, 1L, false);
            tVar.a(13737, 5);
            return;
        }
        int i26 = c.i().j().f228972a;
        if (2 != i26 && 4 != i26) {
            m2.e("MicroMsg.BackupPcRecoverServer", "onBackupPcRecoverServerNotify cmdmode error[%d]", Integer.valueOf(c.i().j().f228972a));
            return;
        }
        if (i16 == 10) {
            qg1.i iVar = (qg1.i) zf1.l.C(new qg1.i(), bArr);
            Object[] objArr2 = new Object[1];
            objArr2[0] = Long.valueOf(iVar != null ? iVar.f336779d : -1L);
            m2.j("MicroMsg.BackupPcRecoverServer", "onBackupPcRecoverServerNotify receive heartbeatResp, ack[%d]", objArr2);
            return;
        }
        if (i16 == 18) {
            qg1.f fVar = new qg1.f();
            try {
                fVar.parseFrom(bArr);
            } catch (Exception e16) {
                m2.n("MicroMsg.BackupPcRecoverServer", e16, "onBackupPcRecoverServerNotify buf to BackupCommandResponse error.", new Object[0]);
            }
            m2.j("MicroMsg.BackupPcRecoverServer", "onBackupPcRecoverServerNotify receive commandResp, cmd[%d]", Integer.valueOf(fVar.f336752d));
            if (fVar.f336752d == 9) {
                o0 o0Var2 = hg1.i.f261359r;
                int i27 = o0Var2 == null ? 0 : o0Var2.f261401b;
                if (i27 != 1) {
                    m2.j("MicroMsg.BackupPcRecoverServer", "onBackupPcRecoverServerNotify reconnect is started, ignore. state[%d]", Integer.valueOf(i27));
                    return;
                }
                if (o0Var2 != null) {
                    o0Var2.f261401b = 2;
                }
                m2.j("MicroMsg.BackupPcRecoverServer", "onBackupPcRecoverServerNotify reconnect success", null);
                tVar.a(13737, 20);
                hg1.i.d0();
                c.i().e().f444539a = 23;
                boolean z18 = x8.f182599a;
                tVar.D(23);
                o0 o0Var3 = hg1.i.f261359r;
                if (o0Var3 != null) {
                    o0Var3.f261401b = 0;
                    return;
                }
                return;
            }
            return;
        }
        if (i16 != 17) {
            j1.e().j(new n(this, i16, bArr, i17));
            return;
        }
        qg1.e eVar = new qg1.e();
        try {
            eVar.parseFrom(bArr);
        } catch (Exception e17) {
            m2.n("MicroMsg.BackupPcRecoverServer", e17, "onBackupPcRecoverServerNotify buf to BackupCommandRequest error.", new Object[0]);
        }
        m2.j("MicroMsg.BackupPcRecoverServer", "onBackupPcRecoverServerNotify receive commandReq, cmd[%d]", Integer.valueOf(eVar.f336744d));
        if (eVar.f336744d == 10) {
            zf1.g gVarE2 = c.i().e();
            gVarE2.getClass();
            boolean z19 = x8.f182599a;
            int i28 = gVarE2.f444539a;
            m2.j("MicroMsg.BackupPcRecoverServer", "onBackupPcRecoverServerNotify pc request disconnect, backupPcState[%d]", Integer.valueOf(i28));
            if (i28 == 22 || i28 == 23) {
                tVar.b(true, false, -4);
                c.i().h().e();
                g0 g0Var = g0.INSTANCE;
                g0Var.idkeyStat(400L, 52L, 1L, false);
                tVar.a(13737, 5);
                long j16 = tVar.f229029q;
                long jCurrentTimeMillis = j16 != 0 ? System.currentTimeMillis() - j16 : 0L;
                g0Var.c(13737, 3, Long.valueOf(tVar.f229020e), Long.valueOf(jCurrentTimeMillis), 2);
                m2.j("MicroMsg.BackupPcRecoverServer", "onBackupPcRecoverServerNotify recover transfer disconnect, recoverDataSize:%d, recoverCostTime:%d", Long.valueOf(tVar.f229020e), Long.valueOf(jCurrentTimeMillis));
            }
        }
    }
}

package fg1;

import com.tencent.mm.jniinterface.AesEcb;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.pointers.PLong;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import java.io.IOException;
import java.util.HashSet;
import java.util.LinkedList;
import nt0.n8;
import qg1.k0;
import qg1.l0;
import rg0.j1;

/* loaded from: classes14.dex */
public class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f229006d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ byte[] f229007e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f229008f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ o f229009g;

    public n(o oVar, int i16, byte[] bArr, int i17) {
        this.f229009g = oVar;
        this.f229006d = i16;
        this.f229007e = bArr;
        this.f229008f = i17;
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        com.tencent.mm.protobuf.g gVar;
        int i16 = this.f229008f;
        byte[] bArr = this.f229007e;
        o oVar = this.f229009g;
        int i17 = this.f229006d;
        if (i17 == 3) {
            t tVar = oVar.f229010d;
            tVar.getClass();
            qg1.q qVar = (qg1.q) zf1.l.C(new qg1.q(), bArr);
            long j16 = qVar.f336825i * 1024 * 1024;
            tVar.f229020e = j16;
            hg1.i.f261357p.f261430i = j16;
            if (!c.i().f444534b.equals(qVar.f336820d)) {
                Object[] objArr = new Object[3];
                boolean z16 = x8.f182599a;
                objArr[0] = Integer.valueOf(bArr != null ? bArr.length : -1);
                objArr[1] = qVar.f336820d;
                objArr[2] = c.i().f444534b;
                m2.e("MicroMsg.BackupPcRecoverServer", "startRequestNotify BackupStartRequest parseBuf:%d failed or wrong id[%s,%s]", objArr);
                tVar.f(1, i16, 0L);
                tVar.b(false, false, -5);
                g0.INSTANCE.idkeyStat(400L, 121L, 1L, false);
                return;
            }
            c.i().e().f444547i = qVar.f336821e;
            if (qVar.f336826m == 3) {
                tVar.f229032t = true;
                g0.INSTANCE.idkeyStat(400L, 36L, 1L, false);
                m2.j("MicroMsg.BackupPcRecoverServer", "isQuickBackup!!!", null);
            }
            long j17 = qVar.f336825i;
            PLong pLong = new PLong();
            PLong pLong2 = new PLong();
            j1.i();
            zf1.l.e(0L, pLong, pLong2, j1.u().e());
            long j18 = pLong2.value;
            double d16 = j17 * 0.1d;
            if (d16 > 5.24288E8d) {
                d16 = 5.24288E8d;
            }
            long j19 = j18 - ((long) d16);
            long jCurrentTimeMillis = System.currentTimeMillis();
            tVar.f229029q = jCurrentTimeMillis;
            m2.j("MicroMsg.BackupPcRecoverServer", "startRequestNotify time:%d SessionCount:%d, MsgCount:%d, DataSize:%d validSize:%d", Long.valueOf(jCurrentTimeMillis), Long.valueOf(qVar.f336822f), Long.valueOf(qVar.f336823g), Long.valueOf(j17), Long.valueOf(j19));
            if (j19 >= j17) {
                tVar.f(0, i16, j19);
                hg1.i.a0();
                return;
            }
            m2.e("MicroMsg.BackupPcRecoverServer", "startRequestNotify Not Enough Space:%d < dataSize:%d", Long.valueOf(j19), Long.valueOf(j17));
            tVar.f(2, i16, j19);
            ag1.g gVarH = c.i().h();
            q3 q3Var = gVarH.f3021g;
            if (q3Var == null) {
                gVarH.e();
            } else {
                q3Var.postDelayed(new ag1.b(gVarH), 10);
            }
            c.i().e().f444539a = -13;
            boolean z17 = x8.f182599a;
            tVar.D(-13);
            g0 g0Var = g0.INSTANCE;
            g0Var.idkeyStat(400L, 6L, 1L, false);
            g0Var.c(13736, 5, 0, 0, 2, Integer.valueOf(c.i().j().f228986o));
            return;
        }
        if (i17 == 11) {
            t tVar2 = oVar.f229010d;
            tVar2.getClass();
            qg1.l lVar = (qg1.l) zf1.l.C(new qg1.l(), bArr);
            if (lVar == null) {
                Object[] objArr2 = new Object[1];
                boolean z18 = x8.f182599a;
                objArr2[0] = Integer.valueOf(bArr != null ? bArr.length : -1);
                m2.e("MicroMsg.BackupPcRecoverServer", "requestSessionListNotify parseBuf failed:%d", objArr2);
                c.i().e().f444539a = -21;
                tVar2.D(-21);
                return;
            }
            tVar2.f229024i = lVar.f336800d;
            LinkedList linkedList = lVar.f336801e;
            tVar2.f229025m = linkedList;
            if (linkedList.size() != tVar2.f229024i.size() * 2) {
                tVar2.b(false, false, -21);
                g0.INSTANCE.idkeyStat(400L, 119L, 1L, false);
                return;
            }
            c.i().e().b(23, 1, tVar2.f229024i.size());
            tVar2.D(23);
            LinkedList linkedList2 = new LinkedList();
            LinkedList linkedList3 = new LinkedList();
            n8.b().j().x0(tVar2.f229024i, tVar2.f229025m, linkedList2, linkedList3);
            qg1.m mVar = new qg1.m();
            mVar.f336806d = linkedList2;
            mVar.f336807e = linkedList3;
            hg1.i.b0();
            try {
                m2.j("MicroMsg.BackupPcRecoverServer", "requestSessionListNotify send requestsession resp, SessionName size:%d, TimeInterval size:%d", Integer.valueOf(tVar2.f229024i.size()), Integer.valueOf(linkedList3.size()));
                hg1.i.X(mVar.toByteArray(), 12, i16);
                return;
            } catch (Exception e16) {
                m2.n("MicroMsg.BackupPcRecoverServer", e16, "BackupRequestSessionResponse to buf err.", new Object[0]);
                return;
            }
        }
        if (i17 == 6) {
            t tVar3 = oVar.f229010d;
            int i18 = this.f229008f;
            tVar3.getClass();
            qg1.a0 a0Var = (qg1.a0) zf1.l.C(new qg1.a0(), bArr);
            if (a0Var == null) {
                Object[] objArr3 = new Object[1];
                boolean z19 = x8.f182599a;
                objArr3[0] = Integer.valueOf(bArr != null ? bArr.length : -1);
                m2.e("MicroMsg.BackupPcRecoverServer", "dataPushNotify parseBuf failed:%d", objArr3);
                tVar3.g("", 0, 0, 0, 1, i18);
                return;
            }
            m2.j("MicroMsg.BackupPcRecoverServer", "dataPushNotify receive recoverData id:%s, type:%d, start:%d, end:%d, isCancel:%b", a0Var.f336710d, Integer.valueOf(a0Var.f336711e), Integer.valueOf(a0Var.f336713g), Integer.valueOf(a0Var.f336714h), Boolean.valueOf(tVar3.f229023h));
            if (tVar3.f229023h) {
                return;
            }
            if (c.i().f444538f != null && (gVar = a0Var.f336716m) != null) {
                a0Var.f336716m = new com.tencent.mm.protobuf.g(AesEcb.aesCryptEcb(gVar.f181696a, c.i().f444538f, false, a0Var.f336714h == a0Var.f336712f));
            }
            if (a0Var.f336711e == 1 && a0Var.f336716m != null) {
                String strN = zf1.l.n(a0Var.f336710d);
                m2.j("MicroMsg.BackupPcRecoverServer", "dataPushNotify receive datapush text dataid:%s, dir:%s", a0Var.f336710d, strN);
                zf1.l.c(strN, a0Var);
                tVar3.f229021f += a0Var.f336716m.f181696a.length;
            }
            if (a0Var.f336711e == 2) {
                String strO = zf1.l.o(a0Var.f336710d);
                m2.j("MicroMsg.BackupPcRecoverServer", "dataPushNotify receive datapush media dataid:%s, dir:%s", a0Var.f336710d, strO);
                zf1.l.H(strO, a0Var);
                tVar3.f229021f += a0Var.f336716m.f181696a.length;
            }
            m2.j("MicroMsg.BackupPcRecoverServer", "dataPushNotify recvSize/convDataSize: %d, %d", Long.valueOf(tVar3.f229021f), Long.valueOf(tVar3.f229020e));
            long j26 = tVar3.f229020e;
            long j27 = tVar3.f229021f;
            if (j26 < j27) {
                tVar3.f229020e = j27;
                hg1.i.f261357p.f261430i = j27;
            }
            tVar3.g(a0Var.f336710d, a0Var.f336711e, a0Var.f336713g, a0Var.f336714h, 0, i18);
            return;
        }
        if (i17 == 13) {
            oVar.f229010d.getClass();
            k0 k0Var = (k0) zf1.l.C(new k0(), bArr);
            if (k0Var == null) {
                Object[] objArr4 = new Object[1];
                boolean z26 = x8.f182599a;
                objArr4[0] = Integer.valueOf(bArr != null ? bArr.length : -1);
                m2.e("MicroMsg.BackupPcRecoverServer", "requestBigFileSvrIdNotify PacketSvrIDRequest parse failed :%d", objArr4);
                return;
            }
            l0 l0Var = new l0();
            l0Var.f336802d = k0Var.f336796d;
            l0Var.f336804f = k0Var.f336798f;
            l0Var.f336803e = k0Var.f336797e;
            l0Var.f336805g = k0Var.f336799g;
            try {
                m2.j("MicroMsg.BackupPcRecoverServer", "requestBigFileSvrIdNotify send SvrID resp", null);
                hg1.i.X(l0Var.toByteArray(), 14, i16);
                return;
            } catch (Exception e17) {
                m2.n("MicroMsg.BackupPcRecoverServer", e17, "PacketSvrIDResponse to buf err.", new Object[0]);
                return;
            }
        }
        if (i17 != 15) {
            if (i17 == 8) {
                t tVar4 = oVar.f229010d;
                tVar4.getClass();
                m2.j("MicroMsg.BackupPcRecoverServer", "finishReqNotify receive finishReq. hasReceiveFinishReq[%b]", Boolean.valueOf(t.f229018x));
                if (t.f229018x) {
                    m2.e("MicroMsg.BackupPcRecoverServer", "finishReqNotify has receive finishReq, return.", null);
                    return;
                }
                t.f229018x = true;
                qg1.g gVar2 = new qg1.g();
                if (zf1.l.C(gVar2, bArr) == null) {
                    Object[] objArr5 = new Object[1];
                    boolean z27 = x8.f182599a;
                    objArr5[0] = Integer.valueOf(bArr != null ? bArr.length : -1);
                    m2.e("MicroMsg.BackupPcRecoverServer", "finishReqNotify buf to BackupFinishRequest error, buflen[%d]", objArr5);
                }
                zf1.l.D(gVar2.f336771r);
                n8.b().q().x(y2.USERINFO_BACKUP_PC_RECOVERING_BOOLEAN, Boolean.FALSE);
                hg1.i.e0();
                hg1.i.f0();
                t.f229017w = true;
                c.i().e().b(24, tVar4.f229028p.size(), tVar4.f229024i.size());
                tVar4.D(24);
                g0 g0Var2 = g0.INSTANCE;
                g0Var2.idkeyStat(400L, 19L, 1L, false);
                boolean z28 = x8.f182599a;
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                tVar4.f229031s = jCurrentTimeMillis2;
                long j28 = (jCurrentTimeMillis2 - tVar4.f229029q) / 1000;
                g0Var2.idkeyStat(400L, 20L, j28, false);
                g0Var2.idkeyStat(400L, 21L, tVar4.f229020e / 1024, false);
                tVar4.a(13737, 0);
                if (!tVar4.f229033u) {
                    tVar4.a(13737, 21);
                }
                m2.j("MicroMsg.BackupPcRecoverServer", "finishReqNotify recover success. hasEnterReconnect[%b], recoverCostTime[%d s], recoverStartTime[%d], recoverEndTime[%d], recoverTotalSize[%d kb]", Boolean.valueOf(tVar4.f229033u), Long.valueOf(j28), Long.valueOf(tVar4.f229029q), Long.valueOf(tVar4.f229031s), Long.valueOf(tVar4.f229020e / 1024));
                return;
            }
            return;
        }
        t tVar5 = oVar.f229010d;
        tVar5.getClass();
        qg1.c0 c0Var = (qg1.c0) zf1.l.C(new qg1.c0(), bArr);
        if (c0Var == null) {
            Object[] objArr6 = new Object[1];
            boolean z29 = x8.f182599a;
            objArr6[0] = Integer.valueOf(bArr != null ? bArr.length : -1);
            m2.e("MicroMsg.BackupPcRecoverServer", "SendTagNotify PacketBackupDataTag parse failed:%d", objArr6);
            return;
        }
        m2.j("MicroMsg.BackupPcRecoverServer", "SendTagNotify receive tagReq, MsgDataID:%s, BakChatName:%s, StartTime:%d, EndTime:%d,  NickName:%s, isCancel:%b", c0Var.f336736g, c0Var.f336733d, Long.valueOf(c0Var.f336734e), Long.valueOf(c0Var.f336735f), c0Var.f336737h, Boolean.valueOf(tVar5.f229023h));
        HashSet hashSet = tVar5.f229028p;
        hashSet.add(c0Var.f336733d);
        if (tVar5.f229023h) {
            return;
        }
        n8.b().q().x(y2.USERINFO_BACKUP_PC_RECOVERING_BOOLEAN, Boolean.TRUE);
        zf1.g gVarE = c.i().e();
        zf1.g gVarE2 = c.i().e();
        gVarE.getClass();
        boolean z36 = x8.f182599a;
        gVarE2.b(gVarE.f444539a, hashSet.size() < tVar5.f229024i.size() ? hashSet.size() : tVar5.f229024i.size(), tVar5.f229024i.size());
        tVar5.D(gVarE.f444539a);
        if (n8.b().i().x0(c0Var.f336736g) != null) {
            m2.j("MicroMsg.BackupPcRecoverServer", "SendTagNotify the same tag has received, ignore. MsgDataID:%s", c0Var.f336736g);
        } else {
            com.tencent.mm.storage.n nVar = new com.tencent.mm.storage.n();
            nVar.field_msgListDataId = c0Var.f336736g;
            nVar.field_sessionName = c0Var.f336733d;
            m2.j("MicroMsg.BackupPcRecoverServer", "SendTagNotify insert BackupRecoverMsgListDataIdStorage ret[%b], systemRowid[%d]", Boolean.valueOf(n8.b().i().insert(nVar)), Long.valueOf(nVar.systemRowid));
            com.tencent.mm.storage.p pVar = new com.tencent.mm.storage.p();
            pVar.field_sessionName = c0Var.f336733d;
            pVar.field_startTime = c0Var.f336734e;
            pVar.field_endTime = c0Var.f336735f;
            m2.j("MicroMsg.BackupPcRecoverServer", "SendTagNotify insert BackupTempMoveTimeStorage ret[%b], systemRowid[%d]", Boolean.valueOf(n8.b().j().insert(pVar)), Long.valueOf(pVar.systemRowid));
        }
        qg1.d0 d0Var = new qg1.d0();
        d0Var.f336740d = c0Var.f336733d;
        d0Var.f336741e = c0Var.f336734e;
        d0Var.f336742f = c0Var.f336735f;
        d0Var.f336743g = c0Var.f336736g;
        try {
            m2.j("MicroMsg.BackupPcRecoverServer", "tagReqNotify send tag resp", null);
            hg1.i.X(d0Var.toByteArray(), 16, i16);
        } catch (Exception e18) {
            m2.n("MicroMsg.BackupPcRecoverServer", e18, "tagReqNotify buf to PacketBackupDataTagResponse err.", new Object[0]);
        }
    }
}

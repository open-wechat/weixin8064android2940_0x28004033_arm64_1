package bg1;

import android.content.Context;
import android.content.IntentFilter;
import android.database.Cursor;
import android.net.wifi.p2p.WifiP2pManager;
import bv4.n0;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.backup.wifidirect.WifiDirectReceiver;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.vfs.w6;
import com.tencent.wcdb.core.Database;
import hg1.r0;
import hg1.t0;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import java.util.concurrent.LinkedBlockingQueue;
import nt0.n8;
import rg0.j1;
import wq4.ec;
import wq4.fc;
import yy0.s1;
import yy0.t1;

/* loaded from: classes14.dex */
public class e implements hg1.h, zf1.e {
    public static boolean X;
    public static boolean Y;
    public static int Z;
    public uh1.m G;
    public String I;

    /* renamed from: J */
    public int f15417J;
    public String K;
    public String L;
    public int M;
    public e4 N;
    public zf1.b Q;
    public long T;
    public int U;

    /* renamed from: d */
    public ag1.x f15418d;

    /* renamed from: r */
    public LinkedList f15429r;

    /* renamed from: s */
    public LinkedList f15430s;

    /* renamed from: t */
    public LinkedList f15431t;

    /* renamed from: e */
    public long f15419e = 0;

    /* renamed from: f */
    public long f15420f = -1;

    /* renamed from: g */
    public long f15421g = 0;

    /* renamed from: h */
    public long f15422h = 0;

    /* renamed from: i */
    public long f15423i = 0;

    /* renamed from: m */
    public long f15424m = 0;

    /* renamed from: n */
    public long f15425n = 0;

    /* renamed from: o */
    public final Object f15426o = new Object();

    /* renamed from: p */
    public boolean f15427p = false;

    /* renamed from: q */
    public LinkedList f15428q = new LinkedList();

    /* renamed from: u */
    public final HashSet f15432u = new HashSet();

    /* renamed from: v */
    public long f15433v = 0;

    /* renamed from: w */
    public long f15434w = 0;

    /* renamed from: x */
    public boolean f15435x = true;

    /* renamed from: y */
    public int f15436y = 0;

    /* renamed from: z */
    public boolean f15437z = false;
    public boolean A = true;
    public boolean B = true;
    public boolean C = false;
    public boolean D = false;
    public boolean E = false;
    public int F = 0;
    public String H = "";
    public final Set P = new HashSet();
    public final u0 R = new p(this);
    public final u0 S = new q(this);
    public final hg1.g V = new g(this);
    public final r0 W = new h(this);

    public static void b(e eVar) {
        eVar.getClass();
        m2.j("MicroMsg.BackupMoveRecoverServer", "move recover init", null);
        X = false;
        eVar.f15419e = 0L;
        eVar.f15420f = 0L;
        eVar.f15422h = 0L;
        eVar.f15423i = 0L;
        eVar.f15424m = 0L;
        eVar.f15425n = 0L;
        eVar.f15427p = false;
        eVar.f15432u.clear();
        eVar.f15435x = true;
        hg1.i.L(3, eVar.S);
        t0 t0Var = new t0(d.i().f444534b);
        qg1.p pVarS = zf1.l.s(0L);
        Long lValueOf = Long.valueOf(d.i().l().g());
        qg1.q qVar = t0Var.f261438u;
        qVar.f336821e = 0L;
        qVar.f336822f = 0L;
        qVar.f336823g = 0L;
        qVar.f336824h = pVarS;
        qVar.f336825i = lValueOf.longValue();
        qVar.f336826m = 0;
        qVar.f336827n = "";
        rg1.d.a("SessionId", "");
        t0Var.P();
        d.i().e().f444539a = 22;
        boolean z16 = x8.f182599a;
        eVar.D(22);
    }

    @Override // zf1.e
    public void D(int i16) {
        x3.h(new i(this, new HashSet(this.P), i16));
        if (this.Q != null) {
            x3.h(new j(this, i16));
        }
    }

    @Override // zf1.e
    public void H() {
        com.tencent.mm.storage.m mVar;
        String str;
        HashMap map;
        boolean z16;
        long j16 = this.f15434w;
        boolean z17 = x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis() - j16;
        long j17 = jCurrentTimeMillis / 1000;
        long j18 = d.i().e().f444550l;
        rg1.b.f345612a.b(7, 3, fg1.c.o().f228981j, Long.valueOf(jCurrentTimeMillis), Long.valueOf(this.f15423i), 1);
        ql3.f.INSTANCE.c(21019, Long.valueOf(j18), Long.valueOf(this.f15423i), Integer.valueOf(z41.t.CTRL_INDEX), "Move-onMergeFinish", "true", Long.valueOf(jCurrentTimeMillis));
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.idkeyStat(485L, 49L, 1L, false);
        g0Var.idkeyStat(485L, 50L, j17, false);
        g0Var.idkeyStat(485L, 72L, j18, false);
        g0Var.idkeyStat(485L, 52L, this.f15423i / 1024, false);
        this.f15421g = w6.l(j1.u().g());
        zf1.n nVar = zf1.n.f444569n;
        zf1.p pVar = zf1.p.f444580e;
        zf1.r.b(nVar, pVar, "merge success", jCurrentTimeMillis, this.f15423i, this.f15422h, 0L);
        zf1.r.b(nVar, pVar, "transfer and merge", System.currentTimeMillis() - this.f15433v, this.f15423i, this.f15422h, 0L);
        g0Var.c(17868, 1, Long.valueOf(j17), Long.valueOf(this.f15423i / 1024), Long.valueOf(this.f15424m / 1024), Long.valueOf(this.f15425n / 1024), Long.valueOf(this.f15419e / 1024), Long.valueOf(this.f15421g / 1024), Long.valueOf(this.f15420f), Long.valueOf(j18));
        m2.j("MicroMsg.BackupMoveRecoverServer", "backupMoveMerge, errcode[%d], mergeTime[%d s], recvSize[%d KB], recvTextSize[%d KB], recvMediaSize[%d KB], originDbSize[%d kb], finishMergeDbSize[%d kb], originMsgCount[%d], mergeMsgCount[%d]", 1, Long.valueOf(j17), Long.valueOf(this.f15423i / 1024), Long.valueOf(this.f15424m / 1024), Long.valueOf(this.f15425n / 1024), Long.valueOf(this.f15419e / 1024), Long.valueOf(this.f15421g / 1024), Long.valueOf(this.f15420f), Long.valueOf(j18));
        n8.b().q().x(y2.USERINFO_BACKUP_OLD_RECORDS_BOOLEAN, Boolean.TRUE);
        m2.j("MicroMsg.BackupMoveRecoverServer", "move recover finish, make BACKUP_MOVE_RECORDS. mergeTime:%d, totalMsgCount:%d", Long.valueOf(j17), Long.valueOf(j18));
        if (zf1.l.f444561a) {
            zf1.l.b(vj0.b.D(), "backupTestInfo.txt", ("\nMerge Info:\nmergeStartTime:" + new SimpleDateFormat("yyyy-MM-dd-HH:mm:ss").format(new Date(this.f15434w)) + "\nmergeTime:" + j17 + "\ntotalMsgCount:" + j18 + "\nrecvSize:" + (this.f15423i / 1024) + " kB\n").getBytes());
        }
        if (!this.C) {
            com.tencent.mm.storage.q qVarJ = n8.b().j();
            qVarJ.getClass();
            LinkedList linkedList = new LinkedList();
            Cursor all = qVarJ.getAll();
            if (all == null) {
                m2.e("MicroMsg.BackupTempMoveTimeStorage", "getAllData failed.", null);
            } else {
                while (all.moveToNext()) {
                    com.tencent.mm.storage.p pVar2 = new com.tencent.mm.storage.p();
                    pVar2.convertFrom(all);
                    linkedList.add(pVar2);
                }
                all.close();
            }
            if (linkedList.size() <= 0) {
                m2.e("MicroMsg.BackupMoveRecoverServer", "merge finish and BackupTempMoveTimeStorage is empty!", null);
            } else {
                m2.j("MicroMsg.BackupMoveRecoverServer", "merge finish and start update BackupMoveTimeStorage!", null);
                com.tencent.mm.storage.m mVarH = n8.b().h();
                String str2 = this.I;
                mVarH.getClass();
                m2.j("MicroMsg.BackupMoveTimeStorage", "start mergeDataByDeviceId.", null);
                HashMap map2 = new HashMap();
                xu4.a0 a0Var = (xu4.a0) mVarH.f183615d;
                Cursor cursorA = a0Var.a("SELECT * FROM BackupMoveTime WHERE deviceId = \"" + str2 + "\" ", null, 0);
                if (cursorA == null) {
                    m2.e("MicroMsg.BackupMoveTimeStorage", "getAllDataByDevice failed, deviceid:%s", str2);
                } else {
                    while (cursorA.moveToNext()) {
                        com.tencent.mm.storage.l lVar = new com.tencent.mm.storage.l();
                        lVar.convertFrom(cursorA);
                        map2.put(lVar.field_sessionName, lVar);
                    }
                    cursorA.close();
                }
                if (a0Var.delete("BackupMoveTime", "deviceId= ? ", new String[]{"" + str2}) < 0) {
                    m2.e("MicroMsg.BackupMoveTimeStorage", "mergeDataByDeviceId delete db failed, deviceid:%s", str2);
                } else {
                    Iterator it = linkedList.iterator();
                    while (it.hasNext()) {
                        com.tencent.mm.storage.p pVar3 = (com.tencent.mm.storage.p) it.next();
                        com.tencent.mm.storage.l lVar2 = (com.tencent.mm.storage.l) map2.get(pVar3.field_sessionName);
                        if (lVar2 == null) {
                            ec ecVar = new ec();
                            ecVar.f398098d = pVar3.field_startTime;
                            ecVar.f398099e = pVar3.field_endTime;
                            com.tencent.mm.storage.l lVar3 = new com.tencent.mm.storage.l();
                            lVar3.field_deviceId = str2;
                            lVar3.field_sessionName = pVar3.field_sessionName;
                            fc fcVar = new fc();
                            lVar3.field_moveTime = fcVar;
                            fcVar.f398964d = new LinkedList();
                            lVar3.field_moveTime.f398964d.add(ecVar);
                            map2.put(pVar3.field_sessionName, lVar3);
                        } else {
                            LinkedList linkedList2 = lVar2.field_moveTime.f398964d;
                            if (pVar3.field_startTime <= pVar3.field_endTime) {
                                Iterator it5 = linkedList2.iterator();
                                while (true) {
                                    if (!it5.hasNext()) {
                                        mVar = mVarH;
                                        str = str2;
                                        map = map2;
                                        z16 = false;
                                        break;
                                    }
                                    ec ecVar2 = (ec) it5.next();
                                    long j19 = pVar3.field_startTime;
                                    long j26 = ecVar2.f398099e;
                                    if (j19 < j26) {
                                        mVar = mVarH;
                                        long j27 = pVar3.field_endTime;
                                        str = str2;
                                        map = map2;
                                        long j28 = ecVar2.f398098d;
                                        if (j27 < j28) {
                                            ec ecVar3 = new ec();
                                            ecVar3.f398098d = pVar3.field_startTime;
                                            ecVar3.f398099e = pVar3.field_endTime;
                                            linkedList2.add(ecVar3);
                                        } else {
                                            if (j19 < j28) {
                                                ecVar2.f398098d = j19;
                                            }
                                            if (j27 > j26) {
                                                ecVar2.f398099e = j27;
                                                while (true) {
                                                    if (!it5.hasNext()) {
                                                        break;
                                                    }
                                                    ec ecVar4 = (ec) it5.next();
                                                    long j29 = pVar3.field_endTime;
                                                    if (j29 <= ecVar4.f398098d) {
                                                        break;
                                                    }
                                                    long j36 = ecVar4.f398099e;
                                                    if (j29 <= j36) {
                                                        ecVar2.f398099e = j36;
                                                        it5.remove();
                                                        break;
                                                    }
                                                    it5.remove();
                                                }
                                            }
                                        }
                                        z16 = true;
                                    }
                                }
                                if (!z16) {
                                    ec ecVar5 = new ec();
                                    ecVar5.f398098d = pVar3.field_startTime;
                                    ecVar5.f398099e = pVar3.field_endTime;
                                    linkedList2.add(ecVar5);
                                }
                            }
                            mVarH = mVar;
                            map2 = map;
                            str2 = str;
                        }
                        mVar = mVarH;
                        str = str2;
                        map = map2;
                        mVarH = mVar;
                        map2 = map;
                        str2 = str;
                    }
                    com.tencent.mm.storage.m mVar2 = mVarH;
                    HashMap map3 = map2;
                    for (String str3 : map3.keySet()) {
                        m2.j("MicroMsg.BackupMoveTimeStorage", "mergeDataByDeviceId insert BackupMoveTimeStorage ret[%b], sessionName:%s", Boolean.valueOf(mVar2.insert((com.tencent.mm.storage.l) map3.get(str3))), str3);
                    }
                }
            }
        }
        ((rd5.t0) rd5.t0.f344539d).g(new k(this));
        hg1.i.c0(22);
        hg1.i.e0();
        hg1.i.f0();
    }

    @Override // hg1.h
    public void a(boolean z16, int i16, byte[] bArr, int i17) {
        Object[] objArr = new Object[4];
        objArr[0] = Boolean.valueOf(z16);
        objArr[1] = Integer.valueOf(i16);
        objArr[2] = Integer.valueOf(i17);
        objArr[3] = Integer.valueOf(bArr == null ? 0 : bArr.length);
        m2.j("MicroMsg.BackupMoveRecoverServer", "onNotify isLocal:%b, type:%d, seq:%d, buf.len:%d", objArr);
        if (!z16 || 10011 != i16) {
            if (i16 != 9) {
                if (i16 != 10) {
                    if (i16 == 5) {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(485L, 51L, 1L, false);
                        e(true, false, -100);
                    }
                    j1.e().j(new s(this, i16, bArr, i17));
                    return;
                }
                qg1.i iVar = (qg1.i) zf1.l.C(new qg1.i(), bArr);
                Object[] objArr2 = new Object[2];
                objArr2[0] = iVar;
                objArr2[1] = Long.valueOf(iVar != null ? iVar.f336779d : -1L);
                m2.j("MicroMsg.BackupMoveRecoverServer", "onNotify receive heartbeat response, resp:%s ack:%d", objArr2);
                return;
            }
            qg1.h hVar = (qg1.h) zf1.l.C(new qg1.h(), bArr);
            if (hVar == null) {
                Object[] objArr3 = new Object[1];
                boolean z17 = x8.f182599a;
                objArr3[0] = Integer.valueOf(bArr == null ? -1 : bArr.length);
                m2.e("MicroMsg.BackupMoveRecoverServer", "heartBeatRequest parseBuf failed:%d", objArr3);
                return;
            }
            qg1.i iVar2 = new qg1.i();
            iVar2.f336779d = hVar.f336774d;
            try {
                hg1.i.X(iVar2.toByteArray(), 10, i17);
                return;
            } catch (Exception e16) {
                m2.n("MicroMsg.BackupMoveRecoverServer", e16, "onNotify buf to BackupHeartBeatResponse err.", new Object[0]);
                return;
            }
        }
        zf1.g gVarE = d.i().e();
        gVarE.getClass();
        boolean z18 = x8.f182599a;
        int i18 = gVarE.f444539a;
        m2.j("MicroMsg.BackupMoveRecoverServer", "processNetworkNotify local disconnect, backupMoveState:%d", Integer.valueOf(i18));
        if (i18 != -21 && i18 != -13) {
            if (i18 == 1) {
                d.i().h().e();
                if (Y) {
                    d.i().e().f444539a = -4;
                    D(-4);
                    return;
                } else {
                    if (this.N != null) {
                        m2.j("MicroMsg.BackupMoveRecoverServer", "processNetworkNotify stop backupConnectTimerHandler.", null);
                        this.N.d();
                    }
                    m();
                    return;
                }
            }
            if (i18 != -5) {
                if (i18 == -4) {
                    e(true, false, 0);
                    return;
                }
                if (i18 == 22 || i18 == 23) {
                    e(true, false, -4);
                    d.i().h().e();
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(485L, 43L, 1L, false);
                    c(11789, 4);
                    long j16 = this.f15433v;
                    m2.j("MicroMsg.BackupMoveRecoverServer", "processNetworkNotify recover transfer disconnect, recoverDataSize:%d, recvSize:%d, recoverCostTime:%d", Long.valueOf(this.f15422h), Long.valueOf(this.f15423i), Long.valueOf(j16 != 0 ? System.currentTimeMillis() - j16 : 0L));
                    return;
                }
                return;
            }
        }
        d.i().h().e();
    }

    public void c(int i16, int i17) {
        long j16 = this.f15433v;
        long jCurrentTimeMillis = 0;
        if (j16 != 0) {
            boolean z16 = x8.f182599a;
            jCurrentTimeMillis = System.currentTimeMillis() - j16;
        }
        long j17 = jCurrentTimeMillis / 1000;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(i16, 0, 0, 0, 0, 0, Integer.valueOf(i17), Integer.valueOf(this.f15417J), Long.valueOf(this.f15423i / 1024), Long.valueOf(j17), Long.valueOf(this.f15419e / 1024), Integer.valueOf(this.F));
        m2.j("MicroMsg.BackupMoveRecoverServer", "backupMoveRecoverKvStat kvNum[%d], errcode[%d], backupDataSize[%d KB], recvSize[%d KB], recoverCostTime[%d s], originDbSize[%d kb]", Integer.valueOf(i16), Integer.valueOf(i17), Long.valueOf(this.f15422h / 1024), Long.valueOf(this.f15423i / 1024), Long.valueOf(j17), Long.valueOf(this.f15419e / 1024));
    }

    public void d() {
        qg1.d dVar = new qg1.d();
        dVar.f336739d = d.i().f444534b;
        try {
            m2.j("MicroMsg.BackupMoveRecoverServer", "send cancel req.", null);
            hg1.i.W(dVar.toByteArray(), 5);
        } catch (Exception e16) {
            m2.n("MicroMsg.BackupMoveRecoverServer", e16, "buf to BackupCancelRequest err.", new Object[0]);
        }
    }

    public void e(boolean z16, boolean z17, int i16) {
        boolean z18;
        m2.j("MicroMsg.BackupMoveRecoverServer", "cancel backupMoveRecoverServer cancel isSelf[%b], needClearContinueRecoverData[%b], updateState[%d], caller:%s", Boolean.valueOf(z16), Boolean.valueOf(z17), Integer.valueOf(i16), c4.a());
        if (!z16) {
            d();
        }
        synchronized (this.f15426o) {
            z18 = true;
            this.f15427p = true;
            ag1.x xVar = this.f15418d;
            if (xVar != null && xVar.f3108c) {
                xVar.d(z17, i16);
                z18 = false;
            }
            this.f15418d = null;
        }
        if (z18 && i16 != 0) {
            d.i().e().f444539a = i16;
            boolean z19 = x8.f182599a;
            D(i16);
        }
        if (z17) {
            ((rd5.t0) rd5.t0.f344539d).g(new l(this));
        }
        hg1.i.e0();
        hg1.i.f0();
        d.i().g();
        d.i().h().f3022h = null;
        rg1.b bVar = rg1.b.f345612a;
        String str = fg1.c.o().f228981j;
        long j16 = this.f15434w;
        boolean z26 = x8.f182599a;
        rg1.b.c(bVar, 7, 4, str, Long.valueOf(System.currentTimeMillis() - j16), Long.valueOf(this.f15423i), null, null, null, 224, null);
    }

    public void f() {
        m2.j("MicroMsg.BackupMoveRecoverServer", "recover clearContinueRecoverData", null);
        this.f15432u.clear();
        if (zf1.l.f444561a) {
            return;
        }
        zf1.l.l(zf1.l.p());
        zf1.l.i();
    }

    public void g(Context context) {
        m2.j("MicroMsg.BackupMoveRecoverServer", "initWifiDirect wifiDeviceName:%s", this.H);
        if (x8.K0(this.H)) {
            return;
        }
        if (this.G == null) {
            this.G = new uh1.m(context);
        }
        uh1.m mVar = this.G;
        mVar.f372985g = new r(this);
        mVar.f372988j = this.H;
        m2.j("MicroMsg.WifiDirectCore", "initiate:%s", Boolean.valueOf(mVar.f372989k));
        if (!mVar.f372989k) {
            IntentFilter intentFilter = mVar.f372982d;
            intentFilter.addAction("android.net.wifi.p2p.STATE_CHANGED");
            intentFilter.addAction("android.net.wifi.p2p.PEERS_CHANGED");
            intentFilter.addAction("android.net.wifi.p2p.CONNECTION_STATE_CHANGE");
            intentFilter.addAction("android.net.wifi.p2p.THIS_DEVICE_CHANGED");
            WifiP2pManager wifiP2pManager = mVar.f372980b;
            WifiP2pManager.Channel channel = mVar.f372981c;
            WifiDirectReceiver wifiDirectReceiver = new WifiDirectReceiver(mVar, wifiP2pManager, channel);
            mVar.f372983e = wifiDirectReceiver;
            Context context2 = mVar.f372979a;
            context2.registerReceiver(wifiDirectReceiver, intentFilter);
            if (u3.j.a(context2, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                m2.j("MicroMsg.WifiDirectCore", "discover ", null);
                wifiP2pManager.discoverPeers(channel, new uh1.g());
            }
            mVar.f372989k = true;
        }
        m2.j("MicroMsg.BackupMoveRecoverServer", "initWifiDirect connect wifiDeviceName:%s", this.H);
    }

    public boolean h() {
        return n8.b().i().G0();
    }

    public final void i(String str, int i16, int i17, int i18, int i19, int i26) {
        qg1.b0 b0Var = new qg1.b0();
        b0Var.f336720d = str;
        b0Var.f336721e = i16;
        b0Var.f336722f = i17;
        b0Var.f336723g = i18;
        b0Var.f336724h = i19;
        try {
            hg1.i.X(b0Var.toByteArray(), 7, i26);
        } catch (Exception e16) {
            m2.n("MicroMsg.BackupMoveRecoverServer", e16, "sendResp", new Object[0]);
        }
    }

    public void j(boolean z16) {
        int size;
        kotlin.jvm.internal.o.g(7, "value");
        int i16 = t1.f440489a;
        new s1().toString();
        rg1.b.f345612a.a(7, 1, fg1.c.o().f228981j);
        synchronized (this.f15426o) {
            ag1.x xVar = this.f15418d;
            if (xVar != null && xVar.f3108c) {
                m2.e("MicroMsg.BackupMoveRecoverServer", "startMerge hasStartMerge, return.", null);
                return;
            }
            if (xVar != null) {
                ((rd5.t0) rd5.t0.f344539d).g(new f(this, xVar));
            }
            HashSet hashSet = this.f15432u;
            if (hashSet == null || hashSet.size() <= 0) {
                Cursor cursorA = n8.b().i().f183655d.a("SELECT COUNT(DISTINCT sessionName) FROM BackupRecoverMsgListDataId ", null, 0);
                int i17 = cursorA.moveToLast() ? cursorA.getInt(0) : 0;
                cursorA.close();
                size = i17;
            } else {
                size = this.f15432u.size();
            }
            d.i().e().f444539a = 26;
            boolean z17 = x8.f182599a;
            d.i().e().f444542d = 0;
            D(26);
            ig1.f.f().c();
            this.f15434w = System.currentTimeMillis();
            ag1.x xVar2 = new ag1.x(d.i(), 2, this, size, false, new LinkedList(), new LinkedList());
            this.f15418d = xVar2;
            xVar2.g(z16);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(485L, 46L, 1L, false);
        }
    }

    public void k(boolean z16) {
        Iterator it;
        Iterator it5;
        com.tencent.mm.storage.m mVar;
        String str;
        m2.j("MicroMsg.BackupMoveRecoverServer", "startSendRequestSessionResponse, isChooseAll:%s, isResumeMove:%s, isQuickBackup:%s", Boolean.valueOf(z16), Boolean.valueOf(this.D), Boolean.valueOf(this.C));
        this.E = z16;
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        d.i().h().f3022h = new t(this, linkedBlockingQueue);
        ((rd5.t0) rd5.t0.f344539d).p(new u(this, linkedBlockingQueue));
        if (z16) {
            m2.j("MicroMsg.BackupMoveTimeStorage", "deleteAllData, result:%b", Boolean.valueOf(((xu4.a0) n8.b().h().f183615d).i("BackupMoveTime", "delete from BackupMoveTime")));
        }
        if (!this.D && !this.C && !z16) {
            LinkedList linkedList = this.f15430s;
            LinkedList linkedList2 = this.f15431t;
            this.f15430s = new LinkedList();
            this.f15431t = new LinkedList();
            com.tencent.mm.storage.m mVarH = n8.b().h();
            String str2 = this.I;
            LinkedList linkedList3 = this.f15430s;
            LinkedList linkedList4 = this.f15431t;
            mVarH.getClass();
            Iterator it6 = linkedList2.iterator();
            Iterator it7 = linkedList.iterator();
            while (it7.hasNext()) {
                String str3 = (String) it7.next();
                if (it6.hasNext()) {
                    long jLongValue = ((Long) it6.next()).longValue();
                    if (!it6.hasNext()) {
                        break;
                    }
                    long jLongValue2 = ((Long) it6.next()).longValue();
                    if (jLongValue2 == 0) {
                        jLongValue2 = Database.DictDefaultMatchValue;
                    }
                    it = it7;
                    fc fcVar = null;
                    it5 = it6;
                    Cursor cursorA = ((xu4.a0) mVarH.f183615d).a("SELECT * FROM BackupMoveTime WHERE deviceId = \"" + str2 + "\" AND sessionName = \"" + str3 + "\" ", null, 0);
                    if (cursorA == null) {
                        m2.e("MicroMsg.BackupMoveTimeStorage", "getMoveTimeByDeviceIdSession failed, deviceid:%s, sessionName:%s ", str2, str3);
                    } else if (cursorA.moveToFirst()) {
                        com.tencent.mm.storage.l lVar = new com.tencent.mm.storage.l();
                        lVar.convertFrom(cursorA);
                        cursorA.close();
                        fcVar = lVar.field_moveTime;
                    } else {
                        cursorA.close();
                    }
                    if (fcVar == null || fcVar.f398964d.size() <= 0 || jLongValue2 < ((ec) fcVar.f398964d.getFirst()).f398098d || jLongValue > ((ec) fcVar.f398964d.getLast()).f398099e) {
                        mVar = mVarH;
                        str = str2;
                        linkedList3.add(str3);
                        linkedList4.add(Long.valueOf(jLongValue));
                        linkedList4.add(Long.valueOf(jLongValue2));
                    } else {
                        LinkedList linkedList5 = fcVar.f398964d;
                        boolean z17 = false;
                        int i16 = 0;
                        while (i16 < linkedList5.size() && jLongValue <= jLongValue2) {
                            ec ecVar = (ec) linkedList5.get(i16);
                            mVar = mVarH;
                            str = str2;
                            long j16 = ecVar.f398099e;
                            if (jLongValue <= j16) {
                                if (jLongValue < ecVar.f398098d) {
                                    linkedList3.add(str3);
                                    linkedList4.add(Long.valueOf(jLongValue));
                                    long j17 = ecVar.f398098d;
                                    if (jLongValue2 < j17) {
                                        linkedList4.add(Long.valueOf(jLongValue2));
                                        jLongValue = ecVar.f398098d;
                                        z17 = true;
                                        break;
                                    } else {
                                        linkedList4.add(Long.valueOf(j17));
                                        jLongValue = ecVar.f398099e;
                                        z17 = true;
                                    }
                                } else {
                                    jLongValue = j16;
                                }
                            }
                            i16++;
                            mVarH = mVar;
                            str2 = str;
                        }
                        mVar = mVarH;
                        str = str2;
                        if (jLongValue <= jLongValue2) {
                            linkedList3.add(str3);
                            linkedList4.add(Long.valueOf(jLongValue));
                            linkedList4.add(Long.valueOf(jLongValue2));
                            z17 = true;
                        }
                        if (!z17) {
                            linkedList3.add(str3);
                            linkedList4.add(Long.valueOf(jLongValue));
                            linkedList4.add(Long.valueOf(jLongValue2));
                        }
                    }
                } else {
                    it = it7;
                    it5 = it6;
                    mVar = mVarH;
                    str = str2;
                }
                it7 = it;
                it6 = it5;
                mVarH = mVar;
                str2 = str;
            }
            m2.j("MicroMsg.BackupMoveTimeStorage", "getSessionRequestTimeInteval, resultSession size:%s, resultTimeInterval:%s", Integer.valueOf(linkedList3.size()), Integer.valueOf(linkedList4.size()));
        }
        qg1.m mVar2 = new qg1.m();
        LinkedList linkedList6 = this.f15430s;
        mVar2.f336806d = linkedList6;
        mVar2.f336807e = this.f15431t;
        try {
            m2.j("MicroMsg.BackupMoveRecoverServer", "send requestsession resp, SessionName size:%d, TimeInterval size:%d", Integer.valueOf(linkedList6.size()), Integer.valueOf(mVar2.f336807e.size()));
            hg1.i.X(mVar2.toByteArray(), 12, this.U);
        } catch (Exception e16) {
            m2.n("MicroMsg.BackupMoveRecoverServer", e16, "buf to BackupRequestSessionResponse err.", new Object[0]);
        }
        try {
            Iterator it8 = this.f15431t.iterator();
            Iterator it9 = this.f15430s.iterator();
            while (it9.hasNext()) {
                m2.j("MicroMsg.BackupMoveRecoverServer", "session:%s, startTime:%s, endTime:%s", (String) it9.next(), it8.next(), it8.next());
            }
        } catch (Exception e17) {
            m2.e("MicroMsg.BackupMoveRecoverServer", "TimeInterval size error. e:%s", e17);
        }
        hg1.i.b0();
        if (this.D) {
            rg1.b.f345612a.a(7, 2, fg1.c.o().f228981j);
            d.i().e().b(23, 1, this.f15428q.size());
            this.f15422h = d.i().e().f444546h;
            this.f15423i = d.i().e().f444543e;
            this.f15424m = d.i().e().f444544f;
            this.f15425n = d.i().e().f444545g;
            this.f15419e = d.i().e().f444548j;
            this.f15420f = d.i().e().f444549k;
        } else {
            d.i().e().c(23, 1, this.f15428q.size(), 0L, this.f15422h, 0L, 0L);
            this.f15419e = w6.l(j1.u().g());
            d.i().e().f444548j = this.f15419e;
        }
        ig1.f.f().c();
        this.f15420f = -1L;
        ((rd5.t0) rd5.t0.f344539d).p(new v(this));
        D(23);
    }

    public void l(String str, int i16) {
        ag1.g gVarH = d.i().h();
        gVarH.f3015a.set(2);
        gVarH.f3016b = str;
        gVarH.f3017c = i16;
        dh0.b.f211484a = new ag1.a(gVarH);
        boolean z16 = true;
        hg1.i.L(1, this.R);
        try {
            if (x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("ChattingRecordsKvstatDisable"), 0) != 0) {
                z16 = false;
            }
            this.B = z16;
        } catch (Exception e16) {
            m2.n("MicroMsg.BackupMoveRecoverServer", e16, "getInt", new Object[0]);
        }
        hg1.a aVar = new hg1.a(d.i().f444535c, d.i().f444536d, zf1.f.f444531h, d.i().f444534b, 3, 22, h());
        aVar.g0(this.B, true, true, false, false, true);
        aVar.P();
        m2.j("MicroMsg.BackupMoveRecoverServer", "tryConnect start connect timehandler.", null);
        if (this.N == null) {
            this.N = new e4(new m(this), false);
        }
        long jSa = ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_android_backup_connect_overtime_and, 30) * 1000;
        this.N.c(jSa, jSa);
    }

    public final void m() {
        String str = this.K;
        String str2 = this.L;
        String strA = zf1.l.A(a3.f181960a);
        m2.e("MicroMsg.BackupMoveRecoverServer", "connect failed thisWifi:%s, oldPhoneWifiName:%s, oldPhoneIpAddress:%s, tryCount:%d", strA, str, str2, Integer.valueOf(Z));
        zf1.n nVar = zf1.n.f444565g;
        zf1.p pVar = zf1.p.f444582g;
        zf1.r.a(nVar, pVar, "connect failed: with ip [" + str2 + "]");
        if (strA == null || strA.equals("")) {
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.idkeyStat(485L, 1L, 1L, false);
            g0Var.c(11787, 1);
            d.i().e().f444539a = -1;
            boolean z16 = x8.f182599a;
            D(-1);
            zf1.r.a(nVar, pVar, "connect failed: failed to get wifi name");
            return;
        }
        if (str == null || !str.equals(strA)) {
            com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var2.idkeyStat(485L, 2L, 1L, false);
            g0Var2.c(11787, 2);
            d.i().e().f444539a = -2;
            boolean z17 = x8.f182599a;
            D(-2);
            zf1.r.a(nVar, pVar, "connect failed: not same wifi");
            return;
        }
        if (x8.K0(str2) || !zf1.l.E(str2)) {
            com.tencent.mm.plugin.report.service.g0 g0Var3 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var3.idkeyStat(485L, 3L, 1L, false);
            g0Var3.c(11787, 3);
            d.i().e().f444539a = -3;
            D(-3);
            zf1.r.a(nVar, pVar, "connect failed: not same gateway");
            return;
        }
        int i16 = Z;
        if (i16 > 0) {
            Z = i16 - 1;
            l(this.L, this.M);
            return;
        }
        d.i().e().f444539a = -5;
        D(-5);
        com.tencent.mm.plugin.report.service.g0 g0Var4 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var4.idkeyStat(485L, 4L, 1L, false);
        g0Var4.c(11787, 6);
    }
}

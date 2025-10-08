package com.tencent.mm.network;

import android.content.SharedPreferences;
import android.os.RemoteException;
import android.os.SystemClock;
import com.tencent.mars.Mars2;
import com.tencent.mars.comm.WakerLock;
import com.tencent.mars.mm.ConnectRecord;
import com.tencent.mars.mm.ConnectRecordSerializer;
import com.tencent.mars.mm.MMLogic;
import com.tencent.mars.mm.MMStnManager;
import com.tencent.mars.mm.NetworkIdInfo;
import com.tencent.mars.stn.StnLogic;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import nt0.r8;
import tq4.lf;
import tq4.uh;
import tq4.vg;
import tq4.wf;
import tq4.wg;
import tq4.yh;
import wq4.gi4;
import wq4.ji4;
import wq4.mk4;
import wq4.om;
import wq4.pm;
import wq4.pn3;
import wq4.qe6;
import wq4.qn3;
import wq4.rn3;
import wq4.sn3;
import wq4.yb;
import wq4.zb;

/* loaded from: classes11.dex */
public class g1 extends t implements f, s {
    public static String B = "";
    public static String C = "";

    /* renamed from: i */
    public final WakerLock f67859i;

    /* renamed from: m */
    public final long f67860m;

    /* renamed from: n */
    public final AccInfo f67861n;

    /* renamed from: o */
    public final a2 f67862o;

    /* renamed from: p */
    public final c2 f67863p;

    /* renamed from: t */
    public final q3 f67867t;

    /* renamed from: u */
    public final com.tencent.mm.storage.n2 f67868u;

    /* renamed from: v */
    public f1 f67869v;

    /* renamed from: w */
    public y f67870w;

    /* renamed from: x */
    public byte[] f67871x;

    /* renamed from: y */
    public e0 f67872y;

    /* renamed from: e */
    public int f67855e = 0;

    /* renamed from: f */
    public long f67856f = 0;

    /* renamed from: g */
    public long f67857g = 0;

    /* renamed from: h */
    public long f67858h = 0;

    /* renamed from: q */
    public long f67864q = 0;

    /* renamed from: r */
    public int f67865r = -1;

    /* renamed from: s */
    public int f67866s = 0;

    /* renamed from: z */
    public long f67873z = 0;
    public long A = 0;

    public g1(q3 q3Var) {
        this.f67859i = null;
        this.f67867t = q3Var == null ? new q3() : q3Var;
        this.f67861n = new AccInfo(this);
        WakerLock wakerLock = new WakerLock(u2.d(), "MicroMsg.MMAutoAuth");
        this.f67859i = wakerLock;
        this.f67860m = M();
        this.f67862o = new a2(this, wakerLock);
        this.f67863p = new c2(this, wakerLock);
        this.f67868u = new com.tencent.mm.storage.n2(com.tencent.mm.storage.z2.f184811a + "autoauth.cfg");
    }

    public static long M() {
        return ((com.tencent.mm.plugin.zero.t0) bv4.n0.c(com.tencent.mm.plugin.zero.t0.class)).o3();
    }

    public static void c(g1 g1Var, z0 z0Var, int i16, int i17, String str) {
        AccInfo accInfo = g1Var.f67861n;
        Objects.toString(accInfo);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMAutoAuth", "oreh doAutoAuth ticket:%s, login:%b", str, Boolean.valueOf(accInfo.isLogin()));
        com.tencent.mm.sdk.platformtools.m2.b();
        if (accInfo.isLogin() || u2.h().e() || u2.h().j(z0Var, g1Var.f67862o, g1Var.f67861n, 1, null) >= 0) {
            return;
        }
        g1Var.Q(3, -1, "");
    }

    public static int d(g1 g1Var, z0 z0Var, o0 o0Var, int i16) {
        ReqInfo reqInfoXe;
        g1Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMAutoAuth", "dkcgi sendImp rr.type:%d callback:%d", Integer.valueOf(i16), Integer.valueOf(o0Var.hashCode()));
        if (i16 == 126) {
            z0Var.getType();
            AccInfo accInfo = new AccInfo(g1Var);
            accInfo.f67773e = z0Var.getReqObj().getUserName();
            int iJ = u2.h().j(z0Var, o0Var, accInfo, 0, null);
            if (iJ < 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMAutoAuth", "register: net.send err", null);
                return iJ;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMAutoAuth", "register: netid=" + iJ, null);
            return iJ;
        }
        if (i16 == 252) {
            int iH = g1Var.h(z0Var, o0Var);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMAutoAuth", "summerauths MMFunc_SecManualAuth netId[%s]", Integer.valueOf(iH));
            return iH;
        }
        if (i16 == 701) {
            return g1Var.h(z0Var, o0Var);
        }
        z0Var.p6(240);
        try {
            reqInfoXe = z0Var.Xe(g1Var.f67861n.f67779n);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MMAutoAuth", th6, "nonauth exception.", new Object[0]);
        }
        if (reqInfoXe == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMAutoAuth", "nonauth: reqInfo empty.", null);
            return -1;
        }
        int iJ2 = u2.h().j(z0Var, o0Var, g1Var.f67861n, reqInfoXe.f67822q == 1 ? 1 : 0, reqInfoXe);
        if (iJ2 >= 0) {
            return iJ2;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMAutoAuth", "nonauth: in queue err", null);
        return iJ2;
    }

    public static void e(g1 g1Var, z0 z0Var, int i16, int i17) {
        if (g1Var.f67864q > 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j16 = g1Var.f67864q;
            if (60000 >= jElapsedRealtime - j16) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMAutoAuth", "getcert lastGetCertSucTime=%d, curtime=%d", Long.valueOf(j16), Long.valueOf(SystemClock.elapsedRealtime()));
                g1Var.Q(3, -1, "");
                return;
            }
        }
        if (u2.h().j(z0Var, g1Var.f67863p, g1Var.f67861n, 0, null) < 0) {
            g1Var.Q(3, -1, "");
        }
    }

    public static void g(g1 g1Var, int i16) {
        int i17;
        g1Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMAutoAuth", "cancel: netid=" + i16, null);
        if (i16 < 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMAutoAuth", "error netid < 0, " + i16, null);
            return;
        }
        n2 n2VarH = u2.h();
        n2VarH.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMNativeNetTaskAdapter", "stopTask netId=" + i16, null);
        int i18 = n2VarH.f67974a;
        if (i16 < 0 || i16 >= i18) {
            return;
        }
        synchronized (n2VarH.f67975b) {
            m2 m2Var = n2VarH.f67975b[i16];
            i17 = m2Var != null ? m2Var.f67961k : 0;
        }
        if (i17 != 0) {
            StnLogic.stopTask(i17);
        }
        synchronized (n2VarH.f67975b) {
            if (n2VarH.f67975b[i16] != null) {
                try {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMNativeNetTaskAdapter", "mmcgi stopTask outQueue: netId:%d hash:%d type:%d", Integer.valueOf(i17), Integer.valueOf(n2VarH.f67975b[i16].f67957g.getType()), Integer.valueOf(n2VarH.f67975b[i16].f67957g.c2()));
                    n2VarH.f67975b[i16] = null;
                } catch (RemoteException e16) {
                    boolean z16 = x8.f182599a;
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMNativeNetTaskAdapter", "exception:%s", c4.c(e16));
                }
            }
        }
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public void A() {
        StnLogic.stopSignalling();
    }

    @Override // com.tencent.mm.network.s
    public o B() {
        return this.f67861n;
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public void C(long j16, long j17) {
        StnLogic.setSignallingStrategy(j16, j17);
    }

    @Override // com.tencent.mm.network.v
    public void Ce(yh yhVar) {
        n2 n2VarH = u2.h();
        m2[] m2VarArr = n2VarH.f67975b;
        for (int i16 = 0; i16 < n2VarH.f67974a; i16++) {
            try {
                m2 m2Var = m2VarArr[i16];
                if (m2Var != null) {
                    m2Var.f67957g.getType();
                }
            } catch (RemoteException e16) {
                boolean z16 = x8.f182599a;
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMNativeNetTaskAdapter", "exception:%s, remove index:%d", c4.c(e16), Integer.valueOf(i16));
                m2VarArr[i16] = null;
            }
        }
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public void D(String str) {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMAutoAuth", "killPush %s", str);
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public synchronized int E(z0 z0Var, o0 o0Var, int i16) {
        try {
            z0Var.p6(235);
        } catch (RemoteException e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMAutoAuth", "getProfileEnabled exception:%s", c4.c(e16));
        }
        this.f67859i.lock(this.f67860m, "MMAutoAuth.send");
        return ((Integer) new r1(this, 3000L, -1, z0Var, o0Var, i16).a(this.f67867t)).intValue();
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public String[] E0(String str) {
        NetworkIdInfo networkId = MMLogic.getNetworkId(str);
        String[] strArr = new String[3];
        if (networkId != null) {
            byte[] bArr = networkId.networkId;
            if (bArr != null) {
                strArr[0] = new String(bArr);
            } else {
                strArr[0] = "";
            }
            byte[] bArr2 = networkId.ctx;
            if (bArr2 != null) {
                strArr[1] = new String(bArr2);
            } else {
                strArr[1] = "";
            }
            byte[] bArr3 = networkId.clientIp;
            if (bArr3 != null) {
                strArr[2] = new String(bArr3);
            } else {
                strArr[2] = "";
            }
        } else {
            strArr[0] = "";
            strArr[1] = "";
            strArr[2] = "";
        }
        return strArr;
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public String[] F() {
        AccInfo accInfo = this.f67861n;
        if (accInfo != null) {
            return accInfo.F();
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMAutoAuth", "accinfo is empty", null);
        return new String[2];
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public int F0(int i16) {
        return ((Integer) new n1(this, 2000L, null, i16).a(this.f67867t)).intValue();
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public long G() {
        return MMLogic.getMarsTimestamp();
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public byte[] H(int i16, int i17) {
        ConnectRecord[] recentConnectRecords = ((MMStnManager) Mars2.getContext().getManager(MMStnManager.class)).getRecentConnectRecords(i16, i17);
        if (recentConnectRecords != null && recentConnectRecords.length != 0) {
            try {
                return ConnectRecordSerializer.serialize(recentConnectRecords);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMAutoAuth", e16.getLocalizedMessage(), null);
            }
        }
        return null;
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public int I0(String str, int i16, int i17, List list) {
        return MMLogic.combineGetHostIps(str, i16, i17, (List<String>) list);
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public void J(boolean z16) {
        new s1(this, 3000L, -1, z16).a(this.f67867t);
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public void K(cx0.c cVar) {
        u2.g().f68028a = cVar;
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public void L() {
        MMLogic.clearMMtlsForbidenHostAndPsk();
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public void L0(String str) {
        MMLogic.setDebugHost(str);
    }

    @Override // com.tencent.mm.network.v
    public void Mc(y yVar) {
        this.f67870w = yVar;
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public void N(boolean z16) {
        MMLogic.switchProcessActiveState(z16);
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public void O(boolean z16) {
        MMLogic.forceUseV6(z16);
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public int O0(String str, int i16, long j16, String str2, String str3) {
        return ((Integer) new l1(this, 2000L, null, str, i16, j16, str2, str3).a(this.f67867t)).intValue();
    }

    public byte[] P() {
        byte[] bArr;
        AccInfo accInfo = this.f67861n;
        if (!accInfo.isLogin()) {
            return null;
        }
        uh uhVar = new uh();
        uhVar.f366676d = accInfo.f67779n;
        uhVar.f366673a = dv0.e2.f216291a.a();
        uhVar.f366674b = tq4.a.a(com.tencent.mm.sdk.platformtools.a3.f181960a);
        uhVar.f366675c = vs4.c.f385905a ? 1 : 2;
        NetworkIdInfo networkId = MMLogic.getNetworkId("synccheck");
        if (networkId == null || (bArr = networkId.networkId) == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMAutoAuth", "network id is empty", null);
        } else {
            Object[] objArr = new Object[2];
            objArr[0] = Integer.valueOf(bArr.length);
            byte[] bArr2 = networkId.ctx;
            objArr[1] = Integer.valueOf(bArr2 == null ? 0 : bArr2.length);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMAutoAuth", "getnetworkid, id length: %d, ctx length %d,", objArr);
            uhVar.f366678f = networkId.networkId;
            byte[] bArr3 = networkId.ctx;
            if (bArr3 != null) {
                uhVar.f366680h = bArr3;
                uhVar.f366679g = bArr3.length;
            } else {
                uhVar.f366679g = 0;
            }
        }
        try {
            byte[] protoBuf = uhVar.toProtoBuf();
            this.f67871x = uhVar.f366677e;
            return protoBuf;
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMAutoAuth", "exception:%s", c4.c(e16));
            return null;
        }
    }

    public final void Q(int i16, int i17, String str) {
        int i18;
        int i19 = i16;
        StringBuilder sb6 = new StringBuilder("summerauth handleAutoAuthFail inErrType=");
        sb6.append(i19);
        sb6.append(", inErrCode=");
        sb6.append(i17);
        sb6.append(", errMsg=");
        sb6.append(str);
        sb6.append(" stack=");
        boolean z16 = x8.f182599a;
        sb6.append(new c4());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMAutoAuth", sb6.toString(), null);
        int i26 = -3;
        if (i19 == 4 && (i17 == -106 || i17 == -3 || i17 == -5)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMAutoAuth", "summerauth handleAutoAuthFail autoauth errCode %s should be transfer to MM_ERR_AUTH_ANOTHERPLACE", Integer.valueOf(i17));
            i18 = -100;
        } else {
            i18 = i17;
        }
        if (i19 == 5 && i17 == -13) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMAutoAuth", "summerauth handleAutoAuthFail autoauth should not be return MM_ERR_SESSIONTIMEOUT trans to MM_ERR_PASSWORD", null);
            MMLogic.clearMMtlsForbidenHostAndPsk();
            ql3.f.INSTANCE.idkeyStat(148L, 42L, 1L, false);
            i19 = 4;
        } else {
            i26 = i18;
        }
        if ((i19 == 6 && i17 == -10001) || (i19 == 5 && i17 != -13)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMAutoAuth", "summerauth handleAutoAuthFail autoauth ENCODE ERROR check sp", null);
            SharedPreferences sharedPreferencesA = r8.a();
            String string = sharedPreferencesA.getString("_auth_key", "");
            String string2 = sharedPreferencesA.getString("server_id", "");
            if (x8.K0(string) && x8.K0(string2)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMAutoAuth", "summerauth handleAutoAuthFail autoauth ENCODE ERROR check sp aak and cookie null logout", null);
                ql3.f.INSTANCE.idkeyStat(148L, 52L, 1L, false);
                i26 = -104;
                i19 = 4;
            }
        }
        u2.h().b(i19, i26, str);
        if (i19 == 4) {
            if (i26 == -100 || i26 == -2023 || i26 == -205 || i26 == -213) {
                com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("auth_hold_prefs", 0).edit().putBoolean("auth_ishold", true).commit();
                reset();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:254:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x0289  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean R(java.lang.String r21) {
        /*
            Method dump skipped, instructions count: 944
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.network.g1.R(java.lang.String):boolean");
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public void R0() {
        StnLogic.startNetworkAnalysis();
    }

    /* JADX WARN: Removed duplicated region for block: B:196:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void S(int r31, int r32, int r33, java.lang.String r34, com.tencent.mm.network.z0 r35, byte[] r36, int r37) throws android.os.RemoteException {
        /*
            Method dump skipped, instructions count: 994
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.network.g1.S(int, int, int, java.lang.String, com.tencent.mm.network.z0, byte[], int):void");
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public String[] S0(boolean z16) {
        return MMLogic.getIPsString(z16);
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public void T(int i16) {
        MMLogic.setMMtlsRegion(i16);
    }

    @Override // com.tencent.mm.network.v
    public h0 Tg() {
        return u2.i();
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public int U() {
        return MMLogic.getMMtlsRegion();
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public boolean W() {
        return this.f67855e < 5;
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public void W0(int i16) {
        this.f67859i.lock(this.f67860m, String.format("MMAutoAuth.cancel,%d", Integer.valueOf(i16)));
        new p1(this, 1000L, null, i16).a(this.f67867t);
    }

    public void X(zb zbVar, final long j16, final y1 y1Var) {
        LinkedList linkedList;
        int i16;
        if (zbVar == null || zbVar.f415908d == 0 || (linkedList = zbVar.f415909e) == null || linkedList.size() == 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMAutoAuth", "ax host list is null", null);
            AccInfo accInfo = this.f67861n;
            accInfo.C = true;
            accInfo.e();
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMAutoAuth", "ax host list size [%d] scene [%s]", Integer.valueOf(zbVar.f415908d), y1Var.toString());
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        final LinkedList linkedList2 = zbVar.f415909e;
        AccInfo accInfo2 = this.f67861n;
        int size = linkedList2.size();
        long j17 = accInfo2.f67777i;
        if (j16 != j17) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AccInfo", "setAxAuthRequestingCount timestamp mismatch, need:%s, income:%s", Long.valueOf(j17), Long.valueOf(j16));
        } else {
            synchronized (accInfo2) {
                accInfo2.f67788w = size;
            }
        }
        if (linkedList2.isEmpty()) {
            AccInfo accInfo3 = this.f67861n;
            accInfo3.C = true;
            accInfo3.e();
        }
        Iterator it = linkedList2.iterator();
        while (true) {
            i16 = 0;
            if (!it.hasNext()) {
                break;
            }
            yb ybVar = (yb) it.next();
            sn3 sn3Var = ybVar.f415072f;
            if (sn3Var != null) {
                try {
                    this.f67861n.K0(ybVar.f415070d, true, j16);
                    this.f67861n.c(ybVar.f415070d, sn3Var.toByteArray());
                } catch (IOException e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MMAutoAuth", e16, "", new Object[0]);
                }
            }
            Y(arrayList, arrayList2, arrayList3, sn3Var);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMAutoAuth", "after parse ax host list size [%d]", Integer.valueOf(arrayList.size()));
        if (arrayList.size() > 0) {
            String[] strArr = new String[arrayList.size()];
            String[] strArr2 = new String[arrayList2.size()];
            int[] iArr = new int[arrayList3.size()];
            arrayList.toArray(strArr);
            arrayList2.toArray(strArr2);
            Iterator it5 = arrayList3.iterator();
            while (it5.hasNext()) {
                iArr[i16] = ((Integer) arrayList3.get(((Integer) it5.next()).intValue())).intValue();
                i16++;
            }
            this.f67859i.lock(this.f67860m, "MMAutoAuth.addHostInfo");
            new k1(this, 1000L, null, strArr, strArr2, iArr).a(this.f67867t);
        }
        boolean zL = qy1.d.g().l("clicfg_a2auth_run_sub_process", true, true, true);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMAutoAuth", "is_a2auth_run_sub_process %b", Boolean.valueOf(zL));
        if (zL) {
            new q3("AxAuthScene").post(new Runnable() { // from class: com.tencent.mm.network.g1$$b
                @Override // java.lang.Runnable
                public final void run() {
                    this.f67876d.i(j16, y1Var, linkedList2);
                }
            });
        } else {
            i(j16, y1Var, linkedList2);
        }
    }

    public final void Y(List list, List list2, List list3, sn3 sn3Var) {
        LinkedList linkedList;
        if (sn3Var == null || (linkedList = sn3Var.f410043e) == null || linkedList.size() == 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMAutoAuth", "host list size is zero", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMAutoAuth", "autoauth parse hostlist size [%d]", Integer.valueOf(linkedList.size()));
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            pn3 pn3Var = (pn3) it.next();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMAutoAuth", "parse hostlist host org:%s sub:%s", pn3Var.f407528d, pn3Var.f407529e);
            list.add(pn3Var.f407528d);
            list2.add(pn3Var.f407529e);
            list3.add(Integer.valueOf(pn3Var.f407530f));
            if (pn3Var.f407528d.equals(k.f67919a)) {
                C = pn3Var.f407529e;
            }
        }
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public void Y0(String str, String str2, int[] iArr, int[] iArr2) {
        this.f67859i.lock(this.f67860m, "MMAutoAuth.setIDCHostInfo");
        List<wg> listD = wg.d(str2);
        List<wg> listD2 = wg.d(str);
        ((LinkedList) listD2).size();
        ((LinkedList) listD).size();
        HashMap map = new HashMap();
        for (wg wgVar : listD) {
            ArrayList arrayList = (ArrayList) map.get(wgVar.f366693d);
            if (arrayList == null) {
                arrayList = new ArrayList();
                map.put(wgVar.f366693d, arrayList);
            }
            arrayList.add(wgVar.f366692c);
        }
        HashMap map2 = new HashMap();
        for (wg wgVar2 : listD2) {
            ArrayList arrayList2 = (ArrayList) map2.get(wgVar2.f366693d);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                map2.put(wgVar2.f366693d, arrayList2);
            }
            arrayList2.add(wgVar2.f366692c);
        }
        new t1(this, 3000L, -1, map, iArr2, map2, iArr).a(this.f67867t);
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public void a0(String[] strArr, String[] strArr2, int[] iArr) {
        this.f67859i.lock(this.f67860m, "MMAutoAuth.setHostInfo");
        if (strArr2 != null && strArr2.length > 0) {
            AccInfo accInfo = this.f67861n;
            synchronized (accInfo.f67789x) {
                accInfo.f67789x.clear();
            }
            for (String str : strArr2) {
                AccInfo accInfo2 = this.f67861n;
                byte[] bytes = str.getBytes();
                synchronized (accInfo2.f67789x) {
                    accInfo2.f67789x.add(new String(bytes));
                }
            }
        }
        new j1(this, 1000L, null, strArr, strArr2, iArr).a(this.f67867t);
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public int ackActionNotify(String str, long j16, int i16) {
        return MMLogic.ackActionNotify(str, j16, i16);
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public void addMMNetCommonCallback(b0 b0Var) {
        MMLogic.addMMNetCommonCallback(b0Var);
    }

    public final boolean b0(String str, String str2, int i16) {
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(str == null ? -1 : str.length());
        objArr[1] = Integer.valueOf(i16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMAutoAuth", "summerauths saveAAKAndCookieToSp aak[%s] uin[%s]", objArr);
        com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("auth_hold_prefs", 0).edit().remove("auth_ishold").commit();
        SharedPreferences sharedPreferences = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("auth_info_key_prefs", 4);
        boolean z16 = sharedPreferences.getBoolean("key_auth_info_prefs_created", false);
        int i17 = sharedPreferences.getInt("key_auth_update_version", 0);
        int i18 = sharedPreferences.getInt("_auth_uin", 0);
        String string = sharedPreferences.getString("_auth_key", "");
        String string2 = sharedPreferences.getString("server_id", "");
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putBoolean("key_auth_info_prefs_created", true);
        editorEdit.putInt("key_auth_update_version", lf.f366626g);
        editorEdit.putInt("_auth_uin", i16);
        editorEdit.putString("_auth_key", str);
        editorEdit.putString("server_id", str2);
        if (!editorEdit.commit()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMAutoAuth", "summerauth save aak & id commit failed 1th!", null);
            ql3.f fVar = ql3.f.INSTANCE;
            fVar.idkeyStat(148L, 36L, 1L, false);
            if (!editorEdit.commit()) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMAutoAuth", "summerauth save aak & id commit failed 2nd!", null);
                fVar.idkeyStat(148L, 37L, 1L, false);
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMAutoAuth", "summerauth save aak & id commit failed 2th so ret false old vs new vs input create[%b, %b, %b] version[%d, %d, %d], uin[%d, %d, %d], aak[%s, %s, %s], cookie[%s, %s, %s]", Boolean.valueOf(z16), Boolean.valueOf(sharedPreferences.getBoolean("key_auth_info_prefs_created", false)), Boolean.TRUE, Integer.valueOf(i17), Integer.valueOf(sharedPreferences.getInt("key_auth_update_version", 0)), Integer.valueOf(lf.f366626g), Integer.valueOf(i18), Integer.valueOf(sharedPreferences.getInt("_auth_uin", 0)), Integer.valueOf(i16), string, sharedPreferences.getString("_auth_key", ""), str, string2, sharedPreferences.getString("server_id", ""), str2);
                com.tencent.mm.sdk.platformtools.m2.b();
                return false;
            }
        }
        boolean z17 = sharedPreferences.getBoolean("key_auth_info_prefs_created", false);
        int i19 = sharedPreferences.getInt("key_auth_update_version", 0);
        int i26 = sharedPreferences.getInt("_auth_uin", 0);
        String string3 = sharedPreferences.getString("_auth_key", "");
        String string4 = sharedPreferences.getString("server_id", "");
        if (!z17 || i19 != lf.f366626g || i26 != i16 || !string3.equals(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMAutoAuth", "summerauth save aak & id commit failed check not equal so ret false old vs new vs input create[%b, %b, %b] version[%d, %d, %d], uin[%d, %d, %d], aak[%s, %s, %s], cookie[%s, %s, %s]", Boolean.valueOf(z16), Boolean.valueOf(z17), Boolean.TRUE, Integer.valueOf(i17), Integer.valueOf(i19), Integer.valueOf(lf.f366626g), Integer.valueOf(i18), Integer.valueOf(i26), Integer.valueOf(i16), string, string3, str, string2, string4, str2);
            com.tencent.mm.sdk.platformtools.m2.b();
            return false;
        }
        if (!string4.equals(str2)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMAutoAuth", "summerauth save aak & id commit failed check not equal so ret false old vs new vs input create[%b, %b, %b] version[%d, %d, %d], uin[%d, %d, %d], aak[%s, %s, %s], cookie[%s, %s, %s]", Boolean.valueOf(z16), Boolean.valueOf(z17), Boolean.TRUE, Integer.valueOf(i17), Integer.valueOf(i19), Integer.valueOf(lf.f366626g), Integer.valueOf(i18), Integer.valueOf(i26), Integer.valueOf(i16), string, string3, str, string2, string4, str2);
            com.tencent.mm.sdk.platformtools.m2.b();
            return false;
        }
        com.tencent.mm.storage.n2 n2Var = this.f67868u;
        synchronized (n2Var) {
            n2Var.f183642h = true;
        }
        this.f67868u.f(1, Integer.valueOf(lf.f366626g));
        this.f67868u.f(2, Integer.valueOf(i16));
        this.f67868u.f(3, str);
        this.f67868u.f(4, str2);
        com.tencent.mm.storage.n2 n2Var2 = this.f67868u;
        synchronized (n2Var2) {
            n2Var2.f183642h = false;
            n2Var2.j();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMAutoAuth", "summerauth save aak & id ok old vs new vs input[%b, %b, %b, %b] version[%d, %d, %d. %d], uin[%d, %d, %d, %d], aak[%s, %s, %s, %s], cookie[%s, %s, %s, %s]", Boolean.valueOf(z16), Boolean.valueOf(z17), Boolean.TRUE, Boolean.valueOf(!this.f67868u.f183638d), Integer.valueOf(i17), Integer.valueOf(i19), Integer.valueOf(lf.f366626g), (Integer) this.f67868u.a(1), Integer.valueOf(i18), Integer.valueOf(i26), Integer.valueOf(i16), (Integer) this.f67868u.a(2), string, string3, str, (String) this.f67868u.a(3), string2, string4, str2, (String) this.f67868u.a(4));
        return true;
    }

    public boolean c0() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j16 = this.f67857g;
        if (90000 >= jElapsedRealtime - j16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMAutoAuth", "auto limit lastSessionTimeout=%d, curtime=%d", Long.valueOf(j16), Long.valueOf(SystemClock.elapsedRealtime()));
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMAutoAuth", "sessionTimeOut", null);
        this.f67857g = SystemClock.elapsedRealtime();
        AccInfo accInfo = this.f67861n;
        accInfo.z(new byte[0], new byte[0], new byte[0], accInfo.f67779n, 0L);
        this.f67861n.Z();
        return true;
    }

    public void d0(String str, String str2) {
        if (x8.K0(str) || x8.N0(new String[0])) {
            return;
        }
        new w1(this, 1000L, null, str, str2).a(this.f67867t);
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public void d1(boolean z16) {
        MMLogic.setMmtlsCtrlInfo(z16);
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public int doLiveSpeedTest(String str, int i16, int i17, int i18, int i19, byte[] bArr, byte[] bArr2, c1 c1Var) {
        return MMLogic.doLiveSpeedTest(str, i16, i17, i18, i19, bArr, bArr2, c1Var);
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public void e0() {
        com.tencent.mm.sdk.platformtools.m2.b();
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public void f0(boolean z16) {
        MMLogic.reportV6Status(z16);
    }

    public void finalize() throws Throwable {
        reset();
        super.finalize();
    }

    public void g0(String str, String str2, String str3, String str4) {
        this.f67859i.lock(this.f67860m, "MMAutoAuth.setFixedHost");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMAutoAuth", "dkidc setFixedHost debug short:%s:%s long:%s:%s", str, str2, str3, str4);
        if (x8.K0(str) || x8.K0(str3)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMAutoAuth", "dkidc setFixedHost FAILED ! check assist", null);
        } else {
            new u1(this, 3000L, -1, str, str2, str3, str4).a(this.f67867t);
        }
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public void g1(String str, String str2, int i16) {
        MMLogic.setCgiDebugIP(str, str2, i16);
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public int getHostByName(String str, List list) {
        return MMLogic.getHostByName(str, list);
    }

    public final int h(z0 z0Var, o0 o0Var) {
        if (u2.h().e()) {
            return -1;
        }
        wf reqObj = z0Var.getReqObj();
        AccInfo accInfo = new AccInfo(this);
        accInfo.f67773e = reqObj.getUserName();
        int iJ = u2.h().j(z0Var, o0Var, accInfo, 0, null);
        if (iJ < 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMAutoAuth", "auth: net.send err", null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMAutoAuth", "auth: netid=" + iJ, null);
        }
        return iJ;
    }

    public final void h0(byte[] bArr, long j16) {
        String str;
        LinkedList linkedList;
        LinkedList linkedList2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMAutoAuth", "newreg parseHostInfo", null);
        try {
            mk4 mk4Var = new mk4();
            mk4Var.parseFrom(bArr);
            ql3.f.INSTANCE.idkeyStat(148L, 23L, 1L, false);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMAutoAuth", "newreg start to parse main hostlist", null);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            Y(arrayList, arrayList2, arrayList3, mk4Var.A);
            int size = arrayList.size();
            String[] strArr = new String[size];
            String[] strArr2 = new String[arrayList2.size()];
            int[] iArr = new int[arrayList3.size()];
            arrayList.toArray(strArr);
            arrayList2.toArray(strArr2);
            Iterator it = arrayList3.iterator();
            int i16 = 0;
            while (it.hasNext()) {
                iArr[i16] = ((Integer) arrayList3.get(((Integer) it.next()).intValue())).intValue();
                i16++;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMAutoAuth", "after parse main host list size [%d]", Integer.valueOf(size));
            a0(strArr, strArr2, iArr);
            LinkedList linkedList3 = new LinkedList();
            pm pmVar = mk4Var.f404978p;
            if (pmVar != null && (linkedList2 = pmVar.f407456h) != null) {
                Iterator it5 = linkedList2.iterator();
                while (it5.hasNext()) {
                    om omVar = (om) it5.next();
                    com.tencent.mm.protobuf.g gVar = omVar.f406669g;
                    linkedList3.add(new wg(omVar.f406666d, omVar.f406668f.i(), omVar.f406667e, gVar != null ? gVar.i() : ""));
                    omVar.f406668f.i();
                }
            }
            String strC = wg.c(linkedList3);
            LinkedList linkedList4 = new LinkedList();
            pm pmVar2 = mk4Var.f404978p;
            if (pmVar2 != null && (linkedList = pmVar2.f407455g) != null) {
                Iterator it6 = linkedList.iterator();
                while (it6.hasNext()) {
                    om omVar2 = (om) it6.next();
                    com.tencent.mm.protobuf.g gVar2 = omVar2.f406669g;
                    linkedList4.add(new wg(omVar2.f406666d, omVar2.f406668f.i(), omVar2.f406667e, gVar2 != null ? gVar2.i() : ""));
                    omVar2.f406668f.i();
                }
            }
            String strC2 = wg.c(linkedList4);
            gi4 gi4Var = mk4Var.f404982t;
            vg vgVarB = (gi4Var == null || (str = gi4Var.f399948d) == null) ? null : wg.b(str);
            if (vgVarB != null) {
                vgVarB.getClass();
                Y0(strC, strC2, null, vgVarB.f366682a);
            }
            zb zbVar = mk4Var.R;
            if (zbVar.f415908d > 0 && !zbVar.f415909e.isEmpty()) {
                X(mk4Var.R, j16, y1.REG);
                return;
            }
            tq4.b bVar = new tq4.b(0, -1, -1, -1, -1, -1, "");
            ql3.f.INSTANCE.e(32791, bVar.b(), true, true);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMAutoAuth", "AxAuth Report %s", bVar.a());
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMAutoAuth", e16.getLocalizedMessage(), null);
        }
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public void h1(String str, String str2, String str3) {
        MMLogic.setNetIdAndIsp(str, str2, str3);
    }

    public final void i(long j16, final y1 y1Var, final LinkedList linkedList) {
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            final yb ybVar = (yb) it.next();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMAutoAuth", "axauth start. cgi:%s id:%d", ybVar.f415075i, Integer.valueOf(ybVar.f415073g));
            int i16 = ybVar.f415070d;
            int iDoScene = new dv0.d0(i16, ybVar.f415073g, ybVar.f415075i, i16, ybVar.f415071e, ybVar.f415074h.f405660f.f181696a, 0, j16).doScene(this, new com.tencent.mm.modelbase.u0() { // from class: com.tencent.mm.network.g1$$c
                @Override // com.tencent.mm.modelbase.u0
                public final void onSceneEnd(int i17, int i18, String str, com.tencent.mm.modelbase.n1 n1Var) {
                    if (y1Var == y1.REG) {
                        int size = linkedList.size();
                        yb ybVar2 = ybVar;
                        tq4.b bVar = new tq4.b(size, 0, i18, i17, ybVar2.f415070d, ybVar2.f415073g, ybVar2.f415075i);
                        ql3.f.INSTANCE.e(32791, bVar.b(), true, true);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMAutoAuth", "AxAuth Report %s", bVar.a());
                    }
                }
            });
            if (iDoScene < 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMAutoAuth", "send axauth fail", null);
                this.f67861n.K0(ybVar.f415070d, false, j16);
                if (y1Var == y1.REG) {
                    tq4.b bVar = new tq4.b(linkedList.size(), iDoScene, -1, -1, ybVar.f415070d, ybVar.f415073g, ybVar.f415075i);
                    ql3.f.INSTANCE.e(32791, bVar.b(), true, true);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMAutoAuth", "AxAuth Report %s", bVar.a());
                }
            }
        }
    }

    public final void i0(byte[] bArr, long j16) {
        LinkedList linkedList;
        String str;
        LinkedList linkedList2;
        LinkedList linkedList3;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMAutoAuth", "autoauth parseHostInfo", null);
        if (bArr == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMAutoAuth", "null == response", null);
            return;
        }
        qe6 qe6Var = new qe6();
        try {
            qe6Var.parseFrom(bArr);
            int i16 = qe6Var.f408225d;
            if ((i16 & 4) != 0) {
                ql3.f.INSTANCE.idkeyStat(148L, 23L, 1L, false);
                ji4 ji4Var = qe6Var.f408228g;
                if (ji4Var != null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMAutoAuth", "autoauth start to parse main hostlist", null);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    Y(arrayList, arrayList2, arrayList3, ji4Var.f402402d);
                    int size = arrayList.size();
                    String[] strArr = new String[size];
                    String[] strArr2 = new String[arrayList2.size()];
                    int[] iArr = new int[arrayList3.size()];
                    arrayList.toArray(strArr);
                    arrayList2.toArray(strArr2);
                    Iterator it = arrayList3.iterator();
                    int i17 = 0;
                    while (it.hasNext()) {
                        iArr[i17] = ((Integer) arrayList3.get(((Integer) it.next()).intValue())).intValue();
                        i17++;
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMAutoAuth", "after parse main host list size [%d]", Integer.valueOf(size));
                    a0(strArr, strArr2, iArr);
                    LinkedList linkedList4 = new LinkedList();
                    pm pmVar = ji4Var.f402404f;
                    if (pmVar != null && (linkedList3 = pmVar.f407456h) != null) {
                        Iterator it5 = linkedList3.iterator();
                        while (it5.hasNext()) {
                            om omVar = (om) it5.next();
                            com.tencent.mm.protobuf.g gVar = omVar.f406669g;
                            linkedList4.add(new wg(omVar.f406666d, omVar.f406668f.i(), omVar.f406667e, gVar != null ? gVar.i() : ""));
                            omVar.f406668f.i();
                        }
                    }
                    String strC = wg.c(linkedList4);
                    LinkedList linkedList5 = new LinkedList();
                    pm pmVar2 = ji4Var.f402404f;
                    if (pmVar2 != null && (linkedList2 = pmVar2.f407455g) != null) {
                        Iterator it6 = linkedList2.iterator();
                        while (it6.hasNext()) {
                            om omVar2 = (om) it6.next();
                            com.tencent.mm.protobuf.g gVar2 = omVar2.f406669g;
                            linkedList5.add(new wg(omVar2.f406666d, omVar2.f406668f.i(), omVar2.f406667e, gVar2 != null ? gVar2.i() : ""));
                            omVar2.f406668f.i();
                        }
                    }
                    String strC2 = wg.c(linkedList5);
                    gi4 gi4Var = ji4Var.f402403e;
                    vg vgVarB = (gi4Var == null || (str = gi4Var.f399948d) == null) ? null : wg.b(str);
                    if (vgVarB != null) {
                        Y0(strC, strC2, null, vgVarB.f366682a);
                    }
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMAutoAuth", "summerauth updateProfile networksect not set!", null);
            }
            rn3 rn3Var = qe6Var.f408230i;
            AccInfo accInfo = this.f67861n;
            if (rn3Var == null || (linkedList = rn3Var.f409181e) == null || rn3Var.f409180d == 0 || linkedList.size() <= 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMAutoAuth", "handleHostAlgo ignore. empty list", null);
            } else {
                accInfo.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AccInfo", "cleanMainHostAlgo", null);
                accInfo.f67790y.clear();
                Iterator it7 = linkedList.iterator();
                while (it7.hasNext()) {
                    qn3 qn3Var = (qn3) it7.next();
                    accInfo.d(qn3Var.f408407d, qn3Var.f408408e);
                }
            }
            if ((i16 & 8) != 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMAutoAuth", "autoauth start to parse ax hostlist", null);
                X(qe6Var.f408229h, j16, y1.AUTH);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMAutoAuth", "autoauth no need parse ax hostlist", null);
                accInfo.C = true;
                accInfo.e();
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMAutoAuth", e16.getLocalizedMessage(), null);
        }
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public void i1(boolean z16) {
        com.tencent.mm.sdk.platformtools.k2.i(com.tencent.mm.sdk.platformtools.a3.f181960a);
    }

    public void j(int i16, int i17, String str, z0 z0Var, byte[] bArr, int i18) {
        try {
            S(0, i16, i17, str, z0Var, bArr, i18);
        } catch (RemoteException e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMAutoAuth", "exception:%s", c4.c(e16));
        }
    }

    public void j0(String str, String str2) {
        if (x8.K0(str) && x8.K0(str2)) {
            return;
        }
        new v1(this, 1000L, null, str, str2).a(this.f67867t);
    }

    @Override // com.tencent.mm.network.s
    public h0 j1() {
        return null;
    }

    public void k() {
        this.f67859i.lock(this.f67860m, "MMAutoAuth.forceUpdateHostCache");
        new x1(this, 3000L, -1).a(this.f67867t);
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public void l0(String str) {
        B = str;
    }

    @Override // com.tencent.mm.network.v
    public void mc(f1 f1Var) {
        this.f67869v = f1Var;
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public String q0() {
        return MMLogic.getIspId();
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public void removeMMNetCommonCallback(b0 b0Var) {
        MMLogic.removeMMNetCommonCallback(b0Var);
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public void reset() {
        this.f67859i.lock(this.f67860m, "MMAutoAuth.reset");
        new q1(this, 1000L, null).a(this.f67867t);
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public String s0() {
        return MMLogic.getNetworkServerIp();
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public void simpleTestCommand(String str) {
        MMLogic.simpleTestCommand(str);
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public int t0(String str, boolean z16, List list) {
        return MMLogic.getSnsIpsForSceneWithHostName(list, str, z16);
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public void u() {
        StnLogic.makesureLongLinkConnected();
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public void v(String str) {
        this.f67859i.lock(this.f67860m, "MMAutoAuth.ipxxStatistics");
        new h1(this, 1000L, null, str).a(this.f67867t);
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public void w(String str) {
        MMLogic.reportFailIp(str);
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public void x(boolean z16) {
        if (com.tencent.mm.sdk.event.d.f181880d == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMAutoAuth", "loginevent but eventpool null, event:" + z16, null);
        }
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public int y(int[] iArr, boolean z16, long j16, int i16, int i17, String str, String str2, String str3) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMAutoAuth", "uploadLog triggered, timespans: %s, isLogin: %s, uin: %s, beginHour: %s, endHour: %s, commextraInfo: %s, prefix: %s, suffix: %s", Arrays.toString(iArr), Boolean.valueOf(z16), Long.valueOf(j16), Integer.valueOf(i16), Integer.valueOf(i17), str, str2, str3);
        return ((Integer) new m1(this, 2000L, null, i16, i17, iArr, z16, j16, str, str2, str3).a(this.f67867t)).intValue();
    }

    @Override // com.tencent.mm.network.v, com.tencent.mm.network.s
    public void y0() {
        StnLogic.keepSignalling();
    }

    @Override // com.tencent.mm.network.v
    public void zf(e0 e0Var) {
        this.f67872y = e0Var;
    }

    @Override // com.tencent.mm.network.v
    /* renamed from: B */
    public r mo99B() {
        return this.f67861n;
    }
}

package hg1;

import android.os.Looper;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.pointers.PByteArray;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes14.dex */
public abstract class i extends n1 {

    /* renamed from: i */
    public static h f261353i;

    /* renamed from: m */
    public static e f261354m;

    /* renamed from: s */
    public static int f261360s;

    /* renamed from: t */
    public static g f261361t;

    /* renamed from: d */
    public int f261362d = 0;

    /* renamed from: e */
    public PByteArray f261363e = new PByteArray();

    /* renamed from: f */
    public static final Map f261350f = new HashMap();

    /* renamed from: g */
    public static final ConcurrentHashMap f261351g = new ConcurrentHashMap();

    /* renamed from: h */
    public static final q3 f261352h = new q3(Looper.getMainLooper());

    /* renamed from: n */
    public static int f261355n = -1;

    /* renamed from: o */
    public static i0 f261356o = null;

    /* renamed from: p */
    public static s0 f261357p = null;

    /* renamed from: q */
    public static k0 f261358q = null;

    /* renamed from: r */
    public static o0 f261359r = null;

    static {
        boolean z16 = x8.f182599a;
        f261360s = new Random(System.currentTimeMillis()).nextInt(1147483648);
        f261361t = null;
    }

    public static void K(int i16) {
        s0 s0Var = f261357p;
        if (s0Var != null) {
            long j16 = i16;
            s0Var.f261424c += j16;
            s0Var.f261426e += j16;
        }
    }

    public static void L(int i16, u0 u0Var) {
        Map map = f261350f;
        synchronized (map) {
            if (!((HashMap) map).containsKey(Integer.valueOf(i16))) {
                ((HashMap) map).put(Integer.valueOf(i16), new HashSet());
            }
            if (!((Set) ((HashMap) map).get(Integer.valueOf(i16))).contains(u0Var)) {
                ((Set) ((HashMap) map).get(Integer.valueOf(i16))).add(u0Var);
            }
        }
    }

    public static void M(boolean z16, int i16, int i17, byte[] bArr) throws Exception {
        String str;
        ConcurrentHashMap concurrentHashMap = f261351g;
        i iVar = concurrentHashMap.containsKey(Integer.valueOf(i16)) ? (i) concurrentHashMap.remove(Integer.valueOf(i16)) : null;
        if (z16) {
            if (bArr == null) {
                str = "null";
            } else {
                try {
                    str = new String(bArr);
                } catch (Exception unused) {
                }
            }
            m2.s("MicroMsg.BackupBaseScene", "callback error buf content : ".concat(str), null);
            f261352h.post(new b(z16, i17, bArr, i16));
            return;
        }
        i0 i0Var = f261356o;
        if (i0Var != null) {
            i0Var.c();
        }
        if (iVar != null) {
            try {
                if (bArr == null) {
                    throw new Exception("buf is null");
                }
                iVar.S().parseFrom(bArr);
                iVar.U(i16);
                return;
            } catch (Exception e16) {
                iVar.N(3, -1, "buf to resq fail");
                m2.n("MicroMsg.BackupBaseScene", e16, "%s ", e16.toString());
                return;
            }
        }
        m2.j("MicroMsg.BackupBaseScene", "notify scene null type:%d", Integer.valueOf(i17));
        if (i17 != 16) {
            m2.j("MicroMsg.BackupBaseScene", "notify seq:%d, type:%d", Integer.valueOf(i16), Integer.valueOf(i17));
            f261352h.post(new b(z16, i17, bArr, i16));
            return;
        }
        synchronized (concurrentHashMap) {
            Iterator it = new HashSet(concurrentHashMap.keySet()).iterator();
            while (it.hasNext()) {
                Integer num = (Integer) it.next();
                ConcurrentHashMap concurrentHashMap2 = f261351g;
                i iVar2 = (i) concurrentHashMap2.get(num);
                if (iVar2 != null) {
                    iVar2.getType();
                }
                if (iVar2 != null && iVar2.getType() == 15) {
                    int iIntValue = num.intValue();
                    if (concurrentHashMap2.containsKey(Integer.valueOf(iIntValue))) {
                    }
                    try {
                        iVar2.S().parseFrom(bArr);
                        iVar2.U(i16);
                    } catch (Exception e17) {
                        iVar2.N(3, -1, "buf to tagResp fail");
                        m2.n("MicroMsg.BackupBaseScene", e17, "buf to tagResp error, type[%d], errMsg:%s ", Integer.valueOf(iVar2.getType()), e17.toString());
                    }
                }
            }
        }
    }

    public static void O() {
        m2.j("MicroMsg.BackupBaseScene", "BackupBaseScene clear.", null);
        ConcurrentHashMap concurrentHashMap = f261351g;
        synchronized (concurrentHashMap) {
            concurrentHashMap.clear();
        }
        Map map = f261350f;
        synchronized (map) {
            ((HashMap) map).clear();
        }
    }

    public static String Q() {
        s0 s0Var = f261357p;
        if (s0Var == null) {
            return "";
        }
        float fCurrentTimeMillis = (s0Var.f261425d / (System.currentTimeMillis() + s0Var.f261431j)) * 1000;
        long j16 = s0Var.f261430i;
        long j17 = j16 - s0Var.f261425d;
        long j18 = s0Var.f261423b;
        if (j18 < 1 || j17 < 0) {
            m2.j("MicroMsg.BackupSpeedCalculator", "getBackupRemainTime totalSize:%d, receiveDataSize:%d, backupSpeed:%d", Long.valueOf(j16), Long.valueOf(s0Var.f261425d), Long.valueOf(s0Var.f261423b));
            return a3.k(R.string.a7k, 1);
        }
        long j19 = fCurrentTimeMillis > 1.0f ? (long) (j17 / fCurrentTimeMillis) : j17 / j18;
        m2.j("MicroMsg.BackupSpeedCalculator", "getBackupRemainTime totalSize:%d, receiveDataSize:%d, backupSpeed:%d, speed:%f, sec:%d, transferTime:%d", Long.valueOf(j16), Long.valueOf(s0Var.f261425d), Long.valueOf(s0Var.f261423b), Float.valueOf(fCurrentTimeMillis), Long.valueOf(j19), Long.valueOf(s0Var.f261431j));
        if (j19 >= 3600) {
            return a3.k(R.string.a7j, Integer.valueOf((int) Math.floor(j19 / 3600.0d)), Integer.valueOf((int) Math.ceil((j19 % 3600) / 60)));
        }
        if (j19 < 60) {
            j19 = 60;
        }
        return a3.k(R.string.a7k, Integer.valueOf((int) Math.ceil(j19 / 60.0d)));
    }

    public static String T() {
        String strH0;
        s0 s0Var = f261357p;
        if (s0Var == null) {
            return "0B";
        }
        long j16 = s0Var.f261423b;
        if ((j16 >> 30) > 0) {
            strH0 = x8.d0(j16, 100.0d);
        } else if ((j16 >> 20) > 0) {
            strH0 = x8.h0(j16, 100.0d);
        } else if ((j16 >> 9) > 0) {
            strH0 = "" + Math.round(j16 / 1024.0f) + " KB";
        } else {
            strH0 = "" + j16 + " B";
        }
        m2.j("MicroMsg.BackupSpeedCalculator", "getBackupSpeed[%s]", strH0);
        return strH0;
    }

    public static void V(int i16, u0 u0Var) {
        Map map = f261350f;
        synchronized (map) {
            try {
            } catch (Exception e16) {
                m2.n("MicroMsg.BackupBaseScene", e16, "removeSceneEndListener failed", new Object[0]);
            }
            if (((HashMap) map).get(Integer.valueOf(i16)) != null) {
                ((Set) ((HashMap) map).get(Integer.valueOf(i16))).remove(u0Var);
            }
        }
    }

    public static boolean W(byte[] bArr, int i16) {
        PByteArray pByteArray = new PByteArray();
        synchronized (f261351g) {
            int i17 = f261360s;
            f261360s = i17 + 1;
            dg1.f.a(bArr, i17, (short) i16, pByteArray, f261355n);
            e eVar = f261354m;
            if (eVar != null) {
                eVar.a(i17, pByteArray.value, i16);
            }
            m2.j("MicroMsg.BackupBaseScene", "sendBuf sendSeq[%d], type[%d], buflen[%d]", Integer.valueOf(i17), Integer.valueOf(i16), Integer.valueOf(pByteArray.value.length));
        }
        return true;
    }

    public static boolean X(byte[] bArr, int i16, int i17) {
        PByteArray pByteArray = new PByteArray();
        dg1.f.a(bArr, i17, (short) i16, pByteArray, f261355n);
        e eVar = f261354m;
        if (eVar == null) {
            return true;
        }
        eVar.a(i17, pByteArray.value, i16);
        return true;
    }

    public static void Y() {
        if (f261358q == null) {
            f261358q = new k0();
        }
        k0 k0Var = f261358q;
        k0Var.getClass();
        try {
            m2.j("MicroMsg.BackupLogManager", "start", null);
            k0.f261382c = 0L;
            k0.f261383d = 0L;
            k0.f261384e = 0L;
            k0.f261385f = 0L;
            e4 e4Var = k0Var.f261387b;
            if (e4Var != null) {
                e4Var.d();
                k0Var.f261387b = null;
            }
            boolean z16 = x8.f182599a;
            long jCurrentTimeMillis = System.currentTimeMillis();
            k0.f261382c = jCurrentTimeMillis;
            k0.f261384e = k0Var.a(jCurrentTimeMillis);
        } catch (Exception e16) {
            m2.n("MicroMsg.BackupLogManager", e16, "start exception", new Object[0]);
        }
    }

    public static void Z(n0 n0Var) {
        o0 o0Var = f261359r;
        if (o0Var == null) {
            m2.j("MicroMsg.BackupBaseScene", "startBackupReconnectHandler, no old backupReconnectHandler is stopped, new one.", null);
        } else {
            if (!o0Var.f261402c) {
                m2.e("MicroMsg.BackupBaseScene", "startBackupReconnectHandler, backupReconnectHandler already running, ignore it.", null);
                return;
            }
            m2.j("MicroMsg.BackupBaseScene", "startBackupReconnectHandler, old backupReconnectHandler is stopped, new one.", null);
        }
        o0 o0Var2 = new o0(n0Var);
        f261359r = o0Var2;
        m2.j("MicroMsg.BackupReconnectHandler", "start backupReconnectTimeHandler.", null);
        o0.f261399f = 0;
        o0Var2.f261402c = false;
        o0Var2.f261401b = 1;
        if (o0Var2.f261400a != null) {
            o0Var2.f261404e.c(0L, 0L);
        }
    }

    public static void a0() {
        i0 i0Var = f261356o;
        if (i0Var != null && i0Var.f261368e != null) {
            m2.j("MicroMsg.BackupHeartBeatHandler", "stop", null);
            i0Var.f261368e = Boolean.TRUE;
        }
        i0 i0Var2 = new i0();
        f261356o = i0Var2;
        i0Var2.b(true);
    }

    public static void b0() {
        s0 s0Var = f261357p;
        if (s0Var == null) {
            m2.e("MicroMsg.BackupBaseScene", "startSpeedCalculator backupSpeedCalculator is null!", null);
            return;
        }
        e4 e4Var = s0Var.f261434m;
        m2.j("MicroMsg.BackupSpeedCalculator", "start backupGetSpeedTimeHandler. hash:%d", Integer.valueOf(e4Var.hashCode()));
        boolean z16 = x8.f182599a;
        s0Var.f261427f = System.currentTimeMillis();
        s0Var.f261424c = 0L;
        s0Var.f261422a = 0L;
        LinkedList linkedList = (LinkedList) s0Var.f261432k;
        linkedList.clear();
        s0Var.f261429h = 0;
        s0Var.f261428g = 0L;
        for (int i16 = 0; i16 < 10; i16++) {
            linkedList.offer(204800L);
        }
        e4Var.c(1000L, 1000L);
    }

    public static void c0(int i16) {
        k0 k0Var = f261358q;
        if (k0Var != null) {
            try {
                m2.j("MicroMsg.BackupLogManager", "end backupMode[%d]", Integer.valueOf(i16));
                long j16 = k0.f261382c;
                if (j16 != 0 && k0.f261384e != 0) {
                    boolean z16 = x8.f182599a;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    k0.f261383d = jCurrentTimeMillis;
                    long jA = 0;
                    for (long j17 = k0.f261382c; j17 <= jCurrentTimeMillis + 86400000; j17 += 86400000) {
                        jA += k0Var.a(j17);
                    }
                    k0.f261385f = jA;
                    m2.j("MicroMsg.BackupLogManager", "end, backupMode[%d], endTime[%d], startTime[%d], endLogSize[%d], startLogSize[%d]", Integer.valueOf(i16), Long.valueOf(k0.f261383d), Long.valueOf(k0.f261382c), Long.valueOf(k0.f261385f), Long.valueOf(k0.f261384e));
                    long j18 = k0.f261385f;
                    if (j18 != 0) {
                        long j19 = k0.f261384e;
                        if (j18 > j19) {
                            k0Var.b(i16, k0.f261383d - k0.f261382c, j18 - j19, false);
                        }
                    }
                    k0.f261382c = 0L;
                    k0.f261383d = 0L;
                    k0.f261384e = 0L;
                    k0.f261385f = 0L;
                    return;
                }
                m2.e("MicroMsg.BackupLogManager", "end is zero, startTime[%d], startLogSize[%d], skip report", Long.valueOf(j16), Long.valueOf(k0.f261384e));
            } catch (Exception e16) {
                m2.n("MicroMsg.BackupLogManager", e16, "end exception", new Object[0]);
            }
        }
    }

    public static void d0() {
        o0 o0Var = f261359r;
        if (o0Var != null) {
            o0Var.f261401b = 0;
            if (o0Var.f261402c) {
                return;
            }
            m2.j("MicroMsg.BackupReconnectHandler", "stop backupReconnectTimeHandler.", null);
            o0Var.f261404e.d();
            o0Var.f261402c = true;
        }
    }

    public static void e0() {
        i0 i0Var = f261356o;
        if (i0Var == null || i0Var.f261368e == null) {
            return;
        }
        m2.j("MicroMsg.BackupHeartBeatHandler", "stop", null);
        i0Var.f261368e = Boolean.TRUE;
    }

    public static void f0() {
        s0 s0Var = f261357p;
        if (s0Var != null) {
            e4 e4Var = s0Var.f261434m;
            m2.j("MicroMsg.BackupSpeedCalculator", "stop backupGetSpeedTimeHandler. hash:%d", Integer.valueOf(e4Var.hashCode()));
            e4Var.d();
            s0Var.f261429h = 0;
        }
    }

    public void N(int i16, int i17, String str) {
        f261352h.post(new c(this, i16, i17, str));
    }

    public boolean P() {
        try {
            byte[] byteArray = R().toByteArray();
            ConcurrentHashMap concurrentHashMap = f261351g;
            synchronized (concurrentHashMap) {
                int i16 = f261360s;
                f261360s = i16 + 1;
                this.f261362d = i16;
                dg1.f.a(byteArray, i16, (short) getType(), this.f261363e, f261355n);
                e eVar = f261354m;
                if (eVar != null) {
                    eVar.a(this.f261362d, this.f261363e.value, getType());
                }
                concurrentHashMap.put(Integer.valueOf(this.f261362d), this);
                m2.j("MicroMsg.BackupBaseScene", "doScene sendSeq[%d], type[%d], buflen[%d], sceneCount:%d", Integer.valueOf(this.f261362d), Integer.valueOf(getType()), Integer.valueOf(this.f261363e.value.length), Integer.valueOf(concurrentHashMap.size()));
            }
            return true;
        } catch (Exception e16) {
            m2.n("MicroMsg.BackupBaseScene", e16, "req to buf fail: " + e16.toString(), new Object[0]);
            return false;
        }
    }

    public abstract com.tencent.mm.protobuf.f R();

    public abstract com.tencent.mm.protobuf.f S();

    public abstract void U(int i16);

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        return 0;
    }
}

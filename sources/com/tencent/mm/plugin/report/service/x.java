package com.tencent.mm.plugin.report.service;

import com.tencent.mars.Mars2;
import com.tencent.mars.smc.IDKey;
import com.tencent.mars.smc.SmcLogic;
import com.tencent.mars.smc.SmcManager;
import com.tencent.mm.autogen.events.KvReportEvent;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.ki;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import wq4.om3;
import wq4.ze4;

/* loaded from: classes11.dex */
public abstract class x {

    /* renamed from: a */
    public static Map f148988a;

    /* renamed from: b */
    public static final sl3.f f148989b = new sl3.f(null);

    /* renamed from: c */
    public static int f148990c = -1;

    /* renamed from: d */
    public static boolean f148991d = false;

    /* renamed from: e */
    public static final Object f148992e = new Object();

    /* renamed from: f */
    public static final ConcurrentHashMap f148993f = new ConcurrentHashMap();

    /* renamed from: g */
    public static final ThreadLocal f148994g = new w();

    public static void a(ArrayList arrayList, boolean z16, boolean z17) {
        if (arrayList != null) {
            boolean z18 = false;
            for (int i16 = 0; i16 < arrayList.size(); i16++) {
                if (arrayList.get(i16) != null && j.b((int) ((IDKey) arrayList.get(i16)).GetID())) {
                    Exception exc = new Exception("The IDKey has not applied yet, check your code. IDKey:(" + ((IDKey) arrayList.get(i16)).GetID() + "," + ((IDKey) arrayList.get(i16)).GetKey() + ")");
                    boolean z19 = x8.f182599a;
                    m2.e("MicroMsg.KVEasyReport", "exception:%s", c4.c(exc));
                    b(1566L, 1L, 1L, false);
                    z18 = true;
                }
            }
            if (z18) {
                return;
            }
            try {
                SmcLogic.reportListIDKey((IDKey[]) arrayList.toArray(new IDKey[arrayList.size()]), z16, z17);
            } catch (Throwable th6) {
                m2.n("MicroMsg.KVEasyReport", th6, "", new Object[0]);
                if (!eo.h.a(20)) {
                    throw th6;
                }
                SmcLogic.reportListIDKey((IDKey[]) arrayList.toArray(new IDKey[arrayList.size()]), z16, z17);
            }
        }
    }

    public static void b(long j16, long j17, long j18, boolean z16) {
        if (j.b((int) j16)) {
            Exception exc = new Exception("The IDKey has not applied yet, check your code, IDKey:(" + j16 + "," + j17 + ")");
            boolean z17 = x8.f182599a;
            m2.e("MicroMsg.KVEasyReport", "exception:%s", c4.c(exc));
            b(1566L, 1L, 1L, false);
            return;
        }
        try {
            SmcLogic.reportIDKey(j16, j17, j18, z16);
        } catch (Throwable th6) {
            m2.n("MicroMsg.KVEasyReport", th6, "", new Object[0]);
            if (!eo.h.a(20)) {
                throw th6;
            }
            SmcLogic.reportIDKey(j16, j17, j18, z16);
        }
        if (f148991d) {
            if (f148988a == null) {
                k();
            }
            long jK1 = x8.k1((Long) ((HashMap) f148988a).get(Long.valueOf(j16)), 0L);
            if (jK1 > 0) {
                b(jK1, j17, j18, z16);
            }
        }
    }

    public static void c(long j16, long j17, long j18, boolean z16) {
        if (j.b((int) j16)) {
            Exception exc = new Exception("The IDKey has not applied yet, check your code, IDKey:(" + j16 + "," + j17 + ")");
            boolean z17 = x8.f182599a;
            m2.e("MicroMsg.KVEasyReport", "exception:%s", c4.c(exc));
            b(1566L, 1L, 1L, false);
            return;
        }
        try {
            ((SmcManager) Mars2.getContext().getManager(SmcManager.class)).reportIDKey(j16, j17, j18, z16);
        } catch (Throwable th6) {
            m2.n("MicroMsg.KVEasyReport", th6, "", new Object[0]);
            if (!eo.h.a(20)) {
                throw th6;
            }
            ((SmcManager) Mars2.getContext().getManager(SmcManager.class)).reportIDKey(j16, j17, j18, z16);
        }
        if (f148991d) {
            if (f148988a == null) {
                k();
            }
            long jK1 = x8.k1((Long) ((HashMap) f148988a).get(Long.valueOf(j16)), 0L);
            if (jK1 > 0) {
                b(jK1, j17, j18, z16);
            }
        }
    }

    public static void d(long j16, byte[] bArr, boolean z16, boolean z17) {
        if (!z17) {
            SmcLogic.writeKvPbData(j16, bArr, z16);
            return;
        }
        try {
            SmcLogic.writeImportKvPbData(j16, bArr, z16);
        } catch (Exception e16) {
            boolean z18 = x8.f182599a;
            m2.e("MicroMsg.KVEasyReport", "localReport :%s", c4.c(e16));
        }
    }

    public static boolean e(long j16, boolean z16) {
        if (z16) {
            return true;
        }
        return f148993f.containsKey(Long.valueOf(j16));
    }

    public static void f(long j16, String str, boolean z16, boolean z17, boolean z18) {
        boolean zE = e(j16, z18);
        if (z17) {
            try {
                SmcLogic.writeImportKvData(j16, str, z16, zE);
            } catch (Exception e16) {
                boolean z19 = x8.f182599a;
                m2.e("MicroMsg.KVEasyReport", "localReport :%s", c4.c(e16));
            }
        } else {
            try {
                SmcLogic.writeKvData(j16, str, z16, zE);
            } catch (Throwable th6) {
                m2.n("MicroMsg.KVEasyReport", th6, "", new Object[0]);
                if (!eo.h.a(20)) {
                    throw th6;
                }
                SmcLogic.writeKvData(j16, str, z16, zE);
            }
        }
        j(j16, str);
    }

    public static void g(long j16, String str, boolean z16, boolean z17, boolean z18) {
        boolean zE = e(j16, z18);
        if (z17) {
            try {
                ((SmcManager) Mars2.getContext().getManager(SmcManager.class)).writeImportKvData(j16, str, z16, zE);
            } catch (Exception e16) {
                boolean z19 = x8.f182599a;
                m2.e("MicroMsg.KVEasyReport", "localReport :%s", c4.c(e16));
            }
        } else {
            try {
                ((SmcManager) Mars2.getContext().getManager(SmcManager.class)).writeKvData(j16, str, z16, zE);
            } catch (Throwable th6) {
                m2.n("MicroMsg.KVEasyReport", th6, "", new Object[0]);
                if (!eo.h.a(20)) {
                    throw th6;
                }
                ((SmcManager) Mars2.getContext().getManager(SmcManager.class)).writeKvData(j16, str, z16, zE);
            }
        }
        j(j16, str);
    }

    public static void h(long j16, long j17, String str, boolean z16, boolean z17, boolean z18) {
        boolean zE = e(j16, z18);
        if (z17) {
            try {
                SmcLogic.writeImportKvDataWithType(j16, j17, str, z16, zE);
            } catch (Exception e16) {
                boolean z19 = x8.f182599a;
                m2.e("MicroMsg.KVEasyReport", "localReport :%s", c4.c(e16));
            }
        } else {
            try {
                SmcLogic.writeKvDataWithType(j16, j17, str, z16, zE);
            } catch (Throwable th6) {
                m2.n("MicroMsg.KVEasyReport", th6, "", new Object[0]);
                if (!eo.h.a(20)) {
                    throw th6;
                }
                SmcLogic.writeKvDataWithType(j16, j17, str, z16, zE);
            }
        }
        j(j16, str);
    }

    public static void i(long j16, long j17, String str, boolean z16, boolean z17, boolean z18) {
        boolean zE = e(j16, z18);
        if (z17) {
            try {
                ((SmcManager) Mars2.getContext().getManager(SmcManager.class)).writeImportKvDataWithType(j16, j17, str, z16, zE);
            } catch (Exception e16) {
                boolean z19 = x8.f182599a;
                m2.e("MicroMsg.KVEasyReport", "localReport :%s", c4.c(e16));
            }
        } else {
            try {
                ((SmcManager) Mars2.getContext().getManager(SmcManager.class)).writeKvDataWithType(j16, j17, str, z16, zE);
            } catch (Throwable th6) {
                m2.n("MicroMsg.KVEasyReport", th6, "", new Object[0]);
                if (!eo.h.a(20)) {
                    throw th6;
                }
                ((SmcManager) Mars2.getContext().getManager(SmcManager.class)).writeKvDataWithType(j16, j17, str, z16, zE);
            }
        }
        j(j16, str);
    }

    public static void j(long j16, String str) {
        ThreadLocal threadLocal = f148994g;
        Boolean bool = (Boolean) threadLocal.get();
        if (bool == null || !bool.booleanValue()) {
            try {
                threadLocal.set(Boolean.TRUE);
                KvReportEvent kvReportEvent = new KvReportEvent();
                ki kiVar = kvReportEvent.f51807g;
                kiVar.f213418a = j16;
                kiVar.f213419b = str;
                kvReportEvent.e();
            } finally {
                threadLocal.set(Boolean.FALSE);
            }
        }
    }

    public static synchronized void k() {
        int i16;
        if (f148988a == null) {
            f148988a = new HashMap(20);
        }
        om3 om3VarA = f148989b.a();
        if (om3VarA != null && (i16 = om3VarA.f406674d) != f148990c) {
            f148990c = i16;
            f148988a.clear();
            LinkedList linkedList = om3VarA.f406675e;
            if (linkedList != null) {
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    ze4 ze4Var = (ze4) it.next();
                    f148988a.put(new Long(ze4Var.f415959d), new Long(ze4Var.f415960e));
                }
            }
        }
        boolean z16 = x8.f182599a;
        m2.j("MicroMsg.KVEasyReport", "summerhv reloadHeavyUserIDMap heavyUserIDMap[%d][%d][%s], stack[%s]", Integer.valueOf(f148990c), Integer.valueOf(f148988a.size()), f148988a, new c4());
    }

    public static void l(boolean z16) {
        String[] strArrSplit;
        Boolean boolValueOf = Boolean.valueOf(f148991d);
        Boolean boolValueOf2 = Boolean.valueOf(z16);
        boolean z17 = x8.f182599a;
        m2.j("MicroMsg.KVEasyReport", "summerhv setHeavyUser [%b %b], stack[%s]", boolValueOf, boolValueOf2, new c4());
        f148991d = z16;
        qy1.d dVarG = qy1.d.g();
        dVarG.getClass();
        HashSet hashSet = new HashSet();
        String strJ = dVarG.j("clicfg_ignore_freq_logid", "", false, true);
        if (!x8.K0(strJ) && (strArrSplit = strJ.split(";")) != null) {
            for (String str : strArrSplit) {
                hashSet.add(Long.valueOf(x8.U(str, -1L)));
            }
        }
        ConcurrentHashMap concurrentHashMap = f148993f;
        concurrentHashMap.clear();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            concurrentHashMap.put((Long) it.next(), f148992e);
        }
        m2.j("MicroMsg.KVEasyReport", "reset ignore freq limit logid [%s]", concurrentHashMap);
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_smc_max_log_item_size, 15);
        if (iSa > 0) {
            SmcLogic.SetMaxLogItemSize(iSa);
        }
    }
}

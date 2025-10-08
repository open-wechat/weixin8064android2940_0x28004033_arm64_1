package com.tencent.mm.plugin.datareport.cgi;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentLinkedQueue;
import rd5.t0;
import wq4.he5;
import wq4.w14;
import wq4.x14;

/* loaded from: classes12.dex */
public class g {

    /* renamed from: d */
    public final HashMap f91281d;

    /* renamed from: b */
    public final Object f91279b = new Object();

    /* renamed from: c */
    public long f91280c = 0;

    /* renamed from: e */
    public final q3 f91282e = new q3("SDK_Collect_Logic", new d(this));

    /* renamed from: a */
    public final HashMap f91278a = new HashMap();

    public g() {
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        HashMap map = new HashMap();
        r4 r4VarB = b();
        if (r4VarB != null) {
            String[] strArrB = r4VarB.b();
            if (strArrB == null || strArrB.length <= 0) {
                m2.j("MicroMsg.SDKCGIReport.CollectLogic", "read from mmkv cost[%d] mapCount[%d]", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), Integer.valueOf(map.size()));
            } else {
                for (String str : strArrB) {
                    byte[] bArrJ = r4VarB.j(str);
                    if (!x8.M0(bArrJ)) {
                        try {
                            x14 x14Var = new x14();
                            x14Var.parseFrom(bArrJ);
                            LinkedList linkedList = new LinkedList();
                            Iterator it = x14Var.f413916d.iterator();
                            while (it.hasNext()) {
                                w14 w14Var = (w14) it.next();
                                if (w14Var != null) {
                                    if (System.currentTimeMillis() - w14Var.f413071g > 0) {
                                        if (System.currentTimeMillis() - w14Var.f413071g < 259200000) {
                                            linkedList.add(new q(w14Var));
                                        }
                                    }
                                }
                            }
                            if (linkedList.size() > 0) {
                                map.put(str, linkedList);
                                SystemClock.elapsedRealtime();
                                map.size();
                                linkedList.size();
                            }
                        } catch (IOException unused) {
                        }
                    }
                    r4VarB.remove(str);
                }
                m2.j("MicroMsg.SDKCGIReport.CollectLogic", "read from mmkv cost[%d] mapCount[%d]", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), Integer.valueOf(map.size()));
            }
        }
        this.f91281d = map;
    }

    public static void a(g gVar) {
        int i16;
        gVar.getClass();
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        r4 r4VarB = gVar.b();
        if (r4VarB == null) {
            return;
        }
        if (System.currentTimeMillis() - gVar.f91280c <= 3000) {
            gVar.f91282e.removeMessages(1);
            gVar.f91282e.sendEmptyMessageDelayed(1, 3000L);
            return;
        }
        gVar.f91280c = System.currentTimeMillis();
        synchronized (gVar.f91279b) {
            i16 = 0;
            for (String str : gVar.f91281d.keySet()) {
                LinkedList linkedList = (LinkedList) gVar.f91281d.get(str);
                if (!x8.L0(linkedList)) {
                    SystemClock.elapsedRealtime();
                    x14 x14Var = new x14();
                    Iterator it = linkedList.iterator();
                    while (it.hasNext()) {
                        q qVar = (q) it.next();
                        w14 w14Var = new w14();
                        w14Var.f413069e = qVar.f91300b;
                        w14Var.f413068d = qVar.f91299a;
                        w14Var.f413071g = qVar.f91301c;
                        Iterator it5 = qVar.f91302d.iterator();
                        while (it5.hasNext()) {
                            w14Var.f413070f.add((he5) it5.next());
                        }
                        x14Var.f413916d.add(w14Var);
                        i16++;
                    }
                    SystemClock.elapsedRealtime();
                    try {
                        r4VarB.D(str, x14Var.toByteArray());
                    } catch (IOException | ArrayIndexOutOfBoundsException | Exception unused) {
                    }
                }
            }
        }
        m2.j("MicroMsg.SDKCGIReport.CollectLogic", "save to mmkv cost[%d] mapCount[%d] item[%d]", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), Integer.valueOf(gVar.f91281d.size()), Integer.valueOf(i16));
    }

    public r4 b() {
        int iM = qy1.d.g().m();
        if (iM == 0) {
            return null;
        }
        return r4.H(iM + "_SDKCgiWaitToReqMap");
    }

    public final boolean c(String str, String str2) {
        q qVar;
        boolean z16;
        ConcurrentLinkedQueue concurrentLinkedQueue;
        synchronized (this.f91279b) {
            qVar = (q) this.f91278a.remove(str);
        }
        int size = 0;
        if (qVar != null) {
            if (r.f91310h == null) {
                r.f91310h = new r();
            }
            r rVar = r.f91310h;
            rVar.getClass();
            ((t0) t0.f344539d).h(new r$$c(rVar, qVar), "Report_Data_Thread_Put");
            ((t0) t0.f344539d).h(new r$$a(rVar), "Report_Data_Thread_Send");
            z16 = true;
        } else {
            z16 = false;
        }
        this.f91282e.removeMessages(str.hashCode());
        Object[] objArr = new Object[3];
        objArr[0] = str2;
        objArr[1] = str;
        if (qVar != null && (concurrentLinkedQueue = qVar.f91302d) != null) {
            size = concurrentLinkedQueue.size();
        }
        objArr[2] = Integer.valueOf(size);
        m2.j("MicroMsg.SDKCGIReport.CollectLogic", "collect report by %s key[%s], bean size[%d], ", objArr);
        return z16;
    }
}

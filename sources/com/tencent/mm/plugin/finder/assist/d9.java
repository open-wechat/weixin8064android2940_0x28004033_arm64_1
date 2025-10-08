package com.tencent.mm.plugin.finder.assist;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import nt0.kc;
import wq4.m06;

/* loaded from: classes3.dex */
public final class d9 {

    /* renamed from: f */
    public static int f96627f;

    /* renamed from: g */
    public static boolean f96628g;

    /* renamed from: a */
    public static final d9 f96622a = new d9();

    /* renamed from: b */
    public static final HashMap f96623b = new HashMap();

    /* renamed from: c */
    public static final HashMap f96624c = new HashMap();

    /* renamed from: d */
    public static final HashMap f96625d = new HashMap();

    /* renamed from: e */
    public static final ConcurrentHashMap f96626e = new ConcurrentHashMap();

    /* renamed from: h */
    public static final long f96629h = 1552;

    public static void e(d9 d9Var, String id6, String stage, com.tencent.mm.protobuf.g gVar, boolean z16, boolean z17, boolean z18, int i16, Object obj) {
        com.tencent.mm.protobuf.g gVar2 = (i16 & 4) != 0 ? null : gVar;
        boolean z19 = (i16 & 8) != 0 ? false : z16;
        boolean z26 = (i16 & 16) != 0 ? false : z17;
        boolean z27 = (i16 & 32) != 0 ? false : z18;
        synchronized (d9Var) {
            kotlin.jvm.internal.o.g(id6, "id");
            kotlin.jvm.internal.o.g(stage, "stage");
            HashMap map = f96623b;
            ArrayList arrayList = (ArrayList) map.get(id6);
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            if (kotlin.jvm.internal.o.b(stage, y8.f97214f.f97187b)) {
                f96625d.put(id6, Boolean.valueOf(z27));
            }
            if (d9Var.f(id6) && !kotlin.jvm.internal.o.b(stage, y8.f97223o.f97187b)) {
                z19 = false;
            }
            String strB = d9Var.b(id6, stage, arrayList);
            boolean zA = d9Var.a(id6, strB, z26, arrayList);
            int i17 = 2;
            if (!z19) {
                if (!arrayList.isEmpty()) {
                    m06 m06Var = (m06) ph5.n0.X(arrayList);
                    if (m06Var != null && m06Var.getInteger(3) == 1) {
                        m06 m06Var2 = (m06) ph5.n0.i0(arrayList);
                        if (m06Var2 != null && m06Var2.getInteger(3) == 2) {
                        }
                    }
                }
                return;
            }
            arrayList.clear();
            m06 m06Var3 = new m06();
            m06Var3.set(0, id6);
            m06Var3.set(1, strB);
            m06Var3.set(2, Long.valueOf(kc.a()));
            if (z19) {
                i17 = 1;
            } else if (!zA) {
                i17 = 0;
            }
            m06Var3.set(3, Integer.valueOf(i17));
            m06Var3.set(4, gVar2);
            b9.f96559a.a(m06Var3, arrayList, zA);
            arrayList.add(m06Var3);
            map.put(id6, arrayList);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveFlowStats", "tag, stage:" + strB + ", isStart:" + z19 + ", isEnd:" + zA, null);
            if (zA) {
                ((rd5.t0) rd5.t0.f344539d).j(new c9(id6), 0);
            }
        }
    }

    public final boolean a(String str, String str2, boolean z16, ArrayList arrayList) {
        if (!kotlin.jvm.internal.o.b((Boolean) f96625d.get(str), Boolean.TRUE)) {
            return z16;
        }
        w8 w8Var = y8.f97209a;
        if (kotlin.jvm.internal.o.b(str2, y8.f97220l.f97187b)) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                m06 m06Var = (m06) it.next();
                String string = m06Var.getString(1);
                w8 w8Var2 = y8.f97209a;
                if (kotlin.jvm.internal.o.b(string, y8.f97217i.f97187b) || kotlin.jvm.internal.o.b(m06Var.getString(1), y8.f97219k.f97187b)) {
                    return true;
                }
            }
        }
        w8 w8Var3 = y8.f97209a;
        if (!kotlin.jvm.internal.o.b(str2, y8.f97217i.f97187b) && !kotlin.jvm.internal.o.b(str2, y8.f97219k.f97187b)) {
            return false;
        }
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            String string2 = ((m06) it5.next()).getString(1);
            w8 w8Var4 = y8.f97209a;
            if (kotlin.jvm.internal.o.b(string2, y8.f97220l.f97187b)) {
                return true;
            }
        }
        return false;
    }

    public final String b(String str, String str2, ArrayList arrayList) {
        w8 w8Var = y8.f97209a;
        if (kotlin.jvm.internal.o.b(str2, y8.f97220l.f97187b)) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String string = ((m06) it.next()).getString(1);
                w8 w8Var2 = y8.f97209a;
                if (kotlin.jvm.internal.o.b(string, y8.f97220l.f97187b)) {
                    return y8.f97222n.f97187b;
                }
            }
        }
        return str2;
    }

    public final synchronized void c(String id6) {
        kotlin.jvm.internal.o.g(id6, "id");
        f96623b.remove(id6);
        f96625d.remove(id6);
        f96626e.remove(id6);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveFlowStats", "clear id:".concat(id6), null);
    }

    public final void d(int i16) {
        long j16 = f96629h;
        if (i16 < 10) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.z(j16, 82L);
            return;
        }
        if (i16 < 50) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.z(j16, 83L);
            return;
        }
        if (i16 < 200) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.z(j16, 84L);
            return;
        }
        if (i16 < 500) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.z(j16, 85L);
            return;
        }
        if (i16 < 1000) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.z(j16, 86L);
        } else if (i16 < 5000) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.z(j16, 87L);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.z(j16, 88L);
        }
    }

    public final boolean f(String str) {
        ConcurrentHashMap concurrentHashMap = f96626e;
        if (!concurrentHashMap.containsKey(str)) {
            return false;
        }
        k9 k9Var = (k9) concurrentHashMap.get(str);
        return !(k9Var != null && (k9Var.f96846a > 0L ? 1 : (k9Var.f96846a == 0L ? 0 : -1)) == 0);
    }
}

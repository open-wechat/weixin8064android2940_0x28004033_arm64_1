package nh;

import android.os.Handler;
import android.os.Process;
import com.tencent.matrix.batterycanary.monitor.feature.JiffiesMonitorFeature$JiffiesSnapshot;
import com.tencent.matrix.lifecycle.supervisor.AppExplicitBackgroundOwner;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import rg.e3;
import rg.f3;
import rg.q3;
import yg.o2;

/* loaded from: classes11.dex */
public final class i0 {

    /* renamed from: a */
    public static final i0 f311269a = new i0();

    /* renamed from: b */
    public static boolean f311270b;

    /* renamed from: c */
    public static final oh5.g f311271c;

    /* renamed from: d */
    public static final oh5.g f311272d;

    /* renamed from: e */
    public static final oh5.g f311273e;

    static {
        oh5.i iVar = oh5.i.f319903d;
        f311271c = oh5.h.b(iVar, f0.f311242d);
        f311272d = oh5.h.b(iVar, h0.f311252d);
        f311273e = oh5.h.b(iVar, g0.f311247d);
    }

    public static final void b(boolean z16) {
        dh.s0 s0Var;
        boolean z17;
        int i16 = 0;
        if (!z16) {
            if (f311270b) {
                Handler handlerA = k0.a();
                if (handlerA != null) {
                    handlerA.removeCallbacks((Runnable) f311272d.getValue());
                }
                Handler handlerA2 = k0.a();
                if (handlerA2 != null) {
                    handlerA2.postDelayed((Runnable) f311273e.getValue(), 5000L);
                }
            }
            p0.a(false, 1, null);
            return;
        }
        if (!f311270b) {
            Handler handlerA3 = k0.a();
            if (handlerA3 != null) {
                handlerA3.removeCallbacks((Runnable) f311273e.getValue());
            }
            Handler handlerA4 = k0.a();
            if (handlerA4 != null) {
                handlerA4.postDelayed((Runnable) f311272d.getValue(), 5000L);
            }
        }
        if (AppExplicitBackgroundOwner.INSTANCE.isBackground()) {
            p0.a(false, 1, null);
            m2.j("Matrix.battery.ThreadWatch", "postCallStackSampling", null);
            if (!nl.k.j(nl.k.f312565p, null, 1, null)) {
                m2.j("Matrix.battery.ThreadWatch", "disable", null);
            }
            wg.u uVarE = d.e();
            if (uVarE != null) {
                xg.w wVar = uVarE.f391888h.f423264d.f423212b;
                if (wVar instanceof yh.k) {
                    kotlin.jvm.internal.o.e(wVar, "null cannot be cast to non-null type com.tencent.matrix.report.BatteryReportListener");
                    yg.c1 c1Var = ((yh.k) wVar).f423318e;
                    if (c1Var.E()) {
                        yg.c1 c1VarM = c1Var.m();
                        c1VarM.l();
                        o2 o2VarT = c1VarM.t(JiffiesMonitorFeature$JiffiesSnapshot.class);
                        if (o2VarT != null) {
                            long j16 = o2VarT.f436477d;
                            if (j16 >= 60000) {
                                List list = ((JiffiesMonitorFeature$JiffiesSnapshot) o2VarT.f436476c).f33975h.f436550a;
                                kotlin.jvm.internal.o.f(list, "getList(...)");
                                ArrayList arrayList = new ArrayList();
                                for (Object obj : list) {
                                    if ((((float) (((JiffiesMonitorFeature$JiffiesSnapshot.ThreadJiffiesSnapshot) obj).f436542a.longValue() * ((long) 10))) * 100.0f) / ((float) j16) >= 30.0f) {
                                        arrayList.add(obj);
                                    }
                                }
                                ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
                                Iterator it = arrayList.iterator();
                                while (it.hasNext()) {
                                    JiffiesMonitorFeature$JiffiesSnapshot.ThreadJiffiesSnapshot threadJiffiesSnapshot = (JiffiesMonitorFeature$JiffiesSnapshot.ThreadJiffiesSnapshot) it.next();
                                    q3 q3Var = q3.f345378a;
                                    String name = threadJiffiesSnapshot.f33979c;
                                    kotlin.jvm.internal.o.f(name, "name");
                                    int i17 = threadJiffiesSnapshot.f33978b;
                                    String strB = q3Var.b(name, i17);
                                    arrayList2.add(strB != null ? new f3(strB, i17) : new f3(name, i17));
                                }
                                ArrayList arrayList3 = new ArrayList();
                                Iterator it5 = arrayList2.iterator();
                                while (it5.hasNext()) {
                                    Object next = it5.next();
                                    oh5.o oVarA = e3.f345268a.a((f3) next);
                                    if ((oVarA == null || ph5.c0.i("ART", "Manu").contains(oVarA.f319915d)) ? false : true) {
                                        arrayList3.add(next);
                                    }
                                }
                                if (!arrayList3.isEmpty()) {
                                    int size = arrayList3.size();
                                    if (size > 3) {
                                        size = 3;
                                    }
                                    List<f3> listSubList = arrayList3.subList(0, size);
                                    ArrayList arrayList4 = new ArrayList(ph5.d0.q(listSubList, 10));
                                    for (f3 f3Var : listSubList) {
                                        arrayList4.add(new oh5.l(f3Var.f345280a, Integer.valueOf(f3Var.f345281b)));
                                    }
                                    xg.f0 f0Var = uVarE.f391888h;
                                    n0 n0Var = new n0(f0Var.f423264d.A, f0Var.f423266f);
                                    synchronized (c1Var) {
                                        vi.j.c("Matrix.battery.CompositeMonitors", "#samplingCallStacks: intervalMs=10000, tidList=" + arrayList4, new Object[0]);
                                        if (c1Var.f436319k == null || !c1Var.E()) {
                                            vi.j.f("Matrix.battery.CompositeMonitors", "#samplingCallStacks skip: ".concat(c1Var.f436319k == null ? "null monitor" : "not running"), new Object[0]);
                                        } else {
                                            Iterator it6 = arrayList4.iterator();
                                            while (true) {
                                                if (it6.hasNext()) {
                                                    if (dh.u1.b(Process.myPid(), ((Integer) ((oh5.l) it6.next()).f319908e).intValue())) {
                                                        z17 = true;
                                                        break;
                                                    }
                                                } else {
                                                    z17 = false;
                                                    break;
                                                }
                                            }
                                            if (z17) {
                                                dh.s0 s0Var2 = c1Var.f436325q;
                                                if (s0Var2 != null) {
                                                    if (s0Var2.k()) {
                                                        c1Var.f436325q.m();
                                                    }
                                                    c1Var.f436325q.a();
                                                }
                                                c1Var.f436325q = n0Var;
                                                n0Var.l(10000L, arrayList4);
                                                s0Var = c1Var.f436325q;
                                            } else {
                                                vi.j.f("Matrix.battery.CompositeMonitors", "#samplingCallStacks skip: invalid tidList", new Object[0]);
                                            }
                                        }
                                        s0Var = null;
                                    }
                                    StringBuilder sb6 = new StringBuilder("samplingCallStacks: ");
                                    sb6.append(s0Var != null);
                                    sb6.append(", tidList=");
                                    ArrayList arrayList5 = new ArrayList(ph5.d0.q(arrayList3, 10));
                                    Iterator it7 = arrayList3.iterator();
                                    while (it7.hasNext()) {
                                        f3 f3Var2 = (f3) it7.next();
                                        arrayList5.add(f3Var2.f345280a + '(' + f3Var2.f345281b + ')');
                                    }
                                    sb6.append(arrayList5);
                                    m2.j("Matrix.battery.ThreadWatch", sb6.toString(), null);
                                    if (s0Var != null) {
                                        List list2 = p0.f311295b;
                                        synchronized (list2) {
                                            ((ArrayList) list2).add(s0Var);
                                        }
                                        Handler handlerA5 = k0.a();
                                        if (handlerA5 != null) {
                                            handlerA5.postDelayed(p0.f311296c, 600000L);
                                        }
                                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                                        Iterator it8 = arrayList3.iterator();
                                        while (it8.hasNext()) {
                                            Object next2 = it8.next();
                                            int i18 = i16 + 1;
                                            if (i16 < 0) {
                                                ph5.c0.p();
                                                throw null;
                                            }
                                            f3 f3Var3 = (f3) next2;
                                            linkedHashMap.put("t-" + i16 + "-name", f3Var3.f345280a);
                                            linkedHashMap.put("t-" + i16 + "-tid", Integer.valueOf(f3Var3.f345281b));
                                            i16 = i18;
                                        }
                                        zn.a.a(10002, "ThreadProfiler", null, linkedHashMap, "samplingCallStacks", String.valueOf(arrayList3.size()), ((f3) ph5.n0.V(arrayList3)).f345280a);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final List a() {
        return (List) f311271c.getValue();
    }
}

package m42;

import android.os.SystemClock;
import com.tencent.mm.feature.api.discover.DiscoveryReddotFeatures;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.g20;
import com.tencent.mm.plugin.finder.storage.ka0;
import com.tencent.mm.plugin.finder.storage.oc0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wcdb.core.Table;
import com.tencent.wcdb.winq.Order;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import nt0.kc;

/* loaded from: classes9.dex */
public final class a2 {

    /* renamed from: a, reason: collision with root package name */
    public final List f302217a;

    /* renamed from: b, reason: collision with root package name */
    public final x1 f302218b;

    /* renamed from: c, reason: collision with root package name */
    public final String f302219c;

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f302220d;

    /* renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f302221e;

    /* renamed from: f, reason: collision with root package name */
    public final int f302222f;

    /* renamed from: g, reason: collision with root package name */
    public int f302223g;

    /* renamed from: h, reason: collision with root package name */
    public List f302224h;

    /* renamed from: i, reason: collision with root package name */
    public final long f302225i;

    public a2(List timeList, x1 action) {
        kotlin.jvm.internal.o.g(timeList, "timeList");
        kotlin.jvm.internal.o.g(action, "action");
        this.f302217a = timeList;
        this.f302218b = action;
        this.f302219c = "FinderKaraInfoManager.WCDBTimeList";
        this.f302220d = oh5.h.a(y1.f302447d);
        this.f302221e = new AtomicBoolean(false);
        oc0 oc0Var = oc0.f120146a;
        this.f302222f = ((Number) g20.f(g20.f119691a, a20.f118939a, "\u53d1\u73b0\u9875\u7ea2\u70b9AI\u6a21\u578b\u65f6\u95f4\u5e8f\u5217\u7279\u5f81\u66f4\u65b0\u65f6\u95f4\u7cbe\u5ea6\uff08\u79d2\uff09", iw1.c0.clicfg_finder_reddot_freq_ctrl_mode_timelist_accuracy, 3, false, ka0.f119918d, 8, null)).intValue();
        this.f302225i = 604800L;
    }

    public static void a(a2 a2Var, int i16, boolean z16, int i17, Object obj) {
        if ((i17 & 2) != 0) {
            z16 = true;
        }
        a2Var.f();
        a2Var.f302217a.add(Integer.valueOf(i16));
        if (c(a2Var, a2Var.f302217a, 0, false, 6, null)) {
            m2.j(a2Var.f302219c, "add time=" + i16 + " and remove outOfDateItem!", null);
        }
        if (z16) {
            eo5.p pVar = eo5.p.f222559a;
            int i18 = a2Var.f302218b.f302442d;
            if (i18 > 0) {
                try {
                    Table table = (Table) ((oh5.n) eo5.p.f222570l).getValue();
                    ad0.j jVar = new ad0.j();
                    jVar.f2507b = i18;
                    jVar.f2508c = i16;
                    table.insertObject(jVar);
                    m2.j("Finder.WCFinderWCDB", "addTimeItem actionType=" + i18 + " time=" + i16 + " success", null);
                } catch (Exception e16) {
                    m2.s("Finder.WCFinderWCDB", "addTimeItem actionType=" + i18 + " time=" + i16 + " fail, " + e16.getMessage(), null);
                }
            }
        }
        a2Var.f302224h = a2Var.b(kc.e());
    }

    public static boolean c(a2 a2Var, List list, int i16, boolean z16, int i17, Object obj) {
        if ((i17 & 2) != 0) {
            i16 = kc.e();
        }
        int i18 = i16;
        if ((i17 & 4) != 0) {
            z16 = true;
        }
        boolean z17 = z16;
        a2Var.getClass();
        oh5.g gVar = m.f302357a;
        i iVar = (i) ph5.n0.i0((List) ((oh5.n) m.f302357a).getValue());
        return ah0.v.H(list, new z1(i18, iVar != null ? iVar.f302317d : a2Var.f302225i, z17, a2Var));
    }

    public final List b(int i16) {
        List list;
        long j16;
        int i17;
        f();
        oh5.g gVar = m.f302357a;
        List<i> list2 = (List) ((oh5.n) m.f302357a).getValue();
        int size = list2.size();
        LinkedList linkedList = new LinkedList();
        for (int i18 = 0; i18 < size; i18++) {
            linkedList.add(0);
        }
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        StringBuilder sb6 = ((Boolean) ((oh5.n) this.f302220d).getValue()).booleanValue() ? new StringBuilder("TimeListCountAll curTime=" + i16 + ',') : null;
        List list3 = this.f302217a;
        synchronized (list3) {
            try {
                int size2 = this.f302217a.size() - 1;
                if (size2 >= 0) {
                    int i19 = 0;
                    while (true) {
                        int i26 = size2 - 1;
                        int iIntValue = ((Number) this.f302217a.get(size2)).intValue();
                        int i27 = i19;
                        while (true) {
                            if (i19 >= size) {
                                j16 = jElapsedRealtimeNanos;
                                list = list3;
                                break;
                            }
                            list = list3;
                            try {
                                j16 = jElapsedRealtimeNanos;
                                if (i16 - iIntValue <= ((i) list2.get(i19)).f302317d) {
                                    linkedList.set(i27, Integer.valueOf(this.f302217a.size() - size2));
                                    break;
                                }
                                i27++;
                                i19++;
                                list3 = list;
                                jElapsedRealtimeNanos = j16;
                            } catch (Throwable th6) {
                                th = th6;
                                throw th;
                            }
                        }
                        if (i27 < size && i26 >= 0) {
                            size2 = i26;
                            i19 = i27;
                            list3 = list;
                            jElapsedRealtimeNanos = j16;
                        }
                    }
                } else {
                    j16 = jElapsedRealtimeNanos;
                    list = list3;
                }
                for (int i28 = 0; i28 < size; i28++) {
                    Integer num = (Integer) linkedList.get(i28);
                    if (num != null && num.intValue() == 0) {
                        Integer num2 = (Integer) ph5.n0.Y(linkedList, i28 - 1);
                        linkedList.set(i28, Integer.valueOf(num2 != null ? num2.intValue() : 0));
                    }
                }
                if (sb6 != null) {
                    sb6.append("fastCntCost=" + (SystemClock.elapsedRealtimeNanos() - j16) + ",result=" + linkedList + '\n');
                }
                if (((Boolean) ((oh5.n) this.f302220d).getValue()).booleanValue()) {
                    LinkedList linkedList2 = new LinkedList();
                    long jElapsedRealtimeNanos2 = SystemClock.elapsedRealtimeNanos();
                    for (i iVar : list2) {
                        synchronized (this.f302217a) {
                            List list4 = this.f302217a;
                            if ((list4 instanceof Collection) && list4.isEmpty()) {
                                i17 = 0;
                            } else {
                                Iterator it = list4.iterator();
                                i17 = 0;
                                while (it.hasNext()) {
                                    if ((((long) (i16 - ((Number) it.next()).intValue())) <= iVar.f302317d) && (i17 = i17 + 1) < 0) {
                                        ph5.c0.o();
                                        throw null;
                                    }
                                }
                            }
                        }
                        linkedList2.add(Integer.valueOf(i17));
                    }
                    boolean zB = kotlin.jvm.internal.o.b(linkedList, linkedList2);
                    if (sb6 != null) {
                        sb6.append("normalCntCost=" + (SystemClock.elapsedRealtimeNanos() - jElapsedRealtimeNanos2) + ",result=" + linkedList2);
                    }
                    if (!zB) {
                        m2.j(this.f302219c, "TimeListCountAll action" + this.f302218b + "_countAllErr", null);
                        ah0.z.a(np2.b.f313277b, "action" + this.f302218b + "_countAllErr", false, null, null, false, false, null, 124, null);
                    }
                }
                if (sb6 != null) {
                    m2.j(this.f302219c, sb6.toString(), null);
                }
                this.f302223g = i16;
                return linkedList;
            } catch (Throwable th7) {
                th = th7;
                list = list3;
            }
        }
    }

    public final String d() {
        int iE = kc.e();
        int i16 = this.f302223g;
        if (i16 <= 0 || iE - i16 >= this.f302222f || this.f302224h == null) {
            this.f302224h = b(iE);
        }
        return l1.f(this.f302224h, (char) 0, 1, null);
    }

    public final List e(DiscoveryReddotFeatures features) {
        kotlin.jvm.internal.o.g(features, "features");
        int iE = kc.e();
        int i16 = this.f302223g;
        if (i16 <= 0 || iE - i16 >= this.f302222f || this.f302224h == null) {
            this.f302224h = b(iE);
        }
        List list = this.f302224h;
        if (list == null || list.isEmpty()) {
            return this.f302224h;
        }
        List list2 = this.f302224h;
        if (list2 != null) {
            t.f302392a.a(features, this.f302218b, list2);
        }
        return this.f302224h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f() {
        if (this.f302221e.compareAndSet(false, true)) {
            eo5.p pVar = eo5.p.f222559a;
            x1 x1Var = this.f302218b;
            int i16 = x1Var.f302442d;
            ph5.p0 p0Var = ph5.p0.f327427d;
            if (i16 > 0) {
                try {
                    Collection allObjects = ((Table) ((oh5.n) eo5.p.f222570l).getValue()).getAllObjects(ad0.e.f2486d.eq(i16), ad0.e.f2487e.order(Order.Asc));
                    kotlin.jvm.internal.o.f(allObjects, "getAllObjects(...)");
                    ArrayList arrayList = new ArrayList(ph5.d0.q(allObjects, 10));
                    Iterator it = allObjects.iterator();
                    while (it.hasNext()) {
                        arrayList.add(Integer.valueOf(((ad0.j) it.next()).f2508c));
                    }
                    p0Var = arrayList;
                } catch (Exception e16) {
                    m2.s("Finder.WCFinderWCDB", "getTimeList actionType=" + i16 + " fail, " + e16.getMessage(), null);
                }
            }
            List listT0 = ph5.n0.T0(p0Var);
            String str = x1Var + " getTimeList " + listT0 + ",countAccuracy=" + this.f302222f;
            String str2 = this.f302219c;
            m2.j(str2, str, null);
            if (c(this, listT0, 0, false, 6, null)) {
                m2.j(str2, "init and remove outOfDateItem!", null);
            }
            List list = this.f302217a;
            list.clear();
            list.addAll(listT0);
        }
    }
}

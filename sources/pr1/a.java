package pr1;

import android.os.Message;
import android.view.View;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.n3;
import com.tencent.mm.sdk.platformtools.q3;
import cr1.c;
import h65.e;
import h65.g;
import h65.j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import lq1.a0;
import lq1.y;
import ym5.l;
import yq1.d;
import zq1.f;
import zr1.i;

/* loaded from: classes14.dex */
public class a extends kr1.a implements jr1.b, y, a0 {

    /* renamed from: i */
    public sr1.a f330170i;

    /* renamed from: m */
    public final Map f330171m = new HashMap();

    /* renamed from: n */
    public final List f330172n = new ArrayList();

    /* renamed from: o */
    public final List f330173o = new ArrayList();

    /* renamed from: p */
    public final q3 f330174p = i.e(new n3() { // from class: pr1.a$$a
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) throws Exception {
            a aVar = this.f330175d;
            aVar.getClass();
            int i16 = message.what;
            if (i16 == 1015) {
                try {
                    Object obj = message.obj;
                    if (obj != null) {
                        e eVar = (e) obj;
                        aVar.q((List) eVar.a(0), (or1.a) eVar.a(1), (Map) eVar.a(2), (List) eVar.a(3), ((Long) eVar.a(4)).longValue());
                    }
                } catch (Exception e16) {
                    if (zr1.a.j()) {
                        throw e16;
                    }
                    m2.e("Amoeba.ViewEventMonitor", "[handleMessage] MSG_VIEW_DOUBLE_TAP throw Exception : " + e16.getMessage() + ", stackTrace : " + zr1.a.f(e16.getStackTrace()), null);
                    wr1.a.b(e16.getMessage() + ":" + zr1.a.f(e16.getStackTrace()));
                }
            } else if (i16 != 1016) {
                switch (i16) {
                    case 1007:
                        try {
                            Object obj2 = message.obj;
                            if (obj2 != null) {
                                e eVar2 = (e) obj2;
                                aVar.p((List) eVar2.a(0), (or1.a) eVar2.a(1), (Map) eVar2.a(2), (List) eVar2.a(3), ((Long) eVar2.a(4)).longValue());
                                break;
                            }
                        } catch (Exception e17) {
                            if (!zr1.a.j()) {
                                m2.e("Amoeba.ViewEventMonitor", "[handleMessage] MSG_VIEW_CLICK throw Exception : " + e17.getMessage() + ", stackTrace : " + zr1.a.f(e17.getStackTrace()), null);
                                wr1.a.b(e17.getMessage() + ":" + zr1.a.f(e17.getStackTrace()));
                                break;
                            } else {
                                throw e17;
                            }
                        }
                        break;
                    case 1008:
                        try {
                            Object obj3 = message.obj;
                            if (obj3 != null) {
                                g gVar = (g) obj3;
                                aVar.s(((Integer) gVar.a(0)).intValue(), (List) gVar.a(1), (or1.a) gVar.a(2), (Map) gVar.a(3), (List) gVar.a(4), ((Long) gVar.a(5)).longValue(), ((Integer) gVar.a(6)).intValue());
                                break;
                            }
                        } catch (Exception e18) {
                            if (!zr1.a.j()) {
                                m2.e("Amoeba.ViewEventMonitor", "[handleMessage] MSG_VIEW_EXP throw Exception : " + e18.getMessage() + ", stackTrace : " + zr1.a.f(e18.getStackTrace()), null);
                                wr1.a.b(e18.getMessage() + ":" + zr1.a.f(e18.getStackTrace()));
                                break;
                            } else {
                                throw e18;
                            }
                        }
                        break;
                    case 1009:
                        try {
                            Object obj4 = message.obj;
                            if (obj4 != null) {
                                g gVar2 = (g) obj4;
                                aVar.u(((Integer) gVar2.a(0)).intValue(), (List) gVar2.a(1), (or1.a) gVar2.a(2), (Map) gVar2.a(3), (List) gVar2.a(4), ((Long) gVar2.a(5)).longValue(), ((Integer) gVar2.a(6)).intValue());
                                break;
                            }
                        } catch (Exception e19) {
                            if (!zr1.a.j()) {
                                m2.e("Amoeba.ViewEventMonitor", "[handleMessage] MSG_VIEW_UNEXP throw Exception : " + e19.getMessage() + ", stackTrace : " + zr1.a.f(e19.getStackTrace()), null);
                                wr1.a.b(e19.getMessage() + ":" + zr1.a.f(e19.getStackTrace()));
                                break;
                            } else {
                                throw e19;
                            }
                        }
                        break;
                }
            } else {
                try {
                    Object obj5 = message.obj;
                    if (obj5 != null) {
                        e eVar3 = (e) obj5;
                        aVar.t((List) eVar3.a(0), (or1.a) eVar3.a(1), (Map) eVar3.a(2), (List) eVar3.a(3), ((Long) eVar3.a(4)).longValue());
                    }
                } catch (Exception e26) {
                    if (zr1.a.j()) {
                        throw e26;
                    }
                    m2.e("Amoeba.ViewEventMonitor", "[handleMessage] MSG_VIEW_LONG_PRESS throw Exception : " + e26.getMessage() + ", stackTrace : " + zr1.a.f(e26.getStackTrace()), null);
                    wr1.a.b(e26.getMessage() + ":" + zr1.a.f(e26.getStackTrace()));
                }
            }
            return false;
        }
    });

    @Override // kr1.a, iw1.j0
    public void A(View view) {
        if (view == null || !kq1.a.ya().Ta()) {
            return;
        }
        l(view);
    }

    @Override // kr1.a, iw1.j0
    public void D(View view) {
        if (view == null || !kq1.a.ya().Ta()) {
            return;
        }
        l(view);
    }

    @Override // kr1.a, iw1.j0
    public void E(View view) {
        if (view == null || !kq1.a.ya().Ta()) {
            return;
        }
        l(view);
    }

    @Override // kr1.a, iw1.j0
    public void F(View view) {
        if (view == null || !kq1.a.ya().Ta()) {
            return;
        }
        l(view);
    }

    @Override // kr1.a, iw1.j0
    public void Q(View view) {
        if (view == null || !kq1.a.ya().Ta()) {
            return;
        }
        l(view);
    }

    @Override // kr1.a, iw1.j0
    public void U(View view) {
        if (view == null || !kq1.a.ya().Ta()) {
            return;
        }
        l(view);
    }

    @Override // kr1.a, iw1.j0
    public void V(View view) {
        if (view == null || !kq1.a.ya().Ta()) {
            return;
        }
        l(view);
    }

    @Override // kr1.a, iw1.j0
    public void a0(View view) {
        if (view == null || !kq1.a.ya().Ta()) {
            return;
        }
        l(view);
    }

    @Override // lq1.y
    public void e(View view, int i16) {
        if (view == null || !kq1.a.ya().Ta()) {
            return;
        }
        m2.j("Amoeba.ViewEventMonitor", "[onViewExpose] viewId : %s, hash : %d", kq1.a.ya().Ra(view), Integer.valueOf(view.hashCode()));
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (br1.a.o(view)) {
            c cVarL = br1.a.l(view, false);
            String str = cVarL == null ? null : cVarL.f205526b;
            int iNa = kq1.a.ya().Na(view);
            if (l.e(str) && zr1.g.j("view_exp", iNa)) {
                return;
            }
            if ((iNa & 16) == 0 || br1.a.f(view, "view_exp_count", 0) <= 0) {
                if (jCurrentTimeMillis - kq1.a.ya().Ba(view, "view_exp") < kq1.a.ya().Ma(view, "view_exp")) {
                    return;
                }
                f fVar = kq1.a.ya().f293567m;
                if (fVar != null) {
                    br1.a.q(view, "view_expose_app_in_time", Long.valueOf(fVar.f446988l));
                }
                ((HashMap) this.f330171m).put(Integer.valueOf(view.hashCode()), Long.valueOf(jCurrentTimeMillis));
                br1.a.t(view, "view_exp", jCurrentTimeMillis);
                br1.a.u(view, "view_exp");
                HashMap map = new HashMap();
                map.put("expose_type", Integer.valueOf(i16));
                Class cls = yq1.a.f438677a;
                q3 q3Var = this.f330174p;
                Message messageObtainMessage = q3Var.obtainMessage(1008);
                Integer numValueOf = Integer.valueOf(view.hashCode());
                List listB = d.b("view_exp", view);
                or1.a aVarC = zr1.a.c(view);
                List listPa = kq1.a.ya().Pa(view, "view_exp");
                Long lValueOf = Long.valueOf(jCurrentTimeMillis);
                Integer numValueOf2 = Integer.valueOf(iNa);
                g gVar = new g();
                gVar.f259497a = new Object[]{numValueOf, listB, aVarC, map, listPa, lValueOf, numValueOf2};
                messageObtainMessage.obj = gVar;
                q3Var.sendMessage(messageObtainMessage);
            }
        }
    }

    @Override // lq1.y
    public void f(View view, int i16) {
        long jLongValue;
        if (view == null || !kq1.a.ya().Ta()) {
            return;
        }
        m2.j("Amoeba.ViewEventMonitor", "[onViewUnExpose] viewId : %s, hash : %d", kq1.a.ya().Ra(view), Integer.valueOf(view.hashCode()));
        if (br1.a.o(view)) {
            c cVarL = br1.a.l(view, false);
            String str = cVarL == null ? null : cVarL.f205526b;
            int iNa = kq1.a.ya().Na(view);
            if (l.e(str) && zr1.g.j("view_unexp", iNa)) {
                return;
            }
            if ((iNa & 64) == 0 || br1.a.f(view, "view_unexp_count", 0) <= 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - kq1.a.ya().Ba(view, "view_unexp") < kq1.a.ya().Ma(view, "view_unexp")) {
                    return;
                }
                HashMap map = (HashMap) this.f330171m;
                Long l16 = (Long) map.get(Integer.valueOf(view.hashCode()));
                long j16 = 0;
                if (l16 != null) {
                    jLongValue = l16.longValue();
                    map.remove(Integer.valueOf(view.hashCode()));
                } else {
                    jLongValue = 0;
                }
                br1.a.t(view, "view_unexp", jCurrentTimeMillis);
                br1.a.u(view, "view_unexp");
                HashMap map2 = new HashMap();
                map2.put("expose_type", Integer.valueOf(i16));
                long j17 = jCurrentTimeMillis - jLongValue;
                if (j17 > 0 && jLongValue != 0) {
                    j16 = j17;
                }
                map2.put("expose_time", Long.valueOf(j16));
                map2.put("expose_start_time", Long.valueOf(jLongValue));
                Class cls = yq1.a.f438677a;
                q3 q3Var = this.f330174p;
                Message messageObtainMessage = q3Var.obtainMessage(1009);
                Integer numValueOf = Integer.valueOf(view.hashCode());
                List listB = d.b("view_unexp", view);
                or1.a aVarC = zr1.a.c(view);
                List listPa = kq1.a.ya().Pa(view, "view_unexp");
                Long lValueOf = Long.valueOf(jCurrentTimeMillis);
                Integer numValueOf2 = Integer.valueOf(iNa);
                g gVar = new g();
                gVar.f259497a = new Object[]{numValueOf, listB, aVarC, map2, listPa, lValueOf, numValueOf2};
                messageObtainMessage.obj = gVar;
                q3Var.sendMessage(messageObtainMessage);
                br1.a.q(view, "view_expose_rate_max", 0);
            }
        }
    }

    public final void k(b bVar) {
        b bVar2;
        if (bVar == null) {
            return;
        }
        int i16 = bVar.f330184b;
        List list = this.f330173o;
        if (i16 == 0) {
            if (((ArrayList) list).contains(bVar.f330185c)) {
                return;
            }
        }
        boolean z16 = true;
        if (bVar.f330184b == 1) {
            if (!((ArrayList) list).contains(bVar.f330185c)) {
                return;
            }
        }
        ArrayList arrayList = (ArrayList) this.f330172n;
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                bVar2 = null;
                break;
            }
            bVar2 = (b) it.next();
            if (l.c(bVar.f330185c, bVar2.f330185c)) {
                long j16 = bVar.f330188f;
                long j17 = bVar2.f330188f;
                if ((j16 > j17 ? j16 - j17 : j17 - j16) > 500) {
                    continue;
                } else {
                    int i17 = bVar.f330184b;
                    if (i17 == bVar2.f330184b) {
                        z16 = false;
                    } else {
                        if (i17 == 0) {
                            try {
                                ((HashMap) this.f330171m).put(Integer.valueOf(bVar.f330183a), (Long) bVar2.f330186d.get("expose_start_time"));
                            } catch (Exception unused) {
                            }
                        }
                        z16 = false;
                    }
                }
            }
        }
        if (bVar2 != null) {
            arrayList.remove(bVar2);
        }
        if (z16) {
            arrayList.add(bVar);
        }
        i.f447207b.postDelayed(new Runnable() { // from class: pr1.a$$d
            @Override // java.lang.Runnable
            public final void run() {
                a aVar = this.f330182d;
                ArrayList arrayList2 = (ArrayList) aVar.f330172n;
                if (arrayList2.size() == 0) {
                    return;
                }
                Iterator it5 = arrayList2.iterator();
                while (it5.hasNext()) {
                    b bVar3 = (b) it5.next();
                    int i18 = bVar3.f330184b;
                    List list2 = aVar.f330173o;
                    if (i18 == 0) {
                        if (!zr1.g.j("view_exp", bVar3.f330189g)) {
                            ((sr1.c) aVar.f330170i).j(bVar3.f330186d, bVar3.f330187e, bVar3.f330188f);
                        }
                        ArrayList arrayList3 = (ArrayList) list2;
                        if (!arrayList3.contains(bVar3.f330185c)) {
                            arrayList3.add(bVar3.f330185c);
                        }
                    } else if (i18 == 1) {
                        if (!zr1.g.j("view_unexp", bVar3.f330189g)) {
                            ((sr1.c) aVar.f330170i).k(bVar3.f330186d, bVar3.f330187e, bVar3.f330188f);
                        }
                        ArrayList arrayList4 = (ArrayList) list2;
                        if (arrayList4.contains(bVar3.f330185c)) {
                            arrayList4.remove(bVar3.f330185c);
                        }
                    }
                }
                arrayList2.clear();
            }
        }, 500L);
    }

    public final void l(View view) {
        if (view == null || !kq1.a.ya().Ta() || rr1.e.ga()) {
            return;
        }
        m2.j("Amoeba.ViewEventMonitor", "[onHellViewClk] viewId : %s, hash : %d", kq1.a.ya().Ra(view), Integer.valueOf(view.hashCode()));
        qr1.e.fa().ya(1, 500L);
        View view2 = view;
        int i16 = 0;
        while (true) {
            if (i16 >= 99) {
                break;
            }
            if (!l.e(br1.a.m(view2))) {
                view = view2;
                break;
            }
            Object parent = view2.getParent();
            if (parent == null || !(parent instanceof View)) {
                break;
            }
            view2 = (View) parent;
            i16++;
        }
        final String strM = br1.a.m(view);
        final f fVar = kq1.a.ya().f293567m;
        if (fVar != null) {
            if (l.e(strM)) {
                fVar.f447001y = "";
            } else {
                fVar.f447001y = strM;
            }
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        i.b(new Runnable() { // from class: pr1.a$$b
            @Override // java.lang.Runnable
            public final void run() {
                f fVar2 = fVar;
                if (fVar2 != null) {
                    String str = strM;
                    boolean zE = l.e(str);
                    long j16 = jCurrentTimeMillis;
                    if (zE) {
                        fVar2.f446984h = "";
                        fVar2.f446985i = j16;
                    } else {
                        fVar2.f446984h = str;
                        fVar2.f446985i = j16;
                    }
                }
            }
        });
        if (!br1.a.o(view) || zr1.g.j("view_clk", kq1.a.ya().Na(view))) {
            return;
        }
        if ((kq1.a.ya().Na(view) & 4) != 0 && br1.a.f(view, "view_clk_count", 0) > 0) {
            br1.a.u(view, "view_clk");
            return;
        }
        br1.a.u(view, "view_clk");
        if (jCurrentTimeMillis - kq1.a.ya().Ba(view, "view_clk") < kq1.a.ya().Ma(view, "view_clk")) {
            return;
        }
        kq1.a.ya().Jd(view, "view_clk", jCurrentTimeMillis);
        HashMap map = new HashMap();
        Class cls = yq1.a.f438677a;
        Object obj = ((HashMap) this.f330171m).get(view);
        if (obj != null) {
            long jLongValue = ((Long) obj).longValue();
            long j16 = 0;
            if (jLongValue > 0) {
                long j17 = jCurrentTimeMillis - jLongValue;
                if (j17 > 0 && jLongValue != 0) {
                    j16 = j17;
                }
                map.put("expose_time", Long.valueOf(j16));
                map.put("expose_start_time", Long.valueOf(jLongValue));
            }
        }
        q3 q3Var = this.f330174p;
        Message messageObtainMessage = q3Var.obtainMessage(1007);
        messageObtainMessage.obj = j.f(d.b("view_clk", view), zr1.a.c(view), map, kq1.a.ya().Pa(view, "view_clk"), Long.valueOf(jCurrentTimeMillis));
        q3Var.sendMessage(messageObtainMessage);
    }

    public void m(View view) {
        fr1.b bVar;
        Object objC;
        if (view == null || !kq1.a.ya().Ta()) {
            return;
        }
        m2.j("Amoeba.ViewEventMonitor", "[onViewClick] viewId : %s, hash : %d", kq1.a.ya().Ra(view), Integer.valueOf(view.hashCode()));
        View view2 = view;
        int i16 = 0;
        while (true) {
            if (i16 >= 99) {
                break;
            }
            if (!l.e(br1.a.m(view2))) {
                view = view2;
                break;
            }
            Object parent = view2.getParent();
            if (parent == null || !(parent instanceof View)) {
                break;
            }
            view2 = (View) parent;
            i16++;
        }
        final String strM = br1.a.m(view);
        final f fVar = kq1.a.ya().f293567m;
        if (fVar != null) {
            if (l.e(strM)) {
                fVar.f447001y = "";
            } else {
                fVar.f447001y = strM;
            }
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        i.b(new Runnable() { // from class: pr1.a$$c
            @Override // java.lang.Runnable
            public final void run() {
                f fVar2 = fVar;
                if (fVar2 != null) {
                    String str = strM;
                    boolean zE = l.e(str);
                    long j16 = jCurrentTimeMillis;
                    if (zE) {
                        fVar2.f446984h = "";
                        fVar2.f446985i = j16;
                    } else {
                        fVar2.f446984h = str;
                        fVar2.f446985i = j16;
                    }
                }
            }
        });
        if (zr1.a.j() && (bVar = kq1.a.ya().f293563f.f446968c) != null) {
            Map mapA = ((fr1.a) bVar).a(d.b("view_clk", view), d.a("view_clk", null), null, "view_clk");
            if (((HashMap) mapA).size() > 0 && (objC = zr1.f.c(mapA)) != null) {
                ((ny1.b) ((iw1.a0) n0.c(iw1.a0.class))).da(0, 2, objC.toString());
            }
        }
        if (!br1.a.o(view) || zr1.g.j("view_clk", kq1.a.ya().Na(view))) {
            return;
        }
        if ((kq1.a.ya().Na(view) & 4) != 0 && br1.a.f(view, "view_clk_count", 0) > 0) {
            br1.a.u(view, "view_clk");
            return;
        }
        br1.a.u(view, "view_clk");
        long jBa = kq1.a.ya().Ba(view, "view_clk");
        long jMa = kq1.a.ya().Ma(view, "view_clk");
        if (jMa <= 0 && kq1.a.ya().f293563f != null) {
            jMa = 0;
        }
        if (jCurrentTimeMillis - jBa < jMa) {
            return;
        }
        kq1.a.ya().Jd(view, "view_clk", jCurrentTimeMillis);
        HashMap map = new HashMap();
        Class cls = yq1.a.f438677a;
        Object obj = ((HashMap) this.f330171m).get(Integer.valueOf(view.hashCode()));
        long jLongValue = obj != null ? ((Long) obj).longValue() : 0L;
        long j16 = jCurrentTimeMillis - jLongValue;
        if (j16 <= 0 || jLongValue <= 0) {
            j16 = 0;
        }
        if (jLongValue > 0) {
            map.put("expose_time", Long.valueOf(j16));
            map.put("expose_start_time", Long.valueOf(jLongValue));
        }
        q3 q3Var = this.f330174p;
        Message messageObtainMessage = q3Var.obtainMessage(1007);
        messageObtainMessage.obj = j.f(d.b("view_clk", view), zr1.a.c(view), map, kq1.a.ya().Pa(view, "view_clk"), Long.valueOf(jCurrentTimeMillis));
        q3Var.sendMessage(messageObtainMessage);
    }

    public void n(View view) {
        if (view == null || !kq1.a.ya().Ta()) {
            return;
        }
        m2.j("Amoeba.ViewEventMonitor", "[onViewDoubleTap] viewId : %s, hash : %d", kq1.a.ya().Ra(view), Integer.valueOf(view.hashCode()));
        if (!br1.a.o(view) || zr1.g.j("view_double_tap", kq1.a.ya().Na(view))) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - kq1.a.ya().Ba(view, "view_double_tap") < kq1.a.ya().Ma(view, "view_double_tap")) {
            return;
        }
        kq1.a.ya().Jd(view, "view_double_tap", jCurrentTimeMillis);
        HashMap map = new HashMap();
        Class cls = yq1.a.f438677a;
        Object obj = ((HashMap) this.f330171m).get(Integer.valueOf(view.hashCode()));
        long jLongValue = obj != null ? ((Long) obj).longValue() : 0L;
        long j16 = jCurrentTimeMillis - jLongValue;
        if (j16 <= 0 || jLongValue <= 0) {
            j16 = 0;
        }
        if (jLongValue > 0) {
            map.put("expose_time", Long.valueOf(j16));
            map.put("expose_start_time", Long.valueOf(jLongValue));
        }
        q3 q3Var = this.f330174p;
        Message messageObtainMessage = q3Var.obtainMessage(1015);
        messageObtainMessage.obj = j.f(d.b("view_double_tap", view), zr1.a.c(view), map, kq1.a.ya().Pa(view, "view_double_tap"), Long.valueOf(jCurrentTimeMillis));
        q3Var.sendMessage(messageObtainMessage);
    }

    public void o(View view) {
        if (view == null || !kq1.a.ya().Ta()) {
            return;
        }
        m2.j("Amoeba.ViewEventMonitor", "[onViewLongPress] viewId : %s, hash : %d", kq1.a.ya().Ra(view), Integer.valueOf(view.hashCode()));
        if (!br1.a.o(view) || zr1.g.j("view_long_press", kq1.a.ya().Na(view))) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - kq1.a.ya().Ba(view, "view_long_press") < kq1.a.ya().Ma(view, "view_long_press")) {
            return;
        }
        kq1.a.ya().Jd(view, "view_long_press", jCurrentTimeMillis);
        HashMap map = new HashMap();
        Class cls = yq1.a.f438677a;
        Object obj = ((HashMap) this.f330171m).get(Integer.valueOf(view.hashCode()));
        long jLongValue = obj != null ? ((Long) obj).longValue() : 0L;
        long j16 = jCurrentTimeMillis - jLongValue;
        if (j16 <= 0 || jLongValue <= 0) {
            j16 = 0;
        }
        if (jLongValue > 0) {
            map.put("expose_time", Long.valueOf(j16));
            map.put("expose_start_time", Long.valueOf(jLongValue));
        }
        q3 q3Var = this.f330174p;
        Message messageObtainMessage = q3Var.obtainMessage(1016);
        messageObtainMessage.obj = j.f(d.b("view_long_press", view), zr1.a.c(view), map, kq1.a.ya().Pa(view, "view_long_press"), Long.valueOf(jCurrentTimeMillis));
        q3Var.sendMessage(messageObtainMessage);
    }

    public final void p(List list, or1.a aVar, Map map, List list2, long j16) {
        f fVar;
        if (this.f330170i == null) {
            return;
        }
        if (aVar == null && (fVar = kq1.a.ya().f293567m) != null) {
            aVar = fVar.f446978b;
        }
        fr1.b bVar = kq1.a.ya().f293563f.f446968c;
        Map mapA = bVar != null ? ((fr1.a) bVar).a(list, d.a("view_clk", d.d(aVar)), map, "view_clk") : null;
        ((sr1.c) this.f330170i).getClass();
        m2.j("Amoeba.StandardEventMonitor", "[onViewClk] time : %d", Long.valueOf(j16));
        HashMap map2 = new HashMap();
        map2.putAll(mapA);
        kq1.a.ya().Vc(j16, "view_clk", map2, list2);
        vr1.d.a().f(j16, "view_clk", null, map2);
    }

    public final void q(List list, or1.a aVar, Map map, List list2, long j16) {
        f fVar;
        if (this.f330170i == null) {
            return;
        }
        if (aVar == null && (fVar = kq1.a.ya().f293567m) != null) {
            aVar = fVar.f446978b;
        }
        fr1.b bVar = kq1.a.ya().f293563f.f446968c;
        Map mapA = bVar != null ? ((fr1.a) bVar).a(list, d.a("view_double_tap", d.d(aVar)), map, "view_double_tap") : null;
        ((sr1.c) this.f330170i).getClass();
        m2.j("Amoeba.StandardEventMonitor", "[onViewDoubleTap] time : %d", Long.valueOf(j16));
        HashMap map2 = new HashMap();
        map2.putAll(mapA);
        kq1.a.ya().Vc(j16, "view_double_tap", map2, list2);
        vr1.d.a().f(j16, "view_double_tap", null, map2);
    }

    public final void s(int i16, List list, or1.a aVar, Map map, List list2, long j16, int i17) {
        f fVar;
        if (this.f330170i == null) {
            return;
        }
        if (aVar == null && (fVar = kq1.a.ya().f293567m) != null) {
            aVar = fVar.f446978b;
        }
        fr1.b bVar = kq1.a.ya().f293563f.f446968c;
        Map mapA = bVar != null ? ((fr1.a) bVar).a(list, d.a("view_exp", d.d(aVar)), map, "view_exp") : null;
        m2.j("Amoeba.ViewEventMonitor", "[viewExp] viewId : " + mapA.get("view_id"), null);
        Object obj = mapA.get("view_unique_id");
        if (obj != null && (obj instanceof String)) {
            String str = (String) obj;
            if (!l.e(str)) {
                b bVar2 = new b(this);
                bVar2.f330183a = i16;
                bVar2.f330184b = 0;
                bVar2.f330185c = str;
                bVar2.f330186d = mapA;
                bVar2.f330187e = list2;
                bVar2.f330188f = j16;
                bVar2.f330189g = i17;
                k(bVar2);
                return;
            }
        }
        ((sr1.c) this.f330170i).j(mapA, list2, j16);
    }

    public final void t(List list, or1.a aVar, Map map, List list2, long j16) {
        f fVar;
        if (this.f330170i == null) {
            return;
        }
        if (aVar == null && (fVar = kq1.a.ya().f293567m) != null) {
            aVar = fVar.f446978b;
        }
        fr1.b bVar = kq1.a.ya().f293563f.f446968c;
        Map mapA = bVar != null ? ((fr1.a) bVar).a(list, d.a("view_long_press", d.d(aVar)), map, "view_long_press") : null;
        ((sr1.c) this.f330170i).getClass();
        m2.j("Amoeba.StandardEventMonitor", "[onViewLongPress] time : %d", Long.valueOf(j16));
        HashMap map2 = new HashMap();
        map2.putAll(mapA);
        kq1.a.ya().Vc(j16, "view_long_press", map2, list2);
        vr1.d.a().f(j16, "view_long_press", null, map2);
    }

    public final void u(int i16, List list, or1.a aVar, Map map, List list2, long j16, int i17) {
        f fVar;
        if (this.f330170i == null) {
            return;
        }
        if (aVar == null && (fVar = kq1.a.ya().f293567m) != null) {
            aVar = fVar.f446978b;
        }
        fr1.b bVar = kq1.a.ya().f293563f.f446968c;
        Map mapA = bVar != null ? ((fr1.a) bVar).a(list, d.a("view_unexp", d.d(aVar)), map, "view_unexp") : null;
        m2.j("Amoeba.ViewEventMonitor", "[viewUnExp] viewId : " + mapA.get("view_id"), null);
        Object obj = mapA.get("view_unique_id");
        if (obj != null && (obj instanceof String)) {
            String str = (String) obj;
            if (!l.e(str)) {
                b bVar2 = new b(this);
                bVar2.f330183a = i16;
                bVar2.f330184b = 1;
                bVar2.f330185c = str;
                bVar2.f330186d = mapA;
                bVar2.f330187e = list2;
                bVar2.f330188f = j16;
                bVar2.f330189g = i17;
                k(bVar2);
                return;
            }
        }
        ((sr1.c) this.f330170i).k(mapA, list2, j16);
    }

    @Override // kr1.a, iw1.j0
    public void y(View view) {
        if (view == null || !kq1.a.ya().Ta()) {
            return;
        }
        l(view);
    }
}

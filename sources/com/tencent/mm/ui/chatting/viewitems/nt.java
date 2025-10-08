package com.tencent.mm.ui.chatting.viewitems;

import com.tencent.mm.repairer.config.chatting.mvvmitem.RepairerConfigMvvmItem_AskShare;
import com.tencent.mm.repairer.config.chatting.mvvmitem.RepairerConfigMvvmItem_ItemFactoryCustomSupport;
import com.tencent.mm.repairer.config.chatting.mvvmitem.RepairerConfigMvvmItem_Note;
import com.tencent.mm.repairer.config.chatting.mvvmitem.RepairerConfigMvvmItem_Record;
import com.tencent.mm.repairer.config.chatting.mvvmitem.RepairerConfigMvvmItem_Url;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public final class nt implements ft {

    /* renamed from: e */
    public static final jt f191941e = new jt(null);

    /* renamed from: a */
    public final nx4.c f191942a;

    /* renamed from: b */
    public final Map f191943b;

    /* renamed from: c */
    public final Map f191944c;

    /* renamed from: d */
    public final Map f191945d;

    public nt(nx4.c context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f191942a = context;
        this.f191943b = new LinkedHashMap();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f191944c = linkedHashMap;
        this.f191945d = new LinkedHashMap();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ItemFactoryNew", "initChattingItemConfig", null);
        linkedHashMap.put(49, mt.f191817d);
        Iterator it = ph5.c0.i(3, 23, 13, 39, 33).iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            e(iIntValue, 0, vz4.c2.class, Boolean.TRUE);
            e(iIntValue, 0, vz4.e2.class, Boolean.FALSE);
        }
        Iterator it5 = ph5.c0.i(1, 11, 21, 31, 36, 301989937, 1107296305).iterator();
        while (it5.hasNext()) {
            int iIntValue2 = ((Number) it5.next()).intValue();
            e(iIntValue2, 0, tz4.u.class, Boolean.TRUE);
            e(iIntValue2, 0, tz4.m0.class, Boolean.FALSE);
        }
        e(47, 0, vz4.t1.class, Boolean.TRUE);
        e(47, 0, vz4.x1.class, Boolean.FALSE);
        Iterator it6 = ph5.c0.i(43, 486539313).iterator();
        while (it6.hasNext()) {
            int iIntValue3 = ((Number) it6.next()).intValue();
            e(iIntValue3, 0, vz4.q2.class, Boolean.TRUE);
            e(iIntValue3, 0, vz4.r2.class, Boolean.FALSE);
        }
        Boolean bool = Boolean.TRUE;
        e(1090519089, 0, vz4.l.class, bool);
        Boolean bool2 = Boolean.FALSE;
        e(1090519089, 0, vz4.v.class, bool2);
        oy4.k kVar = oy4.l.f323156b;
        if (kVar.a(RepairerConfigMvvmItem_Record.class, true)) {
            e(49, 19, vz4.u0.class, bool);
            e(49, 19, vz4.y0.class, bool2);
        }
        if (kVar.a(RepairerConfigMvvmItem_Url.class, true)) {
            e(49, 5, vz4.g1.class, bool);
            e(49, 5, vz4.j1.class, bool2);
        }
        if (kVar.a(RepairerConfigMvvmItem_Note.class, true)) {
            e(49, 24, vz4.i0.class, bool);
            e(49, 24, vz4.m0.class, bool2);
        }
        e(49, 0, h2.class, bool);
        e(49, 0, t2.class, bool2);
        e(268435505, 0, yb.class, bool);
        e(268435505, 0, dc.class, bool2);
        e(16777265, 0, Cif.class, bool);
        e(16777265, 0, tf.class, bool2);
        e(805306417, 0, lb.class, bool);
        e(805306417, 0, tb.class, bool2);
        e(822083633, 0, tc.class, bool);
        e(822083633, 0, ed.class, bool2);
        e(1048625, 0, l6.class, bool);
        e(1048625, 0, m6.class, bool2);
        Iterator it7 = ph5.c0.i(1040187441, 1409286193).iterator();
        while (it7.hasNext()) {
            int iIntValue4 = ((Number) it7.next()).intValue();
            e(iIntValue4, 0, gg.class, Boolean.TRUE);
            e(iIntValue4, 0, hg.class, Boolean.FALSE);
        }
        Boolean bool3 = Boolean.TRUE;
        e(49, 3, gg.class, bool3);
        Boolean bool4 = Boolean.FALSE;
        e(49, 3, hg.class, bool4);
        e(1426063409, 0, wf.class, bool3);
        e(1426063409, 0, xf.class, bool4);
        e(1895825457, 0, ka.class, bool3);
        Iterator it8 = ph5.c0.i(10000, 10002, 570425393, 64, 603979825, 268445456, 268445458).iterator();
        while (it8.hasNext()) {
            f(this, ((Number) it8.next()).intValue(), xo.class, null, 4, null);
        }
        e(34, 0, fr.class, Boolean.TRUE);
        e(34, 0, jr.class, Boolean.FALSE);
        f(this, 35, go.class, null, 4, null);
        Iterator it9 = ph5.c0.i(42, 66).iterator();
        while (it9.hasNext()) {
            int iIntValue5 = ((Number) it9.next()).intValue();
            e(iIntValue5, 0, wi.class, Boolean.TRUE);
            e(iIntValue5, 0, xi.class, Boolean.FALSE);
        }
        Iterator it10 = ph5.c0.i(37, 40).iterator();
        while (it10.hasNext()) {
            f(this, ((Number) it10.next()).intValue(), sm.class, null, 4, null);
        }
        Boolean bool5 = Boolean.TRUE;
        e(48, 0, bo.class, bool5);
        Boolean bool6 = Boolean.FALSE;
        e(48, 0, co.class, bool6);
        f(this, 52, is.class, null, 4, null);
        e(50, 0, fs.class, bool5);
        e(50, 0, js.class, bool6);
        f(this, 285212721, yh.class, null, 4, null);
        e(53, 0, gs.class, bool5);
        e(53, 0, hs.class, bool6);
        f(this, -1879048191, cs.class, null, 4, null);
        f(this, -1879048189, wr.class, null, 4, null);
        f(this, -1879048190, zr.class, null, 4, null);
        Iterator it11 = ph5.c0.i(55, 57).iterator();
        while (it11.hasNext()) {
            int iIntValue6 = ((Number) it11.next()).intValue();
            e(iIntValue6, 0, ro.class, Boolean.TRUE);
            e(iIntValue6, 0, so.class, Boolean.FALSE);
        }
        f(this, -1879048188, qs.class, null, 4, null);
        f(this, -1879048187, ps.class, null, 4, null);
        f(this, 318767153, ChattingItemDyeingTemplate.class, null, 4, null);
        f(this, 1075839025, in.class, null, 4, null);
        f(this, 1081081905, mn.class, null, 4, null);
        f(this, 872415281, h1.class, null, 4, null);
        Boolean bool7 = Boolean.TRUE;
        e(-1879048186, 0, jc.class, bool7);
        Boolean bool8 = Boolean.FALSE;
        e(-1879048186, 0, kc.class, bool8);
        e(1442840625, 0, bg.class, bool7);
        e(1442840625, 0, cg.class, bool8);
        f(this, -1879048185, vn.class, null, 4, null);
        f(this, -1879048183, xn.class, null, 4, null);
        f(this, -1879048176, zn.class, null, 4, null);
        e(419430449, 0, qe.class, bool7);
        e(419430449, 0, se.class, bool8);
        e(436207665, 0, g4.class, bool7);
        e(436207665, 0, j4.class, bool8);
        Iterator it12 = ph5.c0.i(452984881, 520093745).iterator();
        while (it12.hasNext()) {
            int iIntValue7 = ((Number) it12.next()).intValue();
            e(iIntValue7, 0, p5.class, Boolean.TRUE);
            e(iIntValue7, 0, q5.class, Boolean.FALSE);
        }
        Boolean bool9 = Boolean.TRUE;
        e(469762097, 0, d5.class, bool9);
        Boolean bool10 = Boolean.FALSE;
        e(469762097, 0, e5.class, bool10);
        e(503316529, 0, g5.class, bool9);
        e(503316529, 0, h5.class, bool10);
        e(587202609, 0, eh.class, bool9);
        e(587202609, 0, hh.class, bool10);
        e(687865905, 0, rg.class, bool9);
        e(687865905, 0, sg.class, bool10);
        e(704643121, 0, gc.class, bool9);
        e(704643121, 0, hc.class, bool10);
        e(536870961, 0, q4.class, bool9);
        e(536870961, 0, t4.class, bool10);
        e(536936497, 0, z4.class, bool9);
        e(536936497, 0, a5.class, bool10);
        e(671088689, 0, u5.class, bool9);
        e(721420337, 0, fe.class, bool9);
        Iterator it13 = ph5.c0.i(754974769, 1241514033, 1174405169).iterator();
        while (it13.hasNext()) {
            int iIntValue8 = ((Number) it13.next()).intValue();
            e(iIntValue8, 0, j7.class, Boolean.TRUE);
            e(iIntValue8, 0, l7.class, Boolean.FALSE);
        }
        e(1023410225, 0, oc.class, Boolean.TRUE);
        e(1023410225, 0, qc.class, Boolean.FALSE);
        Iterator it14 = ph5.c0.i(838860849, 1006633009).iterator();
        while (it14.hasNext()) {
            int iIntValue9 = ((Number) it14.next()).intValue();
            e(iIntValue9, 0, ga.class, Boolean.TRUE);
            e(iIntValue9, 0, ha.class, Boolean.FALSE);
        }
        Iterator it15 = ph5.c0.i(1023475761, 1023541297).iterator();
        while (it15.hasNext()) {
            int iIntValue10 = ((Number) it15.next()).intValue();
            e(iIntValue10, 0, p6.class, Boolean.TRUE);
            e(iIntValue10, 0, q6.class, Boolean.FALSE);
        }
        Boolean bool11 = Boolean.TRUE;
        e(1023606833, 0, b8.class, bool11);
        Boolean bool12 = Boolean.FALSE;
        e(1023606833, 0, c8.class, bool12);
        e(1023672369, 0, ca.class, bool11);
        e(1023672369, 0, da.class, bool12);
        e(956301361, 0, u6.class, bool11);
        e(956301361, 0, w6.class, bool12);
        e(1076887601, 0, f7.class, bool11);
        e(1076887601, 0, g7.class, bool12);
        e(771751985, 0, f8.class, bool11);
        e(771751985, 0, g8.class, bool12);
        e(1157627953, 0, x7.class, bool11);
        e(1157627953, 0, y7.class, bool12);
        Iterator it16 = ph5.c0.i(973078577, 975175729).iterator();
        while (it16.hasNext()) {
            int iIntValue11 = ((Number) it16.next()).intValue();
            e(iIntValue11, 0, l.class, Boolean.TRUE);
            e(iIntValue11, 0, n.class, Boolean.FALSE);
        }
        Boolean bool13 = Boolean.TRUE;
        e(974127153, 0, n8.class, bool13);
        Boolean bool14 = Boolean.FALSE;
        e(974127153, 0, o8.class, bool14);
        e(977272881, 0, i8.class, bool13);
        e(977272881, 0, j8.class, bool14);
        e(976224305, 0, x8.class, bool13);
        e(976224305, 0, y8.class, bool14);
        e(978321457, 0, l9.class, bool13);
        e(978321457, 0, m9.class, bool14);
        e(979370033, 0, s7.class, bool13);
        e(979370033, 0, t7.class, bool14);
        e(855638065, 0, af.class, bool13);
        e(855638065, 0, cf.class, bool14);
        e(939524145, 0, ra.class, bool13);
        e(939524145, 0, sa.class, bool14);
        Iterator it17 = ph5.c0.i(889192497, 922746929).iterator();
        while (it17.hasNext()) {
            f(this, ((Number) it17.next()).intValue(), ge.class, null, 4, null);
        }
        Iterator it18 = ph5.c0.i(85, 86).iterator();
        while (it18.hasNext()) {
            f(this, ((Number) it18.next()).intValue(), xe.class, null, 4, null);
        }
        f(this, 1077936177, k5.class, null, 4, null);
        Boolean bool15 = Boolean.TRUE;
        e(989855793, 0, n7.class, bool15);
        Boolean bool16 = Boolean.FALSE;
        e(989855793, 0, o7.class, bool16);
        e(1057030193, 0, j7.class, bool15);
        e(1057030193, 0, l7.class, bool16);
        e(67, 0, no.class, bool15);
        e(67, 0, oo.class, bool16);
        e(1078984753, 0, um.class, bool15);
        e(1078984753, 0, vm.class, bool16);
        e(-2080374735, 0, xm.class, bool15);
        e(-2080374735, 0, ym.class, bool16);
        e(1080033329, 0, bn.class, bool15);
        e(1080033329, 0, cn.class, bool16);
        e(91, 0, ma.class, bool15);
        e(91, 0, na.class, bool16);
        e(1140850737, 0, xa.class, bool15);
        e(1140850737, 0, ya.class, bool16);
        e(1627390001, 0, yg.class, bool15);
        e(-2097151951, 0, h6.class, bool15);
        f(this, -1879048173, si.class, null, 4, null);
        f(this, 1191182385, nm.class, null, 4, null);
        e(-2113929167, 0, a6.class, bool15);
        e(-2113929167, 0, b6.class, bool16);
        e(-2130706383, 0, a6.class, bool15);
        e(-2130706383, 0, b6.class, bool16);
        Iterator it19 = ph5.c0.i(1207959601, 1224736817).iterator();
        while (it19.hasNext()) {
            int iIntValue12 = ((Number) it19.next()).intValue();
            e(iIntValue12, 0, a7.class, Boolean.TRUE);
            e(iIntValue12, 0, c7.class, Boolean.FALSE);
        }
        g(49, 5, h2.class, true, kt.f191690d);
        g(49, 5, t2.class, false, lt.f191748d);
        if (oy4.l.f323156b.a(RepairerConfigMvvmItem_AskShare.class, true)) {
            e(49, 68, p3.class, Boolean.TRUE);
            e(49, 68, t3.class, Boolean.FALSE);
        }
        d();
    }

    public static void f(nt ntVar, int i16, Class cls, Boolean bool, int i17, Object obj) {
        if ((i17 & 4) != 0) {
            bool = null;
        }
        ntVar.e(i16, 0, cls, bool);
    }

    public a0 a(int i16) throws IllegalAccessException, InstantiationException {
        Class<h2> cls = (Class) ((LinkedHashMap) this.f191943b).get(Integer.valueOf(i16));
        if (cls == null) {
            cls = h2.class;
        }
        h2 h2VarNewInstance = cls.newInstance();
        kotlin.jvm.internal.o.f(h2VarNewInstance, "newInstance(...)");
        return h2VarNewInstance;
    }

    /* JADX WARN: Removed duplicated region for block: B:191:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0200  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int b(com.tencent.mm.storage.i8 r15) {
        /*
            Method dump skipped, instructions count: 589
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.nt.b(com.tencent.mm.storage.i8):int");
    }

    public a0 c(int i16) throws IllegalAccessException, InstantiationException {
        Class<h2> cls = (Class) ((LinkedHashMap) this.f191943b).get(Integer.valueOf(i16));
        if (cls == null) {
            cls = h2.class;
        }
        h2 h2VarNewInstance = cls.newInstance();
        kotlin.jvm.internal.o.f(h2VarNewInstance, "newInstance(...)");
        return h2VarNewInstance;
    }

    public final void d() {
        for (Map.Entry entry : this.f191943b.entrySet()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ItemFactoryNew", "[printHashCode] hash:" + ((Number) entry.getKey()).intValue() + ", " + ((Class) entry.getValue()).getName(), null);
        }
    }

    public final void e(int i16, int i17, Class cls, Boolean bool) {
        jt jtVar = f191941e;
        Map map = this.f191943b;
        if (bool != null) {
            map.put(Integer.valueOf(jtVar.a(i16, i17, bool.booleanValue(), 0)), cls);
        } else {
            map.put(Integer.valueOf(jtVar.a(i16, i17, true, 0)), cls);
            map.put(Integer.valueOf(jtVar.a(i16, i17, false, 0)), cls);
        }
    }

    public final void g(int i16, int i17, Class cls, boolean z16, di5.l lVar) {
        if (oy4.l.f323156b.a(RepairerConfigMvvmItem_ItemFactoryCustomSupport.class, false)) {
            Integer numValueOf = Integer.valueOf(i16);
            Map map = this.f191945d;
            Object linkedHashMap = map.get(numValueOf);
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap();
                map.put(numValueOf, linkedHashMap);
            }
            Map map2 = (Map) linkedHashMap;
            Integer numValueOf2 = Integer.valueOf(i17);
            Object arrayList = map2.get(numValueOf2);
            if (arrayList == null) {
                arrayList = new ArrayList();
                map2.put(numValueOf2, arrayList);
            }
            List list = (List) arrayList;
            int size = list.size() + 1;
            list.add(new ht(i16, i17, z16, cls, size, lVar));
            this.f191943b.put(Integer.valueOf(f191941e.a(i16, i17, z16, size)), cls);
        }
    }
}

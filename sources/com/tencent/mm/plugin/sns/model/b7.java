package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import nt0.kc;

/* loaded from: classes4.dex */
public class b7 {

    /* renamed from: J */
    public static a7 f154292J;

    /* renamed from: a */
    public String f154293a = "";

    /* renamed from: b */
    public boolean f154294b = false;

    /* renamed from: c */
    public long f154295c = 3600;

    /* renamed from: d */
    public long f154296d = 86400;

    /* renamed from: e */
    public int f154297e = 5;

    /* renamed from: f */
    public int f154298f = 5;

    /* renamed from: g */
    public int f154299g = 50;

    /* renamed from: h */
    public int f154300h = 30;

    /* renamed from: i */
    public int f154301i = 5;

    /* renamed from: j */
    public long f154302j = 0;

    /* renamed from: k */
    public int f154303k = 0;

    /* renamed from: l */
    public final Map f154304l = new HashMap();

    /* renamed from: m */
    public long f154305m = 0;

    /* renamed from: n */
    public final List f154306n = new ArrayList();

    /* renamed from: o */
    public boolean f154307o = false;

    /* renamed from: p */
    public long f154308p = 0;

    /* renamed from: q */
    public int f154309q = 2;

    /* renamed from: r */
    public boolean f154310r = false;

    /* renamed from: s */
    public boolean f154311s = false;

    /* renamed from: t */
    public boolean f154312t = false;

    /* renamed from: u */
    public final jx3.t f154313u = new jx3.t();

    /* renamed from: v */
    public jx3.u f154314v = null;

    /* renamed from: w */
    public jx3.u f154315w = null;

    /* renamed from: x */
    public long f154316x = 0;

    /* renamed from: y */
    public long f154317y = 0;

    /* renamed from: z */
    public long f154318z = 0;
    public String A = "";
    public long B = 0;
    public jx3.u C = null;
    public jx3.u D = null;
    public int E = 0;
    public long F = 0;
    public final t6 G = new t6();
    public LinkedList H = new LinkedList();
    public final com.tencent.mm.modelbase.u0 I = new u6(this);

    public static /* synthetic */ LinkedList a(b7 b7Var) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager");
        LinkedList linkedList = b7Var.H;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager");
        return linkedList;
    }

    public static /* synthetic */ int b(b7 b7Var) {
        SnsMethodCalculate.markStartTimeMs("access$1500", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager");
        b7Var.getClass();
        SnsMethodCalculate.markEndTimeMs("access$1500", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager");
        return 50;
    }

    public static void c(b7 b7Var, LinkedList linkedList) {
        SnsMethodCalculate.markStartTimeMs("access$700", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager");
        b7Var.getClass();
        SnsMethodCalculate.markStartTimeMs("updateFinderTier", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager");
        if (b7Var.f154314v != null) {
            hz3.e eVar = hz3.e.f265863a;
            eVar.g("1:\u4f18\u5148\u7ea7\u4f4e\u4e8e\u672a\u8bfb\u8df3\u8f6c\u66dd\u5149");
            eVar.a(1);
        } else {
            hz3.e.f265863a.j(linkedList, b7Var.f154317y);
        }
        SnsMethodCalculate.markEndTimeMs("updateFinderTier", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager");
        SnsMethodCalculate.markEndTimeMs("access$700", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager");
    }

    public void d(long j16) {
        String str;
        String str2;
        SnsMethodCalculate.markStartTimeMs("checkExposeFeeds", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager");
        if (this.f154294b) {
            jx3.t tVar = this.f154313u;
            if (!x8.L0(tVar.f284560d) && !this.f154311s) {
                List list = this.f154306n;
                if (x8.L0(list)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUnreadTipManager", "curExposeIdList isNullOrNil, return", null);
                    SnsMethodCalculate.markEndTimeMs("checkExposeFeeds", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager");
                    return;
                }
                long jLongValue = ((Long) ((ArrayList) list).get(0)).longValue();
                if (com.tencent.mm.sdk.platformtools.m2.g() <= 1) {
                    Iterator it = ((ArrayList) list).iterator();
                    while (it.hasNext()) {
                        pw3.x0.t0(((Long) it.next()).longValue());
                    }
                }
                long j17 = this.f154316x;
                if (j17 == 0 || j16 != j17) {
                    str = "MicroMsg.SnsUnreadTipManager";
                } else {
                    this.E++;
                    str = "MicroMsg.SnsUnreadTipManager";
                    if (this.F == 0 && j16 == j17) {
                        this.F = kc.e();
                    }
                }
                Iterator it5 = tVar.f284560d.iterator();
                while (it5.hasNext()) {
                    jx3.u uVar = (jx3.u) it5.next();
                    if (uVar == this.f154314v) {
                        ArrayList arrayList = new ArrayList();
                        Iterator it6 = uVar.f284563d.iterator();
                        while (it6.hasNext()) {
                            Long l16 = (Long) it6.next();
                            if (l16.longValue() >= jLongValue) {
                                arrayList.add(l16);
                            }
                        }
                        LinkedList linkedList = uVar.f284563d;
                        linkedList.removeAll(arrayList);
                        if (x8.L0(linkedList)) {
                            this.f154314v = null;
                        }
                    } else {
                        uVar.f284563d.removeAll(list);
                    }
                }
                long j18 = this.f154305m;
                if (j18 == 0 || jLongValue > j18) {
                    str2 = str;
                } else {
                    str2 = str;
                    com.tencent.mm.sdk.platformtools.m2.j(str2, "alreadyReachFirstFaultItem:%s, %s <= %s", Boolean.valueOf(this.f154310r), Long.valueOf(jLongValue), Long.valueOf(this.f154305m));
                    this.f154310r = true;
                    this.f154316x = 0L;
                    tVar.f284561e = 0L;
                }
                com.tencent.mm.sdk.platformtools.m2.j(str2, "firstExposeId:%s, unreadCount:%s", pw3.x0.t0(jLongValue), Integer.valueOf(tVar.f284560d.size()));
                SnsMethodCalculate.markStartTimeMs("dumpTargetInfo", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager");
                String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                SnsMethodCalculate.markEndTimeMs("dumpTargetInfo", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager");
            }
        }
        SnsMethodCalculate.markEndTimeMs("checkExposeFeeds", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager");
    }

    public void e() {
        SnsMethodCalculate.markStartTimeMs("doReportExpose", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager");
        if (!this.f154294b) {
            SnsMethodCalculate.markEndTimeMs("doReportExpose", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager");
            return;
        }
        long j16 = this.B;
        jx3.u uVar = this.C;
        jx3.u uVar2 = this.D;
        LinkedList linkedList = new LinkedList(this.f154313u.f284560d);
        int i16 = this.E;
        long j17 = this.F;
        String str = this.A;
        this.E = 0;
        this.F = 0L;
        l4.xd().post(new z6(this, uVar, linkedList, uVar2, j17, str, i16, j16));
        SnsMethodCalculate.markEndTimeMs("doReportExpose", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager");
    }

    /* JADX WARN: Removed duplicated region for block: B:173:0x025e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f() {
        /*
            Method dump skipped, instructions count: 637
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.model.b7.f():void");
    }

    public long g() {
        SnsMethodCalculate.markStartTimeMs("getLastUnreadTipFaultItemReadCache", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager");
        if (!i(this.f154314v)) {
            SnsMethodCalculate.markEndTimeMs("getLastUnreadTipFaultItemReadCache", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager");
            return -1L;
        }
        long jLongValue = ((Long) this.f154314v.f284563d.peek()).longValue();
        SnsMethodCalculate.markEndTimeMs("getLastUnreadTipFaultItemReadCache", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager");
        return jLongValue;
    }

    public final boolean h(jx3.u uVar) {
        SnsMethodCalculate.markStartTimeMs("isInvalidFault", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager");
        boolean zL0 = x8.L0(uVar.f284563d);
        LinkedList linkedList = uVar.f284563d;
        if (zL0 || linkedList.size() < this.f154297e || x8.H1(uVar.f284564e) > this.f154296d || x8.H1(uVar.f284564e) < this.f154295c || uVar.f284565f == 2) {
            SnsMethodCalculate.markEndTimeMs("isInvalidFault", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager");
            return true;
        }
        int i16 = 0;
        for (int i17 = 0; i17 < linkedList.size(); i17++) {
            SnsInfo snsInfoE1 = l4.ic().e1(((Long) linkedList.get(i17)).longValue());
            if (snsInfoE1 == null || (snsInfoE1.field_sourceType & 2) != 0) {
                i16++;
            }
        }
        boolean z16 = i16 < this.f154297e;
        SnsMethodCalculate.markEndTimeMs("isInvalidFault", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager");
        return z16;
    }

    public final boolean i(jx3.u uVar) {
        SnsMethodCalculate.markStartTimeMs("targetItemEnable", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager");
        boolean z16 = (uVar == null || x8.L0(uVar.f284563d)) ? false : true;
        SnsMethodCalculate.markEndTimeMs("targetItemEnable", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager");
        return z16;
    }

    public void j() {
        SnsMethodCalculate.markStartTimeMs("updateExposeFeeds", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager");
        if (this.f154294b) {
            SnsMethodCalculate.markStartTimeMs("getNewExposeFeedId", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager");
            ArrayList arrayList = new ArrayList();
            Map mapDa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).da();
            if (mapDa == null || mapDa.size() == 0) {
                SnsMethodCalculate.markEndTimeMs("getNewExposeFeedId", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager");
            } else {
                for (Map.Entry entry : new HashMap(mapDa).entrySet()) {
                    if (!((Boolean) entry.getValue()).booleanValue()) {
                        arrayList.add(Long.valueOf(pw3.x0.E0((String) entry.getKey())));
                    }
                }
                Collections.sort(arrayList);
                if (x8.L0(arrayList)) {
                    SnsMethodCalculate.markEndTimeMs("getNewExposeFeedId", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager");
                } else {
                    SnsMethodCalculate.markEndTimeMs("getNewExposeFeedId", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager");
                }
            }
            synchronized (this.f154306n) {
                try {
                    ((ArrayList) this.f154306n).clear();
                    if (x8.L0(arrayList)) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUnreadTipManager", "checkExposeFeeds newExposeSnsId isNullOrNil, return", null);
                    } else {
                        ((ArrayList) this.f154306n).addAll(arrayList);
                        long j16 = this.f154316x;
                        if (j16 != 0 && this.f154318z == 0) {
                            if (((ArrayList) this.f154306n).contains(Long.valueOf(j16))) {
                                this.f154318z = kc.e();
                            }
                        }
                    }
                } finally {
                    SnsMethodCalculate.markEndTimeMs("updateExposeFeeds", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager");
                }
            }
        }
    }
}

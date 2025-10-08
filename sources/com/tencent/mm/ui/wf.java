package com.tencent.mm.ui;

import android.util.SparseArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes9.dex */
public class wf {

    /* renamed from: h */
    public static wf f197841h;

    /* renamed from: a */
    public int f197842a = 0;

    /* renamed from: b */
    public final SparseIntArray f197843b = new SparseIntArray();

    /* renamed from: c */
    public final SparseArray f197844c = new SparseArray();

    /* renamed from: d */
    public final ArrayList f197845d = new ArrayList();

    /* renamed from: e */
    public final SparseArray f197846e = new SparseArray();

    /* renamed from: f */
    public long f197847f = 0;

    /* renamed from: g */
    public boolean f197848g = false;

    /* JADX WARN: Removed duplicated region for block: B:52:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(boolean r10) {
        /*
            r9 = this;
            java.lang.String r0 = "MicroMsg.PlusMenaDataManager"
            r1 = 0
            r9.b(r10)     // Catch: java.lang.Exception -> L7
            goto Lf
        L7:
            r10 = move-exception
            java.lang.String r2 = ""
            java.lang.Object[] r3 = new java.lang.Object[r1]
            com.tencent.mm.sdk.platformtools.m2.n(r0, r10, r2, r3)
        Lf:
            android.util.SparseArray r10 = r9.f197846e
            r10.clear()
            r9.f197842a = r1
            r2 = r1
        L17:
            java.util.ArrayList r3 = r9.f197845d
            int r4 = r3.size()
            if (r1 >= r4) goto L7c
            java.lang.Object r3 = r3.get(r1)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            android.util.SparseArray r4 = r9.f197844c
            java.lang.Object r4 = r4.get(r3)
            com.tencent.mm.ui.dg r4 = (com.tencent.mm.ui.dg) r4
            com.tencent.mm.ui.fg r5 = com.tencent.mm.ui.hg.f(r3)
            if (r5 != 0) goto L38
            goto L79
        L38:
            com.tencent.mm.ui.eg r6 = new com.tencent.mm.ui.eg
            r6.<init>(r5)
            r10.put(r2, r6)
            android.util.SparseIntArray r5 = r9.f197843b
            int r5 = r5.get(r3)
            int r7 = r4.f195406b
            r8 = 1
            if (r7 != r8) goto L4f
            int r4 = r4.f195407c
            if (r5 != r4) goto L70
        L4f:
            r4 = 20
            if (r3 != r4) goto L77
            java.lang.Class<x20.i> r3 = x20.i.class
            bv4.m r3 = bv4.n0.c(r3)
            x20.i r3 = (x20.i) r3
            w20.e r3 = (w20.e) r3
            r3.getClass()
            ke0.a r3 = ke0.a.g()
            r4 = 262159(0x4000f, float:3.67363E-40)
            r5 = 266248(0x41008, float:3.73093E-40)
            boolean r3 = r3.b(r4, r5)
            if (r3 == 0) goto L77
        L70:
            r6.f195441a = r8
            int r3 = r9.f197842a
            int r3 = r3 + r8
            r9.f197842a = r3
        L77:
            int r2 = r2 + 1
        L79:
            int r1 = r1 + 1
            goto L17
        L7c:
            int r1 = r3.size()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            int r10 = r10.size()
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            java.lang.Object[] r10 = new java.lang.Object[]{r1, r10}
            java.lang.String r1 = "dynaMenuOrder.size() %s menuDataMap.size() %s"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r10)
            r3.size()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.wf.a(boolean):void");
    }

    public final void b(boolean z16) {
        ArrayList arrayList;
        if (!z16) {
            if (!(this.f197844c.size() == 0 || System.currentTimeMillis() - this.f197847f > 3600000)) {
                return;
            }
        }
        System.currentTimeMillis();
        ho.j jVarB = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b();
        synchronized (jVarB) {
            if (!jVarB.f263485b) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.DynamicConfig", "DynamicConfig hadnot load", null);
                jVarB.f();
            }
            arrayList = new ArrayList();
            if (!com.tencent.mm.sdk.platformtools.x8.K0("TopRightMenu\\d*")) {
                for (String str : jVarB.f263484a.keySet()) {
                    if (str.matches("TopRightMenu\\d*")) {
                        arrayList.add((String) jVarB.f263484a.get(str));
                    }
                }
            }
            arrayList.size();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PlusMenaDataManager", "dynaConfigs size %d", Integer.valueOf(arrayList.size()));
        synchronized (this) {
            this.f197844c.clear();
            this.f197845d.clear();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Map mapC = com.tencent.mm.sdk.platformtools.da.c((String) it.next(), "Menu", null);
                if (mapC != null && mapC.size() != 0) {
                    int iD1 = com.tencent.mm.sdk.platformtools.x8.D1((String) mapC.get(".Menu.$id"), 0);
                    int iD12 = com.tencent.mm.sdk.platformtools.x8.D1((String) mapC.get(".Menu.$shownew"), 0);
                    int iD13 = com.tencent.mm.sdk.platformtools.x8.D1((String) mapC.get(".Menu.$seq"), 0);
                    int iD14 = com.tencent.mm.sdk.platformtools.x8.D1((String) mapC.get(".Menu.$order"), 0);
                    this.f197844c.put(iD1, new dg(iD1, iD12, iD13, iD14));
                    int i16 = 0;
                    while (i16 < this.f197845d.size() && ((dg) this.f197844c.get(((Integer) this.f197845d.get(i16)).intValue())).f195408d <= iD14) {
                        i16++;
                    }
                    this.f197845d.add(i16, Integer.valueOf(iD1));
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PlusMenaDataManager", "dynaMenuOrder size %d", Integer.valueOf(this.f197845d.size()));
            if (this.f197845d.size() == 0) {
                c();
            }
        }
        if (this.f197844c.size() != 0) {
            SparseIntArray sparseIntArray = this.f197843b;
            sparseIntArray.clear();
            String str2 = (String) nt0.n8.b().q().l(299010, null);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                for (String str3 : str2.split("\\|")) {
                    String[] strArrSplit = str3.split("\\:");
                    if (strArrSplit.length == 2) {
                        sparseIntArray.put(com.tencent.mm.sdk.platformtools.x8.D1(strArrSplit[0], 0), com.tencent.mm.sdk.platformtools.x8.D1(strArrSplit[1], 0));
                    }
                }
            }
            this.f197848g = true;
        }
        this.f197847f = System.currentTimeMillis();
    }

    public final void c() {
        SparseArray sparseArray = this.f197844c;
        sparseArray.clear();
        ArrayList arrayList = this.f197845d;
        arrayList.clear();
        String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("TopRightMenus");
        if (com.tencent.mm.sdk.platformtools.x8.K0(strD)) {
            return;
        }
        Map mapC = com.tencent.mm.sdk.platformtools.da.c(strD, "TopRightMenus", null);
        if (mapC == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.PlusMenaDataManager", "TopRightMenus is not right", null);
            return;
        }
        int i16 = 0;
        while (i16 < 100) {
            StringBuilder sb6 = new StringBuilder(".TopRightMenus.Menu");
            sb6.append(i16 == 0 ? "" : Integer.valueOf(i16));
            String string = sb6.toString();
            String str = (String) mapC.get(string + ".$id");
            if (str == null || com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                return;
            }
            sparseArray.put(com.tencent.mm.sdk.platformtools.x8.D1(str, 0), new dg(com.tencent.mm.sdk.platformtools.x8.D1(str, 0), com.tencent.mm.sdk.platformtools.x8.D1((String) mapC.get(string + ".$shownew"), 0), com.tencent.mm.sdk.platformtools.x8.D1((String) mapC.get(string + ".$seq"), 0), 0));
            arrayList.add(Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.D1(str, 0)));
            i16++;
        }
    }
}

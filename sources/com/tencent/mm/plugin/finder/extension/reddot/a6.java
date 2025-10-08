package com.tencent.mm.plugin.finder.extension.reddot;

import android.util.SparseArray;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.g20;
import com.tencent.mm.plugin.finder.storage.oc0;
import com.tencent.mm.plugin.finder.storage.ya0;
import com.tencent.wcdb.core.Table;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.bn3;
import wq4.cn3;
import wq4.d47;
import wq4.ol;

/* loaded from: classes9.dex */
public final class a6 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f99578a;

    /* renamed from: b, reason: collision with root package name */
    public final int f99579b;

    /* renamed from: c, reason: collision with root package name */
    public final int f99580c;

    /* renamed from: d, reason: collision with root package name */
    public final int f99581d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f99582e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f99583f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f99584g;

    /* renamed from: h, reason: collision with root package name */
    public int f99585h;

    /* renamed from: i, reason: collision with root package name */
    public final s5 f99586i;

    /* renamed from: j, reason: collision with root package name */
    public final int f99587j;

    /* renamed from: k, reason: collision with root package name */
    public d47 f99588k;

    /* renamed from: l, reason: collision with root package name */
    public ol f99589l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f99590m;

    public a6() {
        boolean z16;
        a20 a20Var = a20.f118939a;
        boolean z17 = false;
        if (((Boolean) a20Var.G().p()).booleanValue()) {
            z16 = true;
        } else {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            z16 = false;
        }
        if (z16 || vs4.c.a()) {
            z17 = true;
        } else {
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        }
        this.f99578a = z17;
        this.f99579b = 60;
        this.f99580c = 3600;
        this.f99581d = 86400;
        this.f99582e = oh5.h.a(w5.f100188d);
        this.f99583f = oh5.h.a(y5.f100246d);
        this.f99584g = oh5.h.a(x5.f100213d);
        this.f99586i = s5.f100121d;
        this.f99587j = oc0.f120146a.D() ? ((Number) g20.f(g20.f119691a, a20Var, "\u53d1\u73b0\u9875\u7ea2\u70b9x\u540c\u5c4f\u9650\u5236pctr\u8ba1\u7b97\u65f6\u957f", iw1.c0.clicfg_finder_red_dot_x_strategy_pctr_cal_time, 90, false, ya0.f120701d, 8, null)).intValue() : ((Number) ((o32.g) ((oh5.n) oc0.f120159j).getValue()).p()).intValue();
    }

    public final void a(String str, int i16) {
        boolean z16;
        if (i16 <= 0) {
            boolean z17 = true;
            if (((Boolean) a20.f118939a.G().p()).booleanValue()) {
                z16 = true;
            } else {
                String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                z16 = false;
            }
            if (!z16 && !vs4.c.a()) {
                String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                z17 = false;
            }
            if (!z17) {
                ah0.z.a(np2.b.f313277b, "xStrategy_bt_err", false, null, null, false, false, new t5(str), 60, null);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.o("FinderRedDotFreqCtrlXStrategy", "checkBusinessType " + i16 + " error uuid=" + str, new Object[0]);
            Exception exc = new Exception("FinderRedDotFreqCtrlXStrategy");
            StringBuilder sb6 = new StringBuilder("checkBusinessType ");
            sb6.append(i16);
            j42.c.a(exc, sb6.toString());
        }
    }

    public final void b() {
        boolean z16;
        com.tencent.mm.sdk.platformtools.m2.j("FinderRedDotFreqCtrlXStrategy", "[clear]", null);
        f().clear();
        d6 d6Var = d6.f99655a;
        try {
            boolean z17 = false;
            if (((Boolean) a20.f118939a.G().p()).booleanValue()) {
                z16 = true;
            } else {
                String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                z16 = false;
            }
            if (z16 || vs4.c.a()) {
                z17 = true;
            } else {
                String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            }
            if (z17) {
                com.tencent.mm.sdk.platformtools.m2.j("FinderRedDotHistoryRecordProvider", "delete all", null);
            }
            ((Table) ((oh5.n) d6.f99658d).getValue()).deleteObjects();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderRedDotHistoryRecordProvider", "[deleteAll] e:" + e16.getMessage(), null);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x003f, code lost:
    
        if (r5 > r3) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x004f, code lost:
    
        if (r5 > r3) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0054, code lost:
    
        if (r5 > r3) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0059, code lost:
    
        if (r5 > r3) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x005c, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:?, code lost:
    
        return r5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int c(int r5, int r6) {
        /*
            r4 = this;
            r0 = 0
            if (r5 >= r6) goto L4
            goto L5c
        L4:
            com.tencent.mm.plugin.finder.storage.a20 r1 = com.tencent.mm.plugin.finder.storage.a20.f118939a
            o32.g r1 = r1.G()
            java.lang.Object r1 = r1.p()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            r2 = 1
            if (r1 != 0) goto L1b
            java.lang.String r1 = com.tencent.mm.sdk.platformtools.z.f182616a
            r1 = r0
            goto L1c
        L1b:
            r1 = r2
        L1c:
            if (r1 != 0) goto L27
            boolean r1 = vs4.c.a()
            if (r1 != 0) goto L27
            java.lang.String r1 = com.tencent.mm.sdk.platformtools.z.f182616a
            goto L28
        L27:
            r0 = r2
        L28:
            int r1 = r4.f99581d
            int r3 = r4.f99587j
            if (r0 == 0) goto L57
            com.tencent.mm.plugin.finder.extension.reddot.s5 r0 = r4.f99586i
            int r0 = r0.ordinal()
            if (r0 == 0) goto L52
            if (r0 == r2) goto L4b
            r1 = 2
            if (r0 != r1) goto L45
            int r5 = r5 - r6
            int r6 = r4.f99579b
            int r5 = r5 / r6
            if (r5 <= r3) goto L43
        L41:
            r0 = r3
            goto L5c
        L43:
            r0 = r5
            goto L5c
        L45:
            oh5.j r5 = new oh5.j
            r5.<init>()
            throw r5
        L4b:
            int r5 = r5 - r6
            int r6 = r4.f99580c
            int r5 = r5 / r6
            if (r5 <= r3) goto L43
            goto L41
        L52:
            int r5 = r5 - r6
            int r5 = r5 / r1
            if (r5 <= r3) goto L43
            goto L41
        L57:
            int r5 = r5 - r6
            int r5 = r5 / r1
            if (r5 <= r3) goto L43
            goto L41
        L5c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.extension.reddot.a6.c(int, int):int");
    }

    public final void d(String str, int i16, int i17, LinkedList linkedList) {
        LinkedList linkedList2 = new LinkedList();
        for (int i18 = 0; i18 < i17; i18++) {
            cn3 cn3Var = new cn3();
            cn3Var.set(0, Integer.valueOf(i18));
            linkedList2.add(cn3Var);
        }
        boolean z16 = this.f99578a;
        if (z16) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(str);
            sb6.append(" [fixHistoryRecordItems] businessType=");
            sb6.append(i16);
            sb6.append(",diffDay=");
            sb6.append(i17);
            sb6.append(",before fix item=");
            ArrayList arrayList = new ArrayList(ph5.d0.q(linkedList, 10));
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                cn3 cn3Var2 = (cn3) it.next();
                arrayList.add(cn3Var2.getInteger(0) + ":(" + cn3Var2.getInteger(1) + ',' + cn3Var2.getInteger(2) + ')');
            }
            sb6.append(arrayList);
            com.tencent.mm.sdk.platformtools.m2.j("FinderRedDotFreqCtrlXStrategy", sb6.toString(), null);
        }
        Iterator it5 = linkedList.iterator();
        kotlin.jvm.internal.o.f(it5, "iterator(...)");
        int integer = i17;
        while (it5.hasNext()) {
            Object next = it5.next();
            kotlin.jvm.internal.o.f(next, "next(...)");
            cn3 cn3Var3 = (cn3) next;
            it5.remove();
            cn3Var3.set(0, Integer.valueOf(cn3Var3.getInteger(0) + i17));
            if (cn3Var3.getInteger(0) == integer) {
                linkedList2.add(cn3Var3);
                integer++;
            } else if (cn3Var3.getInteger(0) > integer) {
                int integer2 = cn3Var3.getInteger(0);
                while (integer < integer2) {
                    cn3 cn3Var4 = new cn3();
                    cn3Var4.set(0, Integer.valueOf(integer));
                    linkedList2.add(cn3Var4);
                    integer++;
                }
                linkedList2.add(cn3Var3);
                integer = cn3Var3.getInteger(0) + 1;
            } else {
                cn3Var3.getInteger(0);
            }
        }
        linkedList.clear();
        linkedList.addAll(ph5.n0.I0(linkedList2, this.f99587j));
        if (z16) {
            StringBuilder sb7 = new StringBuilder("[fixHistoryRecordItems] businessType=");
            sb7.append(i16);
            sb7.append(",after fix item=");
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(linkedList, 10));
            Iterator it6 = linkedList.iterator();
            while (it6.hasNext()) {
                cn3 cn3Var5 = (cn3) it6.next();
                arrayList2.add(cn3Var5.getInteger(0) + ":(" + cn3Var5.getInteger(1) + ',' + cn3Var5.getInteger(2) + ')');
            }
            sb7.append(arrayList2);
            com.tencent.mm.sdk.platformtools.m2.j("FinderRedDotFreqCtrlXStrategy", sb7.toString(), null);
        }
    }

    public final List e() {
        LinkedList list;
        ol olVar = this.f99589l;
        LinkedList list2 = olVar != null ? olVar.getList(0) : null;
        boolean z16 = list2 == null || list2.isEmpty();
        List linkedList = ph5.p0.f327427d;
        if (!z16) {
            ol olVar2 = this.f99589l;
            LinkedList list3 = olVar2 != null ? olVar2.getList(0) : null;
            return list3 == null ? linkedList : list3;
        }
        boolean z17 = this.f99590m;
        boolean z18 = this.f99578a;
        if (!z17) {
            if (z18) {
                com.tencent.mm.sdk.platformtools.m2.j("FinderRedDotFreqCtrlXStrategy", "[getBusinessTypeList] but disable x strategy!", null);
            }
            return linkedList;
        }
        d47 d47Var = this.f99588k;
        if (d47Var != null && (list = d47Var.getList(1)) != null) {
            linkedList = new LinkedList(list);
        }
        List listD0 = ph5.n0.D0(linkedList, new u5(this));
        if (z18) {
            StringBuilder sb6 = new StringBuilder("[getBusinessTypeList] before sorted list=");
            d47 d47Var2 = this.f99588k;
            sb6.append(d47Var2 != null ? d47Var2.getList(1) : null);
            sb6.append(";after sorted list=");
            sb6.append(listD0);
            sb6.append(";pctrMap=");
            sb6.append(g());
            sb6.append(";pctrCalTime=");
            sb6.append(this.f99587j);
            com.tencent.mm.sdk.platformtools.m2.j("FinderRedDotFreqCtrlXStrategy", sb6.toString(), null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("FinderRedDotFreqCtrlXStrategy", "[getBusinessTypeList] sorted list=" + listD0, null);
        }
        return listD0;
    }

    public final List f() {
        return (List) ((oh5.n) this.f99582e).getValue();
    }

    public final SparseArray g() {
        return (SparseArray) this.f99583f.getValue();
    }

    public final String h(List list) {
        if (list == null) {
            return "";
        }
        if (list.isEmpty()) {
            return "Empty";
        }
        StringBuilder sb6 = new StringBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zc0.b bVar = (zc0.b) it.next();
            byte[] bArr = bVar.f443473c;
            if (bArr == null || bArr.length == 0) {
                sb6.append("businessType=" + bVar.f443471a + " data is null!");
            } else {
                bn3 bn3VarB = d6.f99655a.b(bVar);
                sb6.append(String.valueOf(bn3VarB != null ? z9.e(bn3VarB) : null));
            }
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x035e A[Catch: all -> 0x0464, LOOP:1: B:120:0x0358->B:122:0x035e, LOOP_END, TryCatch #2 {, blocks: (B:28:0x0077, B:30:0x009a, B:33:0x00a1, B:35:0x00a7, B:38:0x00ae, B:39:0x00bb, B:41:0x0108, B:46:0x0131, B:47:0x0146, B:53:0x016d, B:54:0x016e, B:119:0x034b, B:120:0x0358, B:122:0x035e, B:123:0x0372, B:124:0x037b, B:130:0x0395, B:131:0x0396, B:132:0x03db, B:138:0x0402, B:139:0x0403, B:140:0x0435, B:142:0x043b, B:143:0x044c, B:147:0x045f, B:148:0x0460, B:150:0x0462, B:151:0x0463, B:56:0x0191, B:57:0x0192, B:45:0x0128, B:58:0x0193, B:59:0x01a0, B:61:0x01a6, B:62:0x01b1, B:64:0x01b7, B:74:0x01d0, B:76:0x01d4, B:79:0x01de, B:81:0x01e6, B:83:0x01ef, B:85:0x0215, B:89:0x024f, B:86:0x022c, B:88:0x0238, B:82:0x01e9, B:90:0x0258, B:91:0x0265, B:93:0x026b, B:103:0x0287, B:105:0x028b, B:110:0x02a8, B:113:0x02f2, B:114:0x0310, B:116:0x0314, B:117:0x0327, B:109:0x029f, B:96:0x027a, B:67:0x01c3, B:48:0x0147, B:49:0x014b, B:51:0x0151, B:125:0x037c, B:126:0x0380, B:128:0x0386, B:42:0x0119, B:106:0x0290, B:133:0x03dc, B:134:0x03eb, B:136:0x03f1), top: B:166:0x0077, inners: #0, #1, #3, #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x037c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void i(wq4.d47 r18, wq4.ol r19) {
        /*
            Method dump skipped, instructions count: 1160
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.extension.reddot.a6.i(wq4.d47, wq4.ol):void");
    }

    public final boolean j(long j16, long j17) {
        boolean z16;
        boolean z17;
        int iOrdinal;
        if (((Boolean) a20.f118939a.G().p()).booleanValue()) {
            z16 = true;
        } else {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            z16 = false;
        }
        if (z16 || vs4.c.a()) {
            z17 = true;
        } else {
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            z17 = false;
        }
        if (z17 && (iOrdinal = this.f99586i.ordinal()) != 0) {
            if (iOrdinal != 1) {
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(j16);
                Calendar calendar2 = Calendar.getInstance();
                calendar2.setTimeInMillis(j17);
                if (calendar.get(1) != calendar2.get(1) || calendar.get(5) != calendar2.get(5) || calendar.get(2) != calendar2.get(2) || calendar.get(11) != calendar2.get(11) || calendar.get(12) != calendar2.get(12)) {
                    return false;
                }
            } else {
                Calendar calendar3 = Calendar.getInstance();
                calendar3.setTimeInMillis(j16);
                Calendar calendar4 = Calendar.getInstance();
                calendar4.setTimeInMillis(j17);
                if (calendar3.get(1) != calendar4.get(1) || calendar3.get(5) != calendar4.get(5) || calendar3.get(2) != calendar4.get(2) || calendar3.get(11) != calendar4.get(11)) {
                    return false;
                }
            }
            return true;
        }
        return com.tencent.mm.sdk.platformtools.x8.T0(j16, j17);
    }

    public final void k(bn3 bn3Var) {
        LinkedList<cn3> list = bn3Var.getList(1);
        kotlin.jvm.internal.o.f(list, "getRecord_items(...)");
        for (cn3 cn3Var : list) {
            cn3Var.set(0, Integer.valueOf(cn3Var.getInteger(0) + 1));
        }
        LinkedList list2 = bn3Var.getList(1);
        cn3 cn3Var2 = new cn3();
        cn3Var2.set(0, 0);
        list2.add(0, cn3Var2);
        if (bn3Var.getList(1).size() > this.f99587j) {
            LinkedList list3 = bn3Var.getList(1);
            kotlin.jvm.internal.o.f(list3, "getRecord_items(...)");
            ah0.v.c0(list3, new z5(this));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.Object] */
    public final void l(String str, int i16, int i17, bn3 bn3Var) {
        oh5.f0 f0Var;
        int integer;
        bn3 next;
        int integer2 = 0;
        if (bn3Var == null) {
            List listF = f();
            kotlin.jvm.internal.o.f(listF, "<get-historyRecords>(...)");
            synchronized (listF) {
                Iterator it = listF.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((bn3) next).getInteger(0) == i17) {
                            break;
                        }
                    } else {
                        next = 0;
                        break;
                    }
                }
            }
            bn3Var = next;
        }
        if (bn3Var != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            LinkedList<cn3> list = bn3Var.getList(1);
            if (list != null) {
                integer = 0;
                for (cn3 cn3Var : list) {
                    integer2 += cn3Var.getInteger(1);
                    integer += cn3Var.getInteger(2);
                }
            } else {
                integer = 0;
            }
            float f16 = integer2 > 0 ? integer / integer2 : 0.0f;
            Float f17 = (Float) g().get(i17);
            oh5.l lVar = (oh5.l) ((SparseArray) ((oh5.n) this.f99584g).getValue()).get(i17);
            StringBuilder sb6 = new StringBuilder();
            sb6.append(str);
            sb6.append(" [updatePctr] businessType=");
            sb6.append(i17);
            sb6.append(" timeCost=");
            sb6.append(System.currentTimeMillis() - jCurrentTimeMillis);
            sb6.append(" updateTime=");
            sb6.append(i16);
            sb6.append(" pctr from ");
            sb6.append(f17);
            sb6.append('(');
            sb6.append(lVar != null ? (Integer) lVar.f319908e : null);
            sb6.append('/');
            sb6.append(lVar != null ? (Integer) lVar.f319907d : null);
            sb6.append(") to ");
            sb6.append(f16);
            sb6.append('(');
            sb6.append(integer);
            sb6.append('/');
            sb6.append(integer2);
            sb6.append("),pctrCalTime=");
            sb6.append(this.f99587j);
            com.tencent.mm.sdk.platformtools.m2.j("FinderRedDotFreqCtrlXStrategy", sb6.toString(), null);
            g().put(i17, Float.valueOf(f16));
            ((SparseArray) ((oh5.n) this.f99584g).getValue()).put(i17, new oh5.l(Integer.valueOf(integer2), Integer.valueOf(integer)));
            this.f99585h = i16;
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderRedDotFreqCtrlXStrategy", str + " [updatePctr] but " + i17 + " record is null!", null);
        }
    }
}

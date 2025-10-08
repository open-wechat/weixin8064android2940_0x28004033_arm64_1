package com.tencent.mm.plugin.wallet_core.ui;

import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.plugin.wallet_core.model.FavorPayInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* loaded from: classes10.dex */
public class g0 {

    /* renamed from: a, reason: collision with root package name */
    public final me4.j0 f170247a;

    /* renamed from: b, reason: collision with root package name */
    public Map f170248b;

    /* renamed from: c, reason: collision with root package name */
    public Map f170249c;

    public g0(me4.j0 j0Var) {
        LinkedList linkedList;
        this.f170247a = null;
        this.f170248b = null;
        this.f170249c = null;
        nh5.a.d(null, j0Var);
        this.f170247a = j0Var;
        this.f170248b = new HashMap();
        LinkedList linkedList2 = j0Var.f304553h;
        if (linkedList2 != null) {
            for (int i16 = 0; i16 < linkedList2.size(); i16++) {
                me4.i1 i1Var = (me4.i1) linkedList2.get(i16);
                this.f170248b.put(i1Var.f304534h + "", i1Var);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavorLogicHelper", "func[initData] favorList null", null);
        }
        this.f170249c = new HashMap();
        me4.k0 k0Var = j0Var.f304554i;
        if (k0Var == null || (linkedList = k0Var.f304566d) == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavorLogicHelper", "func[initData] favorComposeList null", null);
            return;
        }
        for (int i17 = 0; i17 < linkedList.size(); i17++) {
            me4.l0 l0Var = (me4.l0) linkedList.get(i17);
            this.f170249c.put(l0Var.f304569d, l0Var);
        }
    }

    public static List h(int i16, String str) {
        ArrayList arrayListA = ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().a(true);
        if (!(i16 != 0)) {
            return arrayListA;
        }
        ArrayList arrayList = new ArrayList();
        for (int i17 = 0; i17 < arrayListA.size(); i17++) {
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str) ? !((Bankcard) arrayListA.get(i17)).field_bankcardType.equals(str) : ((Bankcard) arrayListA.get(i17)).field_bankcardType.equals("CFT")) {
                arrayList.add((Bankcard) arrayListA.get(i17));
            }
        }
        return arrayList;
    }

    public static boolean j(FavorPayInfo favorPayInfo, Bankcard bankcard) {
        String str;
        List list;
        if (bankcard == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavorLogicHelper", "curBankcard null", null);
            return true;
        }
        if (favorPayInfo != null && !com.tencent.mm.sdk.platformtools.x8.K0(favorPayInfo.f169635d)) {
            if ((favorPayInfo.f169636e != 0) && !com.tencent.mm.sdk.platformtools.x8.K0(favorPayInfo.f169637f) && (list = favorPayInfo.f169640i) != null && list.contains(bankcard.field_bindSerial)) {
                return false;
            }
        }
        return (favorPayInfo.f169636e != 0) && (!(com.tencent.mm.sdk.platformtools.x8.K0(favorPayInfo.f169637f) || (str = bankcard.field_bankcardType) == null || str.equals(favorPayInfo.f169637f)) || (com.tencent.mm.sdk.platformtools.x8.K0(favorPayInfo.f169637f) && bankcard.field_bankcardType.equals("CFT")));
    }

    public static String[] k(String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return null;
        }
        return str.split("-");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String a(java.lang.String r9) {
        /*
            r8 = this;
            java.lang.Class<pb0.a3> r0 = pb0.a3.class
            bv4.m r0 = bv4.n0.c(r0)
            pb0.a3 r0 = (pb0.a3) r0
            rf4.x1 r0 = r0.Ma()
            r1 = 1
            java.util.ArrayList r0 = r0.a(r1)
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r4 = 0
            r5 = r4
        L1d:
            int r6 = r0.size()
            if (r5 >= r6) goto L35
            java.lang.Object r6 = r0.get(r5)
            com.tencent.mm.plugin.wallet_core.model.Bankcard r6 = (com.tencent.mm.plugin.wallet_core.model.Bankcard) r6
            java.lang.String r6 = r6.field_bankcardType
            java.lang.Integer r7 = java.lang.Integer.valueOf(r4)
            r2.put(r6, r7)
            int r5 = r5 + 1
            goto L1d
        L35:
            java.lang.String[] r9 = k(r9)
            if (r9 == 0) goto L70
            r0 = r4
        L3c:
            int r5 = r9.length
            if (r0 >= r5) goto L70
            r5 = r9[r0]
            java.util.Map r6 = r8.f170248b
            java.util.HashMap r6 = (java.util.HashMap) r6
            java.lang.Object r6 = r6.get(r5)
            me4.i1 r6 = (me4.i1) r6
            if (r6 == 0) goto L6a
            int r7 = r6.f304541r
            if (r7 == 0) goto L53
            r7 = r1
            goto L54
        L53:
            r7 = r4
        L54:
            if (r7 == 0) goto L6a
            java.lang.String r7 = r6.f304542s
            boolean r7 = r2.containsKey(r7)
            if (r7 != 0) goto L66
            java.lang.String r6 = r6.f304542s
            boolean r6 = com.tencent.mm.sdk.platformtools.x8.K0(r6)
            if (r6 == 0) goto L6d
        L66:
            r3.add(r5)
            goto L6d
        L6a:
            r3.add(r5)
        L6d:
            int r0 = r0 + 1
            goto L3c
        L70:
            int r9 = r3.size()
            if (r9 != 0) goto L79
            java.lang.String r9 = "0"
            return r9
        L79:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
        L7e:
            int r0 = r3.size()
            if (r4 >= r0) goto Lae
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Object r1 = r3.get(r4)
            java.lang.String r1 = (java.lang.String) r1
            r0.append(r1)
            java.lang.String r1 = ""
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r9.append(r0)
            int r0 = r3.size()
            int r0 = r0 + (-1)
            if (r4 >= r0) goto Lab
            java.lang.String r0 = "-"
            r9.append(r0)
        Lab:
            int r4 = r4 + 1
            goto L7e
        Lae:
            java.lang.String r9 = r9.toString()
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.wallet_core.ui.g0.a(java.lang.String):java.lang.String");
    }

    public Map b(String str, boolean z16) {
        LinkedList linkedList;
        f0 f0Var;
        HashMap map = new HashMap();
        me4.k0 k0Var = this.f170247a.f304554i;
        if (k0Var == null || (linkedList = k0Var.f304566d) == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavorLogicHelper", "favorComposeList null or favorComposeList.favorComposeInfo null", null);
        } else {
            double d16 = ((HashMap) this.f170249c).containsKey(str) ? ((me4.l0) ((HashMap) this.f170249c).get(str)).f304570e : 0.0d;
            for (int i16 = 0; i16 < linkedList.size(); i16++) {
                me4.l0 l0Var = (me4.l0) linkedList.get(i16);
                String[] strArrK = k((!str.equals("0") || l0Var.equals("0")) ? (!l0Var.f304569d.startsWith(str) || str.equals(l0Var.f304569d)) ? null : l0Var.f304569d.replace(str.concat("-"), "") : l0Var.f304569d);
                if (strArrK != null && strArrK.length > 0) {
                    me4.i1 i1Var = (me4.i1) ((HashMap) this.f170248b).get(strArrK[0]);
                    if (i1Var != null) {
                        if ((i1Var.f304541r != 0) && !com.tencent.mm.sdk.platformtools.x8.K0(i1Var.f304542s) && i1Var.f304545v.size() <= 0 && ((z16 || !i1Var.f304542s.equalsIgnoreCase("CFT")) && ((f0Var = (f0) map.get(i1Var.f304542s)) == null || l0Var.f304570e > f0Var.f170227a.f304570e))) {
                            f0 f0Var2 = new f0();
                            f0Var2.f170227a = l0Var;
                            f0Var2.f170228b = i1Var.f304543t;
                            f0Var2.f170229c = l0Var.f304570e - d16;
                            String str2 = i1Var.f304542s;
                            f0Var2.f170230d = str2;
                            map.put(str2, f0Var2);
                        }
                    }
                }
            }
        }
        return map;
    }

    public String c(String str, boolean z16) {
        String[] strArrK = k(str);
        if (strArrK == null) {
            return "0";
        }
        StringBuilder sb6 = new StringBuilder();
        int i16 = 0;
        while (true) {
            if (i16 >= strArrK.length) {
                break;
            }
            me4.i1 i1Var = (me4.i1) this.f170248b.get(strArrK[i16] + "");
            if (i1Var != null) {
                if (!(i1Var.f304541r != 0) || (com.tencent.mm.sdk.platformtools.x8.K0(i1Var.f304542s) && !z16)) {
                    sb6.append(strArrK[i16]);
                    sb6.append("-");
                }
            }
            i16++;
        }
        return sb6.length() == 0 ? "0" : sb6.delete(sb6.length() - 1, sb6.length()).toString();
    }

    public Map d(String str, boolean z16) {
        LinkedList linkedList;
        int i16;
        HashMap map = new HashMap();
        me4.k0 k0Var = this.f170247a.f304554i;
        if (k0Var == null || (linkedList = k0Var.f304566d) == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavorLogicHelper", "favorComposeList null or favorComposeList.favorComposeInfo null", null);
        } else {
            double d16 = ((HashMap) this.f170249c).containsKey(str) ? ((me4.l0) ((HashMap) this.f170249c).get(str)).f304570e : 0.0d;
            char c16 = 0;
            int i17 = 0;
            while (i17 < linkedList.size()) {
                me4.l0 l0Var = (me4.l0) linkedList.get(i17);
                String[] strArrK = k((!str.equals("0") || l0Var.equals("0")) ? (!l0Var.f304569d.startsWith(str) || str.equals(l0Var.f304569d)) ? null : l0Var.f304569d.replace(str.concat("-"), "") : l0Var.f304569d);
                if (strArrK != null && strArrK.length > 0) {
                    me4.i1 i1Var = (me4.i1) ((HashMap) this.f170248b).get(strArrK[c16]);
                    if (i1Var != null) {
                        if ((i1Var.f304541r != 0 ? (char) 1 : c16) != 0) {
                            LinkedList linkedList2 = i1Var.f304545v;
                            if (linkedList2.size() > 0 && (z16 || !i1Var.f304542s.equalsIgnoreCase("CFT"))) {
                                Iterator it = linkedList2.iterator();
                                while (it.hasNext()) {
                                    String strB = yy0.j1.b((com.tencent.mm.protobuf.g) it.next());
                                    f0 f0Var = (f0) map.get(strB);
                                    if (f0Var != null) {
                                        i16 = i17;
                                        if (l0Var.f304570e > f0Var.f170227a.f304570e) {
                                        }
                                        i17 = i16;
                                    } else {
                                        i16 = i17;
                                    }
                                    f0 f0Var2 = new f0();
                                    f0Var2.f170227a = l0Var;
                                    f0Var2.f170228b = i1Var.f304543t;
                                    f0Var2.f170229c = l0Var.f304570e - d16;
                                    f0Var2.f170230d = i1Var.f304542s;
                                    map.put(strB, f0Var2);
                                    i17 = i16;
                                }
                            }
                        }
                    }
                }
                i17++;
                c16 = 0;
            }
        }
        return map;
    }

    public me4.l0 e(String str, boolean z16) {
        if (!"0".equals(str) && this.f170249c.containsKey(str)) {
            return (me4.l0) this.f170249c.get(str);
        }
        Iterator it = this.f170249c.keySet().iterator();
        while (it.hasNext()) {
            me4.l0 l0Var = (me4.l0) this.f170249c.get((String) it.next());
            LinkedList linkedList = l0Var.f304572g;
            if (linkedList != null && linkedList.size() != 0) {
                LinkedList linkedList2 = l0Var.f304572g;
                int size = linkedList2.size();
                Iterator it5 = linkedList2.iterator();
                int i16 = 0;
                while (it5.hasNext()) {
                    me4.j jVar = (me4.j) it5.next();
                    if (!this.f170248b.containsKey(jVar.f304546d)) {
                        break;
                    }
                    me4.i1 i1Var = (me4.i1) this.f170248b.get(jVar.f304546d);
                    if (i1Var.f304542s.equals("") && i1Var.f304545v.size() == 0 && (!z16 || i1Var.f304541r == 0)) {
                        i16++;
                    }
                }
                if (i16 > 0 && i16 == size) {
                    return l0Var;
                }
            }
        }
        return null;
    }

    public me4.l0 f(String str) {
        return (me4.l0) this.f170249c.get(str);
    }

    public FavorPayInfo g(String str) {
        FavorPayInfo favorPayInfo = new FavorPayInfo();
        Object obj = ((HashMap) this.f170249c).get(str);
        me4.j0 j0Var = this.f170247a;
        if (obj == null) {
            favorPayInfo.f169635d = "0";
            if (j0Var != null) {
                favorPayInfo.f169638g = j0Var.f304552g;
            }
            favorPayInfo.f169636e = 0;
            return favorPayInfo;
        }
        favorPayInfo.f169635d = str;
        if (j0Var != null) {
            favorPayInfo.f169638g = j0Var.f304552g;
        }
        favorPayInfo.f169636e = 0;
        String[] strArrK = k(str);
        if (strArrK == null) {
            return favorPayInfo;
        }
        int length = strArrK.length - 1;
        while (true) {
            if (length < 0) {
                break;
            }
            me4.i1 i1Var = (me4.i1) ((HashMap) this.f170248b).get(strArrK[length]);
            if (i1Var != null) {
                if (!(i1Var.f304541r != 0)) {
                    break;
                }
                favorPayInfo.f169636e = 1;
                LinkedList linkedList = i1Var.f304545v;
                if (linkedList != null && linkedList.size() > 0) {
                    favorPayInfo.f169640i = new LinkedList();
                    Iterator it = linkedList.iterator();
                    while (it.hasNext()) {
                        favorPayInfo.f169640i.add(yy0.j1.b((com.tencent.mm.protobuf.g) it.next()));
                    }
                }
                if (!com.tencent.mm.sdk.platformtools.x8.K0(i1Var.f304542s)) {
                    favorPayInfo.f169637f = i1Var.f304542s;
                    break;
                }
            }
            length--;
        }
        return favorPayInfo;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.List i() {
        /*
            r8 = this;
            java.lang.Class<pb0.a3> r0 = pb0.a3.class
            bv4.m r0 = bv4.n0.c(r0)
            pb0.a3 r0 = (pb0.a3) r0
            rf4.x1 r0 = r0.Ma()
            r1 = 1
            java.util.ArrayList r0 = r0.a(r1)
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            r3 = 0
            r4 = r3
        L18:
            int r5 = r0.size()
            if (r4 >= r5) goto L30
            java.lang.Object r5 = r0.get(r4)
            com.tencent.mm.plugin.wallet_core.model.Bankcard r5 = (com.tencent.mm.plugin.wallet_core.model.Bankcard) r5
            java.lang.String r5 = r5.field_bankcardType
            java.lang.Integer r6 = java.lang.Integer.valueOf(r3)
            r2.put(r5, r6)
            int r4 = r4 + 1
            goto L18
        L30:
            java.util.LinkedList r0 = new java.util.LinkedList
            r0.<init>()
            me4.j0 r4 = r8.f170247a
            java.util.LinkedList r4 = r4.f304553h
            if (r4 == 0) goto L6d
            r5 = r3
        L3c:
            int r6 = r4.size()
            if (r5 >= r6) goto L6d
            java.lang.Object r6 = r4.get(r5)
            me4.i1 r6 = (me4.i1) r6
            if (r6 == 0) goto L67
            int r7 = r6.f304541r
            if (r7 == 0) goto L50
            r7 = r1
            goto L51
        L50:
            r7 = r3
        L51:
            if (r7 == 0) goto L67
            java.lang.String r7 = r6.f304542s
            boolean r7 = r2.containsKey(r7)
            if (r7 != 0) goto L63
            java.lang.String r7 = r6.f304542s
            boolean r7 = com.tencent.mm.sdk.platformtools.x8.K0(r7)
            if (r7 == 0) goto L6a
        L63:
            r0.add(r6)
            goto L6a
        L67:
            r0.add(r6)
        L6a:
            int r5 = r5 + 1
            goto L3c
        L6d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.wallet_core.ui.g0.i():java.util.List");
    }
}

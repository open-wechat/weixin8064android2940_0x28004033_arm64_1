package com.tencent.mm.ui.contact;

import android.content.res.Resources;
import android.database.Cursor;
import android.os.Looper;
import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public class h6 extends n4 {
    public final Map A;
    public final Map B;
    public int C;
    public final j1 D;
    public final com.tencent.mm.sdk.platformtools.q3 E;
    public final es2.x F;
    public final int G;
    public final int H;
    public int I;

    /* renamed from: m, reason: collision with root package name */
    public List f193837m;

    /* renamed from: n, reason: collision with root package name */
    public Map f193838n;

    /* renamed from: o, reason: collision with root package name */
    public final Map f193839o;

    /* renamed from: p, reason: collision with root package name */
    public Map f193840p;

    /* renamed from: q, reason: collision with root package name */
    public final List f193841q;

    /* renamed from: r, reason: collision with root package name */
    public final List f193842r;

    /* renamed from: s, reason: collision with root package name */
    public final List f193843s;

    /* renamed from: t, reason: collision with root package name */
    public fs2.c f193844t;

    /* renamed from: u, reason: collision with root package name */
    public List f193845u;

    /* renamed from: v, reason: collision with root package name */
    public int f193846v;

    /* renamed from: w, reason: collision with root package name */
    public final Map f193847w;

    /* renamed from: x, reason: collision with root package name */
    public int[] f193848x;

    /* renamed from: y, reason: collision with root package name */
    public final List f193849y;

    /* renamed from: z, reason: collision with root package name */
    public Cursor f193850z;

    public h6(MMBaseSelectContactUI mMBaseSelectContactUI, List list, List list2, List list3, boolean z16, int i16) {
        super(mMBaseSelectContactUI, z16, i16);
        this.f193837m = new LinkedList();
        this.f193838n = null;
        this.f193839o = new HashMap();
        this.f193840p = null;
        this.f193846v = 0;
        this.f193847w = new HashMap();
        this.A = new HashMap();
        this.B = new HashMap();
        this.C = 0;
        this.D = new j1();
        this.E = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());
        this.F = new g6(this);
        this.G = 1;
        this.H = 1;
        this.I = 0;
        this.f193842r = list;
        this.f193841q = list2;
        this.f193843s = list3;
        this.f193849y = new ArrayList();
        y();
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0304  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void A(java.lang.String r25, boolean r26, boolean r27) {
        /*
            Method dump skipped, instructions count: 886
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.contact.h6.A(java.lang.String, boolean, boolean):void");
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.I;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.ui.contact.o4
    public com.tencent.mm.ui.contact.item.d j(int i16) throws Resources.NotFoundException {
        int size;
        int i17;
        com.tencent.mm.ui.contact.item.x0 x0Var;
        int i18;
        if (i16 >= this.I) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MultiSearchContactAdapter", "createDataItem err %d %d", Integer.valueOf(i16), Integer.valueOf(this.I));
            return null;
        }
        List list = this.f193837m;
        boolean z16 = this.f194115g;
        k4 k4Var = this.f194112d;
        int i19 = this.G;
        if (list == null || list.size() <= 0) {
            size = 0;
        } else {
            if (i16 < this.f193837m.size() + i19) {
                if (i16 == 0) {
                    String string = k4Var.getActivity().getString(R.string.ifx);
                    com.tencent.mm.ui.contact.item.n0 n0Var = new com.tencent.mm.ui.contact.item.n0(i16);
                    n0Var.f193980x = string;
                    return n0Var;
                }
                rg0.j1.i();
                com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n((String) this.f193837m.get(i16 - i19), true);
                com.tencent.mm.ui.contact.item.u uVar = new com.tencent.mm.ui.contact.item.u(i16);
                uVar.f(d3VarN);
                if (com.tencent.mm.storage.d3.E4(d3VarN.h1())) {
                    uVar.f193914e = false;
                    uVar.f193917h = false;
                    uVar.f193916g = false;
                    uVar.E = true;
                } else {
                    uVar.f193914e = this.f194114f;
                    uVar.f193917h = z16;
                    uVar.E = false;
                }
                return uVar;
            }
            size = this.f193837m.size() + i19 + 0;
        }
        int i26 = this.C;
        Map map = this.f193839o;
        int i27 = 3;
        if (i16 < i26) {
            for (String str : this.f193845u) {
                if (((HashMap) this.f193838n).get(str) == null) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MultiSearchContactAdapter", "word:%s, position:%d, count:%d", str, Integer.valueOf(i16), Integer.valueOf(this.I));
                } else {
                    int size2 = ((List) ((HashMap) this.f193838n).get(str)).size();
                    if (z() && size2 > i27) {
                        if (!((Boolean) ((HashMap) map).get(str)).booleanValue()) {
                            size2 = i27;
                        }
                        int i28 = this.H;
                        if (i16 < size + size2 + i19 + i28) {
                            i17 = i16 - size;
                            break;
                        }
                        i18 = size2 + i19 + i28;
                        size += i18;
                        i27 = 3;
                    } else {
                        if (i16 < size + size2 + i19) {
                            i17 = i16 - size;
                            break;
                        }
                        i18 = size2 + i19;
                        size += i18;
                        i27 = 3;
                    }
                }
            }
            str = null;
            i17 = 0;
            i26 = size;
        } else {
            str = null;
            i17 = 0;
        }
        if (str == null) {
            int i29 = i16 - i26;
            HashMap map2 = (HashMap) this.A;
            if (map2.get(Integer.valueOf(i29)) != null) {
                String str2 = (String) map2.get(Integer.valueOf(i29));
                com.tencent.mm.ui.contact.item.n0 n0Var2 = new com.tencent.mm.ui.contact.item.n0(i16);
                n0Var2.f193980x = str2;
                return n0Var2;
            }
            Cursor cursor = this.f193850z;
            Iterator it = map2.keySet().iterator();
            int i36 = 0;
            while (it.hasNext()) {
                if (i29 > ((Integer) it.next()).intValue()) {
                    i36++;
                }
            }
            if (!cursor.moveToPosition(i29 - i36)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MultiSearchContactAdapter", "create contact item error: position=%d, %d", Integer.valueOf(i16), Integer.valueOf(this.I));
                return null;
            }
            com.tencent.mm.storage.d3 d3Var = new com.tencent.mm.storage.d3();
            d3Var.convertFrom(this.f193850z);
            com.tencent.mm.ui.contact.item.u uVar2 = new com.tencent.mm.ui.contact.item.u(i16);
            uVar2.f(d3Var);
            if (com.tencent.mm.storage.d3.E4(d3Var.h1())) {
                uVar2.f193914e = false;
                uVar2.f193917h = false;
                uVar2.f193916g = false;
                uVar2.E = true;
            } else {
                uVar2.f193914e = this.f194114f;
                uVar2.f193917h = z16;
                uVar2.E = false;
            }
            return uVar2;
        }
        if (i17 == 0) {
            String string2 = "\"" + str + "\"";
            if (!z()) {
                string2 = k4Var.getActivity().getResources().getString(R.string.ffq);
            }
            com.tencent.mm.ui.contact.item.n0 n0Var3 = new com.tencent.mm.ui.contact.item.n0(i16);
            n0Var3.f193980x = string2;
            x0Var = n0Var3;
        } else if (i17 > ((!z() || ((Boolean) ((HashMap) map).get(str)).booleanValue()) ? ((List) ((HashMap) this.f193838n).get(str)).size() : 3)) {
            boolean z17 = !((Boolean) ((HashMap) map).get(str)).booleanValue();
            com.tencent.mm.ui.contact.item.a1 a1Var = new com.tencent.mm.ui.contact.item.a1(i16);
            a1Var.B = R.string.ffq;
            a1Var.C = z17;
            x0Var = a1Var;
        } else {
            fs2.w wVar = (fs2.w) ((List) ((HashMap) this.f193838n).get(str)).get(i17 - 1);
            if (wVar.f233141a > 0) {
                com.tencent.mm.ui.contact.item.u uVar3 = new com.tencent.mm.ui.contact.item.u(i16);
                uVar3.B = wVar;
                uVar3.f193914e = this.f194114f;
                uVar3.f193932w = true;
                uVar3.f193931v = i17 + 1;
                int i37 = wVar.f233142b;
                int i38 = wVar.f233143c;
                uVar3.f193930u = i37;
                uVar3.f193929t = i38;
                x0Var = uVar3;
            } else {
                x0Var = new com.tencent.mm.ui.contact.item.x0(i16);
            }
        }
        x0Var.f193925p = str;
        if (x0Var instanceof com.tencent.mm.ui.contact.item.a) {
            x0Var.f193897z = (fs2.q) ((HashMap) this.f193840p).get(str);
        }
        x0Var.f193928s = this.f194116h;
        return x0Var;
    }

    @Override // com.tencent.mm.ui.contact.o4
    public void k() {
        h();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiSearchContactAdapter", "finish!", null);
        r();
    }

    @Override // com.tencent.mm.ui.contact.o4
    public int m() {
        return this.f193837m.size();
    }

    @Override // com.tencent.mm.ui.contact.o4
    public boolean n(AdapterView adapterView, View view, int i16, long j16) {
        k4 k4Var = this.f194112d;
        com.tencent.mm.ui.contact.item.d item = getItem(i16 - k4Var.M3().getHeaderViewsCount());
        if (item instanceof com.tencent.mm.ui.contact.item.a1) {
            Map map = this.f193839o;
            HashMap map2 = (HashMap) map;
            map2.put(item.f193925p, Boolean.valueOf(!((Boolean) map2.get(r4)).booleanValue()));
            A(null, true, false);
            k4Var.M3().setSelection(k4Var.M3().getSelectedItemPosition());
            return true;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(item.f193925p) || !(item instanceof com.tencent.mm.ui.contact.item.u)) {
            return false;
        }
        com.tencent.mm.storage.d3 d3Var = ((com.tencent.mm.ui.contact.item.u) item).A;
        boolean zContains = this.f193841q.contains(d3Var.h1());
        Map map3 = this.f193847w;
        if (zContains) {
            HashMap map4 = (HashMap) map3;
            if (map4.get(item.f193925p) != null) {
                ((LinkedList) map4.get(item.f193925p)).remove(d3Var.h1());
            }
        } else {
            HashMap map5 = (HashMap) map3;
            if (map5.get(item.f193925p) == null) {
                map5.put(item.f193925p, new LinkedList());
            }
            ((LinkedList) map5.get(item.f193925p)).add(d3Var.h1());
        }
        j1 j1Var = this.D;
        j1Var.f194030a = null;
        j1Var.f194031b = null;
        ((LinkedList) j1Var.f194032c).clear();
        return false;
    }

    @Override // com.tencent.mm.ui.contact.o4
    public boolean o(com.tencent.mm.ui.contact.item.d dVar) throws Resources.NotFoundException {
        int i16 = dVar.f193911b + 1;
        if (i16 >= this.I) {
            return true;
        }
        int i17 = this.C;
        if (i16 >= i17) {
            if (((HashMap) this.A).get(Integer.valueOf(i16 - i17)) != null) {
                return true;
            }
        }
        if (this.f193837m.size() > 0 && i16 == this.f193837m.size() + this.G) {
            return true;
        }
        if (i16 >= this.C) {
            return false;
        }
        com.tencent.mm.ui.contact.item.d dVarJ = j(i16);
        return dVarJ == null && (dVarJ instanceof com.tencent.mm.ui.contact.item.n0);
    }

    @Override // com.tencent.mm.ui.contact.n4
    public void r() {
        ((HashMap) this.f193847w).clear();
        ((HashMap) this.f193839o).clear();
        y();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0089  */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.util.List] */
    @Override // com.tencent.mm.ui.contact.n4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void s(java.lang.String r7, int[] r8, boolean r9) {
        /*
            r6 = this;
            java.util.HashMap r9 = new java.util.HashMap
            r9.<init>()
            r6.f193838n = r9
            java.util.HashMap r9 = new java.util.HashMap
            r9.<init>()
            r6.f193840p = r9
            java.util.List r9 = r6.f193837m
            r9.clear()
            android.database.Cursor r9 = r6.f193850z
            if (r9 == 0) goto L2b
            r9.close()
            r9 = 0
            r6.f193850z = r9
            java.util.Map r9 = r6.A
            java.util.HashMap r9 = (java.util.HashMap) r9
            r9.clear()
            java.util.Map r9 = r6.B
            java.util.HashMap r9 = (java.util.HashMap) r9
            r9.clear()
        L2b:
            r9 = 0
            r6.I = r9
            java.util.LinkedList r0 = new java.util.LinkedList
            r0.<init>()
            java.lang.String r1 = " "
            java.lang.String[] r1 = r7.split(r1)
            int r2 = r1.length
            r3 = r9
        L3b:
            if (r3 >= r2) goto L4f
            r4 = r1[r3]
            java.lang.String r5 = r4.trim()
            boolean r5 = com.tencent.mm.sdk.platformtools.x8.K0(r5)
            if (r5 != 0) goto L4c
            r0.add(r4)
        L4c:
            int r3 = r3 + 1
            goto L3b
        L4f:
            java.util.Map r1 = r6.f193847w
            java.util.HashMap r1 = (java.util.HashMap) r1
            java.util.Set r1 = r1.keySet()
            r0.addAll(r1)
            java.util.List r1 = r6.f193845u
            if (r1 == 0) goto L84
            int r1 = r0.size()
            java.util.List r2 = r6.f193845u
            int r2 = r2.size()
            if (r1 == r2) goto L6b
            goto L8a
        L6b:
            java.util.Iterator r1 = r0.iterator()
        L6f:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L84
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            java.util.List r3 = r6.f193845u
            boolean r2 = r3.contains(r2)
            if (r2 != 0) goto L6f
            goto L8a
        L84:
            java.util.List r1 = r6.f193845u
            if (r1 != 0) goto L89
            goto L8a
        L89:
            r0 = r1
        L8a:
            r6.f193845u = r0
            r6.f193846v = r9
            r6.f193848x = r8
            java.util.List r0 = r6.f193849y
            r1 = r0
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            r1.clear()
            int r1 = r8.length
        L99:
            if (r9 >= r1) goto Laa
            r2 = r8[r9]
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r3 = r0
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            r3.add(r2)
            int r9 = r9 + 1
            goto L99
        Laa:
            java.util.List r8 = r6.f193845u
            java.lang.Object[] r7 = new java.lang.Object[]{r7, r8}
            java.lang.String r8 = "MicroMsg.MultiSearchContactAdapter"
            java.lang.String r9 = "doSearch: queryString:%s, queryWords:%s"
            com.tencent.mm.sdk.platformtools.m2.j(r8, r9, r7)
            r6.w()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.contact.h6.s(java.lang.String, int[], boolean):void");
    }

    @Override // com.tencent.mm.ui.contact.n4
    public int t(String str) {
        Map map = this.B;
        if (((HashMap) map).get(str) != null) {
            return ((Integer) ((HashMap) map).get(str)).intValue() + this.C;
        }
        return 0;
    }

    @Override // com.tencent.mm.ui.contact.n4
    public boolean v() {
        return z();
    }

    public final boolean w() {
        List list = this.f193849y;
        if (((ArrayList) list).size() <= 0 || this.f193845u.size() <= 0) {
            if (this.f193846v >= this.f193845u.size() - 1) {
                return true;
            }
            this.f193846v++;
            ((ArrayList) list).clear();
            for (int i16 : this.f193848x) {
                ((ArrayList) list).add(Integer.valueOf(i16));
            }
            w();
            return false;
        }
        HashSet hashSet = new HashSet();
        int iIntValue = ((Integer) ((ArrayList) list).remove(0)).intValue();
        fs2.t tVar = new fs2.t();
        tVar.f233111c = (String) this.f193845u.get(this.f193846v);
        tVar.f233115g = new int[]{iIntValue};
        tVar.f233118j = hashSet;
        tVar.f233121m = this.F;
        tVar.f233122n = this.E;
        if (iIntValue == 131075) {
            tVar.f233110b = 32;
            tVar.f233120l = hs2.a.f264698d;
        } else {
            tVar.f233110b = 16;
            tVar.f233120l = hs2.b.f264699d;
        }
        this.f193844t = ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ob(2, tVar);
        return false;
    }

    public String x() {
        Map map = this.f193847w;
        for (String str : ((HashMap) map).keySet()) {
            for (String str2 : (String[]) ((LinkedList) ((HashMap) map).get(str)).toArray(new String[0])) {
                if (!this.f193841q.contains(str2)) {
                    ((LinkedList) ((HashMap) map).get(str)).remove(str2);
                }
            }
        }
        Iterator it = ((HashMap) map).keySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String str3 = (String) it.next();
            if (((LinkedList) ((HashMap) map).get(str3)).size() == 0) {
                ((HashMap) map).remove(str3);
                break;
            }
        }
        String str4 = "";
        for (String str5 : this.f193845u) {
            if (!((HashMap) map).containsKey(str5)) {
                str4 = str4 + str5 + " ";
            }
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(str4) && z()) {
            str4 = " ";
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiSearchContactAdapter", "getRealSearchText %s", str4);
        return str4;
    }

    public final void y() {
        this.f193846v = 0;
        this.f193838n = new HashMap();
        this.f193840p = new HashMap();
        this.f193837m.clear();
        Cursor cursor = this.f193850z;
        if (cursor != null) {
            cursor.close();
            this.f193850z = null;
            this.A.clear();
            this.B.clear();
        }
        h();
        notifyDataSetChanged();
        if (this.f193844t != null) {
            ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ma(this.f193844t);
            this.f193844t = null;
        }
        h();
    }

    public final boolean z() {
        List list = this.f193845u;
        return list != null && list.size() > 1;
    }
}

package com.tencent.mm.wallet_core.ui;

import android.content.Context;
import android.util.SparseArray;
import com.tencent.mm.R;
import com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyExclusiveSelectContactUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.base.AlphabetScrollBar;
import com.tencent.mm.ui.contact.MMBaseSelectContactUI;
import com.tencent.mm.ui.contact.k4;
import com.tencent.mm.ui.contact.z4;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import r53.i3;

/* loaded from: classes7.dex */
public final class e2 extends z4 implements ht4.x0 {

    /* renamed from: n */
    public final c2 f200776n;

    /* renamed from: o */
    public HashMap f200777o;

    /* renamed from: p */
    public SparseArray f200778p;

    /* renamed from: q */
    public final List f200779q;

    /* renamed from: r */
    public List f200780r;

    /* renamed from: s */
    public int f200781s;

    public e2(MMBaseSelectContactUI mMBaseSelectContactUI, List list, boolean z16, boolean z17, c2 c2Var) {
        super((k4) mMBaseSelectContactUI, list, z16, z17, false);
        this.f200779q = new ArrayList();
        this.f200780r = new ArrayList();
        m2.j("MicroMsg.AlphabetContactAdapter", "create!", null);
        if (c2Var != null) {
            this.f200776n = c2Var;
        } else {
            this.f200776n = new c2();
        }
        com.tencent.mm.storage.f2 f2VarA = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a();
        c2 c2Var2 = this.f200776n;
        kotlin.jvm.internal.o.d(c2Var2);
        f2VarA.g1(c2Var2.f200766c);
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().a(this);
        s();
    }

    @Override // ht4.x0
    public void g(int i16, ht4.y0 stg, Object obj) {
        kotlin.jvm.internal.o.g(stg, "stg");
        kotlin.jvm.internal.o.g(obj, "obj");
        m2.j("MicroMsg.AlphabetContactAdapter", "onNotifyChange evnet = " + i16, null);
        m2.j("MicroMsg.AlphabetContactAdapter", "onNotifyChange stg = " + stg, null);
        m2.j("MicroMsg.AlphabetContactAdapter", "onNotifyChange obj = " + obj, null);
        d3 d3VarL = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().L(obj.toString());
        if (d3VarL == null || !d3VarL.u2()) {
            return;
        }
        s();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        int size = this.f200780r.size();
        SparseArray sparseArray = this.f200778p;
        return size + (sparseArray != null ? sparseArray.size() : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.ui.contact.o4
    public com.tencent.mm.ui.contact.item.d j(int i16) {
        com.tencent.mm.ui.contact.item.u uVar;
        SparseArray sparseArray = this.f200778p;
        kotlin.jvm.internal.o.d(sparseArray);
        boolean z16 = false;
        if (sparseArray.indexOfKey(i16) >= 0) {
            SparseArray sparseArray2 = this.f200778p;
            kotlin.jvm.internal.o.d(sparseArray2);
            Object obj = sparseArray2.get(i16);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            y1 y1Var = new y1(i16);
            y1Var.f200914x = (String) obj;
            y1Var.f193912c = false;
            if (i16 == 0 && this.f200781s > 0) {
                z16 = true;
            }
            y1Var.f200915y = z16;
            uVar = y1Var;
        } else {
            int i17 = i16;
            int i18 = 0;
            do {
                SparseArray sparseArray3 = this.f200778p;
                kotlin.jvm.internal.o.d(sparseArray3);
                if (i18 > sparseArray3.size()) {
                    break;
                }
                SparseArray sparseArray4 = this.f200778p;
                kotlin.jvm.internal.o.d(sparseArray4);
                if (sparseArray4.indexOfKey(i17) >= 0) {
                    i18++;
                }
                i17--;
            } while (i17 >= 0);
            d3 d3Var = ((f2) ((ArrayList) this.f200780r).get(i16 - i18)).f200785b;
            com.tencent.mm.ui.contact.item.u uVar2 = new com.tencent.mm.ui.contact.item.u(i16);
            uVar2.f(d3Var);
            c2 c2Var = this.f200776n;
            if (!x8.K0(c2Var.f200766c)) {
                uVar2.f193926q = c2Var.f200766c;
            }
            if (d3.E4(d3Var.h1())) {
                uVar2.f193914e = false;
                uVar2.f193917h = false;
                uVar2.f193916g = false;
                uVar2.E = true;
            } else {
                uVar2.f193914e = this.f194114f;
                uVar2.f193917h = this.f194115g;
                uVar2.E = false;
            }
            uVar2.f193912c = false;
            uVar2.F = false;
            uVar = uVar2;
        }
        return uVar;
    }

    @Override // com.tencent.mm.ui.contact.o4
    public void k() {
        h();
        m2.j("MicroMsg.AlphabetContactAdapter", "finish!", null);
        this.f200780r.clear();
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().e(this);
    }

    @Override // com.tencent.mm.ui.contact.o4
    public int m() {
        return 0;
    }

    @Override // com.tencent.mm.ui.contact.o4
    public boolean o(com.tencent.mm.ui.contact.item.d item) {
        kotlin.jvm.internal.o.g(item, "item");
        int i16 = item.f193911b + 1;
        SparseArray sparseArray = this.f200778p;
        kotlin.jvm.internal.o.d(sparseArray);
        return sparseArray.indexOfKey(i16) >= 0;
    }

    @Override // com.tencent.mm.ui.contact.z4
    public int r(String header) {
        kotlin.jvm.internal.o.g(header, "header");
        int iHashCode = header.hashCode();
        if (iHashCode == -1010580210 ? header.equals("openIm") : !(iHashCode == 8593 ? !header.equals("\u2191") : !(iHashCode == 1772656 && header.equals("\u1f50d")))) {
            return 0;
        }
        HashMap map = this.f200777o;
        if (map != null) {
            kotlin.jvm.internal.o.d(map);
            if (map.containsKey(header)) {
                HashMap map2 = this.f200777o;
                kotlin.jvm.internal.o.d(map2);
                Object obj = map2.get(header);
                kotlin.jvm.internal.o.d(obj);
                return ((Number) obj).intValue() + this.f194112d.M3().getHeaderViewsCount();
            }
        }
        return -1;
    }

    @Override // com.tencent.mm.ui.contact.z4
    public void s() {
        String str = null;
        m2.j("MicroMsg.AlphabetContactAdapter", "resetData", null);
        ((ArrayList) this.f200780r).clear();
        ArrayList arrayList = (ArrayList) this.f200779q;
        arrayList.clear();
        HashMap map = this.f200777o;
        if (map != null) {
            map.clear();
        } else {
            this.f200777o = new HashMap();
        }
        SparseArray sparseArray = this.f200778p;
        if (sparseArray != null) {
            sparseArray.clear();
        } else {
            this.f200778p = new SparseArray();
        }
        c2 c2Var = this.f200776n;
        boolean z16 = c2Var.f200764a;
        Object obj = this.f194112d;
        if (z16) {
            List listO1 = !x8.K0(c2Var.f200765b) ? x8.O1(c2Var.f200765b, ",") : null;
            if (x8.L0(listO1)) {
                ((ArrayList) this.f200780r).clear();
            } else {
                int i16 = 1;
                if (listO1 != null) {
                    ((ArrayList) this.f200780r).clear();
                    int size = listO1.size();
                    for (int i17 = 0; i17 < size; i17++) {
                        d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().n((String) listO1.get(i17), true);
                        com.tencent.mm.storage.e2 e2VarG0 = !x8.K0(c2Var.f200766c) ? ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().G0(c2Var.f200766c) : null;
                        d90.g1 g1Var = (d90.g1) bv4.n0.c(d90.g1.class);
                        kotlin.jvm.internal.o.d(d3VarN);
                        ((c90.v0) g1Var).getClass();
                        ((ArrayList) this.f200780r).add(new f2(t25.b.f360362a.c(0, d3VarN, e2VarG0), d3VarN));
                    }
                }
                if (((ArrayList) this.f200780r).size() > 0) {
                    ph5.g0.t(this.f200780r, d2.f200772d);
                    List listQ0 = ph5.n0.Q0(this.f200780r);
                    ArrayList arrayList2 = new ArrayList();
                    ((ArrayList) this.f200780r).clear();
                    int size2 = listQ0.size();
                    for (int i18 = 0; i18 < size2; i18++) {
                        if (d3.d4(((f2) listQ0.get(i18)).f200785b.h1())) {
                            ((ArrayList) this.f200780r).add(listQ0.get(i18));
                        } else {
                            arrayList2.add(listQ0.get(i18));
                        }
                    }
                    this.f200781s = ((ArrayList) this.f200780r).size();
                    this.f200780r = ph5.n0.T0(ph5.n0.r0(this.f200780r, arrayList2));
                }
                arrayList.add("\u1f50d");
                if (this.f200781s > 0) {
                    kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type android.content.Context");
                    String string = ((Context) obj).getString(R.string.gnl);
                    kotlin.jvm.internal.o.f(string, "getString(...)");
                    t(0, string);
                    arrayList.add("openIm");
                } else {
                    i16 = 0;
                }
                Iterator it = ((ArrayList) this.f200780r).iterator();
                int i19 = 0;
                while (it.hasNext()) {
                    int i26 = i19 + 1;
                    f2 f2Var = (f2) it.next();
                    int i27 = this.f200781s;
                    if (i19 < i27) {
                        i19 = i26;
                    } else {
                        String str2 = f2Var.f200784a.f360365c;
                        if (i19 != i27 || str2 == null) {
                            if (str != null && !kotlin.jvm.internal.o.b(str2, str) && str2 != null) {
                                t(i19 + i16, str2);
                                arrayList.add(str2);
                            }
                            i19 = i26;
                            str = str2;
                        } else {
                            t(i19 + i16, str2);
                            arrayList.add(str2);
                        }
                        i16++;
                        i19 = i26;
                        str = str2;
                    }
                }
            }
        }
        if (arrayList.size() > 0) {
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyExclusiveSelectContactUI");
            LuckyMoneyExclusiveSelectContactUI luckyMoneyExclusiveSelectContactUI = (LuckyMoneyExclusiveSelectContactUI) obj;
            String[] strArr = (String[]) arrayList.toArray(new String[0]);
            luckyMoneyExclusiveSelectContactUI.f137424J = strArr;
            AlphabetScrollBar alphabetScrollBar = luckyMoneyExclusiveSelectContactUI.f193523f;
            if (alphabetScrollBar != null) {
                alphabetScrollBar.setAlphabet(strArr);
            }
        }
        m2.j("MicroMsg.AlphabetContactAdapter", "memberList:%d headerPosMap=%s", Integer.valueOf(((ArrayList) this.f200780r).size()), String.valueOf(this.f200777o));
        h();
        notifyDataSetChanged();
    }

    public final void t(int i16, String str) {
        Integer numValueOf = Integer.valueOf(i16);
        HashMap map = this.f200777o;
        kotlin.jvm.internal.o.d(map);
        map.put(str, numValueOf);
        SparseArray sparseArray = this.f200778p;
        kotlin.jvm.internal.o.d(sparseArray);
        sparseArray.put(i16, str);
    }
}

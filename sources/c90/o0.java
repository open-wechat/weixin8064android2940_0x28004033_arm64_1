package c90;

import android.os.Looper;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.ui.contact.n4;
import d90.c1;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes7.dex */
public class o0 implements d90.a1, c1 {

    /* renamed from: a */
    public int f20953a;

    /* renamed from: b */
    public int f20954b;

    /* renamed from: c */
    public int f20955c;

    /* renamed from: d */
    public boolean f20956d;

    /* renamed from: e */
    public int f20957e;

    /* renamed from: f */
    public int f20958f;

    /* renamed from: g */
    public boolean f20959g;

    /* renamed from: h */
    public int f20960h;

    /* renamed from: i */
    public int f20961i;

    /* renamed from: j */
    public List f20962j;

    /* renamed from: k */
    public List f20963k;

    /* renamed from: l */
    public List f20964l;

    /* renamed from: m */
    public fs2.c f20965m;

    /* renamed from: n */
    public String f20966n;

    /* renamed from: o */
    public List f20967o;

    /* renamed from: p */
    public fs2.q f20968p;

    /* renamed from: q */
    public List f20969q;

    /* renamed from: r */
    public final boolean f20970r;

    /* renamed from: s */
    public final boolean f20971s;

    /* renamed from: t */
    public boolean f20972t;

    /* renamed from: u */
    public final n4 f20973u;

    /* renamed from: v */
    public d90.b1 f20974v;

    /* renamed from: w */
    public final boolean f20975w;

    /* renamed from: x */
    public final q3 f20976x;

    /* renamed from: y */
    public final es2.x f20977y;

    /* renamed from: z */
    public int f20978z;

    public o0(n4 n4Var, List list) {
        this.f20953a = Integer.MAX_VALUE;
        this.f20954b = Integer.MAX_VALUE;
        this.f20955c = Integer.MAX_VALUE;
        this.f20956d = true;
        this.f20957e = Integer.MAX_VALUE;
        this.f20958f = Integer.MAX_VALUE;
        this.f20959g = true;
        this.f20960h = Integer.MAX_VALUE;
        this.f20961i = Integer.MAX_VALUE;
        this.f20962j = null;
        this.f20963k = null;
        this.f20964l = null;
        this.f20970r = false;
        this.f20971s = false;
        this.f20972t = false;
        this.f20976x = new q3(Looper.getMainLooper());
        this.f20977y = new n0(this);
        this.f20978z = 0;
        this.f20973u = n4Var;
        h(list);
    }

    public static void a(o0 o0Var, List list, int i16) {
        if (o0Var.f20962j == null) {
            o0Var.f20962j = new LinkedList();
        }
        Iterator it = o0Var.f20962j.iterator();
        while (it.hasNext()) {
            if (((fs2.w) it.next()).f233142b == i16) {
                it.remove();
            }
        }
        if (list != null) {
            o0Var.f20962j.addAll(list);
        }
    }

    public final boolean b() {
        if (((ArrayList) this.f20967o).size() <= 0) {
            return true;
        }
        HashSet hashSet = new HashSet();
        int iIntValue = ((Integer) ((ArrayList) this.f20967o).remove(0)).intValue();
        fs2.t tVar = new fs2.t();
        tVar.f233111c = this.f20966n;
        tVar.f233115g = new int[]{iIntValue};
        tVar.f233118j = hashSet;
        tVar.f233121m = this.f20977y;
        tVar.f233122n = this.f20976x;
        if (iIntValue == 131075) {
            tVar.f233110b = 32;
            tVar.f233120l = hs2.a.f264698d;
        } else {
            tVar.f233110b = 16;
            tVar.f233120l = hs2.b.f264699d;
        }
        this.f20965m = ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ob(2, tVar);
        return false;
    }

    public com.tencent.mm.ui.contact.item.d c(int i16) {
        int i17 = (i16 - this.f20958f) - 1;
        com.tencent.mm.ui.contact.item.h hVar = new com.tencent.mm.ui.contact.item.h(i16);
        fs2.w wVar = (fs2.w) this.f20963k.get(i17);
        hVar.B = wVar;
        hVar.f193914e = this.f20973u.f194114f;
        hVar.f193932w = true;
        hVar.f193931v = i17 + 1;
        int i18 = wVar.f233142b;
        int i19 = wVar.f233143c;
        hVar.f193930u = i18;
        hVar.f193929t = i19;
        return hVar;
    }

    public com.tencent.mm.ui.contact.item.d d(int i16) {
        int i17 = (i16 - this.f20958f) - 1;
        com.tencent.mm.ui.contact.item.p pVar = new com.tencent.mm.ui.contact.item.p(i16);
        fs2.w wVar = (fs2.w) this.f20963k.get(i17);
        pVar.B = wVar;
        pVar.f193914e = this.f20973u.f194114f;
        pVar.f193932w = true;
        pVar.f193931v = i17 + 1;
        int i18 = wVar.f233142b;
        int i19 = wVar.f233143c;
        pVar.f193930u = i18;
        pVar.f193929t = i19;
        return pVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public com.tencent.mm.ui.contact.item.d e(int i16) {
        com.tencent.mm.ui.contact.item.a1 a1Var;
        com.tencent.mm.ui.contact.item.u uVar;
        com.tencent.mm.ui.contact.item.d dVarC;
        int i17 = this.f20953a;
        n4 n4Var = this.f20973u;
        if (i16 == i17) {
            dVarC = new com.tencent.mm.ui.contact.item.i0(i16);
            dVarC.f193932w = true;
        } else {
            int i18 = this.f20954b;
            if (i16 == i18) {
                dVarC = ((d90.z0) n4Var).a(R.string.fg7, i16);
            } else {
                int i19 = this.f20955c;
                if (i16 == i19) {
                    dVarC = ((d90.z0) n4Var).a(R.string.ffq, i16);
                } else {
                    int i26 = this.f20958f;
                    if (i16 == i26) {
                        dVarC = ((d90.z0) n4Var).a(R.string.ffp, i16);
                    } else {
                        int i27 = this.f20961i;
                        if (i16 == i27) {
                            dVarC = ((d90.z0) n4Var).a(R.string.ffo, i16);
                        } else {
                            if (i16 == this.f20957e) {
                                boolean z16 = this.f20956d;
                                a1Var = new com.tencent.mm.ui.contact.item.a1(i16);
                                a1Var.B = R.string.ffq;
                                a1Var.C = z16;
                            } else if (i16 == this.f20960h) {
                                boolean z17 = this.f20959g;
                                a1Var = new com.tencent.mm.ui.contact.item.a1(i16);
                                a1Var.B = R.string.ffp;
                                a1Var.C = z17;
                            } else {
                                if (i16 > i27) {
                                    int i28 = (i16 - i27) - 1;
                                    uVar = new com.tencent.mm.ui.contact.item.u(i16);
                                    fs2.w wVar = (fs2.w) this.f20964l.get(i28);
                                    uVar.B = wVar;
                                    uVar.f193914e = n4Var.f194114f;
                                    uVar.f193932w = true;
                                    uVar.f193931v = i28 + 1;
                                    int i29 = wVar.f233142b;
                                    int i36 = wVar.f233143c;
                                    uVar.f193930u = i29;
                                    uVar.f193929t = i36;
                                } else if (i16 > i26) {
                                    dVarC = this.f20975w ? ((d90.z0) n4Var).c(i16) : ((d90.z0) n4Var).d(i16);
                                } else if (i16 > i19) {
                                    int i37 = (i16 - i19) - 1;
                                    uVar = new com.tencent.mm.ui.contact.item.u(i16);
                                    fs2.w wVar2 = (fs2.w) ((LinkedList) this.f20962j).get(i37);
                                    uVar.B = wVar2;
                                    uVar.f193914e = n4Var.f194114f;
                                    uVar.f193932w = true;
                                    uVar.f193931v = i37 + 1;
                                    int i38 = wVar2.f233142b;
                                    int i39 = wVar2.f233143c;
                                    uVar.f193930u = i38;
                                    uVar.f193929t = i39;
                                    uVar.f193912c = this.f20970r;
                                    uVar.F = this.f20971s;
                                } else {
                                    a1Var = null;
                                    if (i16 > i18) {
                                        throw null;
                                    }
                                    m2.e("MicroMsg.MMSearchContactAdapter", "unkown position=%d", Integer.valueOf(i16));
                                }
                                dVarC = uVar;
                            }
                            dVarC = a1Var;
                        }
                    }
                }
            }
        }
        if (dVarC != null) {
            dVarC.f193925p = this.f20966n;
            if (dVarC instanceof com.tencent.mm.ui.contact.item.a) {
                ((com.tencent.mm.ui.contact.item.a) dVarC).f193897z = this.f20968p;
            }
            dVarC.f193928s = n4Var.f194116h;
        }
        return dVarC;
    }

    public com.tencent.mm.ui.contact.item.d f(int i16, int i17) {
        com.tencent.mm.ui.contact.item.n0 n0Var = new com.tencent.mm.ui.contact.item.n0(i17);
        n0Var.f193980x = this.f20973u.f194112d.getActivity().getResources().getString(i16);
        return n0Var;
    }

    public void g(String str, int[] iArr, boolean z16) {
        if (this.f20965m != null) {
            ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ma(this.f20965m);
            this.f20965m = null;
        }
        this.f20966n = str;
        ((ArrayList) this.f20967o).clear();
        for (int i16 : iArr) {
            ((ArrayList) this.f20967o).add(Integer.valueOf(i16));
        }
        m2.j("MicroMsg.MMSearchContactAdapter", "doSearch: query=%s", this.f20966n);
        b();
    }

    public final void h(List list) {
        this.f20969q = list;
        this.f20967o = new ArrayList();
        m2.j("MicroMsg.MMSearchContactAdapter", "Create!", null);
        i();
    }

    public void i() {
        m2.j("MicroMsg.MMSearchContactAdapter", "initData!", null);
        this.f20966n = null;
        this.f20954b = Integer.MAX_VALUE;
        this.f20955c = Integer.MAX_VALUE;
        this.f20956d = true;
        this.f20957e = Integer.MAX_VALUE;
        this.f20958f = Integer.MAX_VALUE;
        this.f20959g = true;
        this.f20960h = Integer.MAX_VALUE;
        this.f20961i = Integer.MAX_VALUE;
        this.f20962j = null;
        this.f20963k = null;
        this.f20964l = null;
        this.f20968p = null;
        this.f20978z = 0;
        n4 n4Var = this.f20973u;
        n4Var.h();
        n4Var.notifyDataSetChanged();
        if (this.f20965m != null) {
            ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ma(this.f20965m);
            this.f20965m = null;
        }
        n4Var.h();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j(String str, boolean z16, boolean z17) {
        int i16;
        int i17;
        List list = this.f20962j;
        int i18 = 0;
        int size = list == null ? 0 : ((LinkedList) list).size();
        List list2 = this.f20963k;
        int size2 = list2 == null ? 0 : list2.size();
        List list3 = this.f20964l;
        int size3 = list3 == null ? 0 : list3.size();
        this.f20954b = Integer.MAX_VALUE;
        if (size > 0) {
            this.f20955c = 0;
            if (size <= 3 || (size2 <= 0 && size3 <= 0)) {
                this.f20957e = Integer.MAX_VALUE;
                i18 = 0 + size + 1;
            } else {
                if (this.f20956d) {
                    i17 = 4;
                    this.f20957e = 4;
                } else {
                    i17 = size + 1 + 0;
                    this.f20957e = i17;
                }
                i18 = i17 + 1;
            }
        } else {
            this.f20955c = Integer.MAX_VALUE;
        }
        fs2.q qVar = this.f20968p;
        n4 n4Var = this.f20973u;
        if (qVar == null || qVar.f233101c.length <= 1 || n4Var.f194114f) {
            this.f20953a = Integer.MAX_VALUE;
        } else {
            this.f20953a = i18;
            i18++;
        }
        if (size2 > 0) {
            this.f20958f = i18;
            if (size2 <= 3 || size3 <= 0) {
                this.f20960h = Integer.MAX_VALUE;
                i18 += size2 + 1;
            } else {
                if (this.f20959g) {
                    i16 = i18 + 4;
                    this.f20960h = i16;
                } else {
                    i16 = i18 + size2 + 1;
                    this.f20960h = i16;
                }
                i18 = i16 + 1;
            }
        } else {
            this.f20958f = Integer.MAX_VALUE;
        }
        if (size3 > 0) {
            this.f20961i = i18;
            i18 += size3 + 1;
        } else {
            this.f20961i = Integer.MAX_VALUE;
        }
        m2.j("MicroMsg.MMSearchContactAdapter", "setCount %d", Integer.valueOf(i18));
        this.f20978z = i18;
        if (z17) {
            ((d90.z0) n4Var).f(str, z16);
        }
        n4Var.h();
        n4Var.notifyDataSetChanged();
    }

    public o0(n4 n4Var, List list, boolean z16, int i16) {
        this.f20953a = Integer.MAX_VALUE;
        this.f20954b = Integer.MAX_VALUE;
        this.f20955c = Integer.MAX_VALUE;
        this.f20956d = true;
        this.f20957e = Integer.MAX_VALUE;
        this.f20958f = Integer.MAX_VALUE;
        this.f20959g = true;
        this.f20960h = Integer.MAX_VALUE;
        this.f20961i = Integer.MAX_VALUE;
        this.f20962j = null;
        this.f20963k = null;
        this.f20964l = null;
        this.f20970r = false;
        this.f20971s = false;
        this.f20972t = false;
        this.f20976x = new q3(Looper.getMainLooper());
        this.f20977y = new n0(this);
        this.f20978z = 0;
        this.f20973u = n4Var;
        this.f20970r = z16;
        this.f20971s = i16 == 1;
        h(list);
    }

    public o0(n4 n4Var, List list, boolean z16, boolean z17) {
        this.f20953a = Integer.MAX_VALUE;
        this.f20954b = Integer.MAX_VALUE;
        this.f20955c = Integer.MAX_VALUE;
        this.f20956d = true;
        this.f20957e = Integer.MAX_VALUE;
        this.f20958f = Integer.MAX_VALUE;
        this.f20959g = true;
        this.f20960h = Integer.MAX_VALUE;
        this.f20961i = Integer.MAX_VALUE;
        this.f20962j = null;
        this.f20963k = null;
        this.f20964l = null;
        this.f20970r = false;
        this.f20971s = false;
        this.f20972t = false;
        this.f20976x = new q3(Looper.getMainLooper());
        this.f20977y = new n0(this);
        this.f20978z = 0;
        this.f20973u = n4Var;
        this.f20970r = z16;
        h(list);
        this.f20975w = z17;
    }
}

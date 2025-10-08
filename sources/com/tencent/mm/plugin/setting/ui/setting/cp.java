package com.tencent.mm.plugin.setting.ui.setting;

import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.j80;
import wq4.nq4;
import wq4.oh5;
import wq4.oq4;

/* loaded from: classes7.dex */
public class cp extends de5.b implements com.tencent.mm.modelbase.u0 {

    /* renamed from: e */
    public final fp f151463e;

    /* renamed from: f */
    public final Collection f151464f;

    /* renamed from: g */
    public int f151465g = 0;

    /* renamed from: h */
    public int f151466h = 0;

    /* renamed from: i */
    public int f151467i = 0;

    /* renamed from: m */
    public final LinkedList f151468m = new LinkedList();

    /* renamed from: n */
    public final LinkedList f151469n = new LinkedList();

    /* renamed from: o */
    public final /* synthetic */ UnfamiliarContactDetailUI f151470o;

    public cp(UnfamiliarContactDetailUI unfamiliarContactDetailUI, Collection collection, fp fpVar) {
        this.f151470o = unfamiliarContactDetailUI;
        this.f151464f = collection;
        this.f151463e = fpVar;
    }

    @Override // de5.b
    public boolean b() {
        super.b();
        fp fpVar = this.f151463e;
        if (fpVar != null) {
            this.f151470o.f151362v.clear();
            lo loVar = (lo) fpVar;
            loVar.getClass();
            String str = UnfamiliarContactDetailUI.C;
            UnfamiliarContactDetailUI unfamiliarContactDetailUI = loVar.f151792a;
            unfamiliarContactDetailUI.M6(false);
            unfamiliarContactDetailUI.f151352i.setText(unfamiliarContactDetailUI.getString(R.string.k2o) + "(" + unfamiliarContactDetailUI.f151361u.size() + ")");
            wo woVar = unfamiliarContactDetailUI.f151358r;
            if (woVar != null) {
                woVar.notifyDataSetChanged();
            }
        }
        return false;
    }

    @Override // de5.g
    public String getKey() {
        return "delete_contact_task";
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        lv0.i iVar;
        oq4 oq4Var;
        LinkedList linkedList;
        LinkedList linkedList2;
        if (n1Var.getType() != 681) {
            return;
        }
        lv0.j jVar = (lv0.j) n1Var;
        lv0.g gVar = jVar.f300838e;
        if (gVar == null || (iVar = gVar.f300834b) == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.UnfamiliarContactUI", "[onSceneEnd] rr is null!", null);
            return;
        }
        nq4 nq4Var = iVar.f300836a;
        int i18 = nq4Var.f405926d;
        if (i18 != 0 || (oq4Var = nq4Var.f405927e) == null || (linkedList = oq4Var.f406740e) == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.UnfamiliarContactUI", "summeroplog tryStartNetscene onSceneEnd Ret:%d  not ok and no retry.", Integer.valueOf(i18));
            return;
        }
        ArrayList arrayList = (ArrayList) jVar.f300839f;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UnfamiliarContactUI", "[onSceneEnd] list size:%s, result:%s", Integer.valueOf(arrayList.size()), Integer.valueOf(linkedList.size()));
        int i19 = 0;
        while (true) {
            int size = arrayList.size();
            linkedList2 = this.f151468m;
            if (i19 >= size) {
                break;
            }
            s53.i0 i0Var = (s53.i0) arrayList.get(i19);
            if (i0Var.b() != 4) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.UnfamiliarContactUI", "cmdId:%s operation:%s", Integer.valueOf(i0Var.b()), i0Var.toString());
            } else {
                this.f151465g--;
                j80 j80Var = (j80) i0Var.f351967j;
                if (((Integer) linkedList.get(i19)).intValue() == 0) {
                    this.f151466h++;
                    com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(yy0.j1.g(j80Var.f402159d), true);
                    if (d3VarN != null) {
                        d3VarN.s3();
                        nt0.g9.h(d3VarN.h1(), null);
                        p90.j jVar2 = (p90.j) bv4.n0.c(p90.j.class);
                        String strH1 = d3VarN.h1();
                        ((o90.e) jVar2).getClass();
                        com.tencent.mm.modelsimple.h1.L(strH1, 15);
                        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().o0(d3VarN.h1(), d3VarN);
                        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().k(d3VarN.h1());
                        linkedList2.add(d3VarN.h1());
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.UnfamiliarContactUI", "delete contact fail! ret:%s", linkedList.get(i19), yy0.j1.g(j80Var.f402159d));
                }
            }
            i19++;
        }
        if (this.f151465g > 0) {
            return;
        }
        Iterator it = linkedList2.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            UnfamiliarContactDetailUI unfamiliarContactDetailUI = this.f151470o;
            if (!zHasNext) {
                unfamiliarContactDetailUI.L6(unfamiliarContactDetailUI.f151361u);
                unfamiliarContactDetailUI.runOnUiThread(new bp(this));
                return;
            } else {
                String str2 = (String) it.next();
                Iterator it5 = unfamiliarContactDetailUI.f151361u.iterator();
                while (it5.hasNext()) {
                    if (((xo) it5.next()).f152204c.h1().equals(str2)) {
                        it5.remove();
                    }
                }
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        Collection collection = this.f151464f;
        this.f151465g = collection.size();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            this.f151467i++;
            int size = collection.size();
            int i16 = this.f151467i;
            wo woVar = this.f151470o.f151358r;
            if (woVar != null) {
                com.tencent.mm.storage.d3 d3Var = woVar.v(iIntValue).f152204c;
                if (com.tencent.mm.storage.d3.d4(d3Var.h1())) {
                    ((lo.h) ((r53.p3) bv4.n0.c(r53.p3.class))).aa(d3Var.h1());
                } else {
                    j80 j80Var = new j80();
                    oh5 oh5Var = new oh5();
                    String strH1 = d3Var.h1();
                    boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                    if (strH1 == null) {
                        strH1 = "";
                    }
                    oh5Var.f406577d = strH1;
                    oh5Var.f406578e = true;
                    j80Var.f402159d = oh5Var;
                    LinkedList linkedList = this.f151469n;
                    linkedList.add(new s53.h0(4, j80Var));
                    if (linkedList.size() % 20 == 0 || i16 == size) {
                        rg0.j1.i();
                        rg0.j1.n().f345592b.g(new lv0.j(linkedList));
                        linkedList.clear();
                    }
                }
            }
        }
    }
}

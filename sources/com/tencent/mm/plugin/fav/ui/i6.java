package com.tencent.mm.plugin.fav.ui;

import com.tencent.mm.R;
import com.tencent.mm.plugin.fav.ui.widget.FavTagPanel;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.gm0;
import wq4.hm0;

/* loaded from: classes3.dex */
public class i6 implements tw4.t6 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FavTagEditUI f95514d;

    public i6(FavTagEditUI favTagEditUI) {
        this.f95514d = favTagEditUI;
    }

    @Override // tw4.t6
    public void a(String str) {
        FavTagEditUI favTagEditUI = this.f95514d;
        favTagEditUI.f94871h.p(str);
        com.tencent.mm.plugin.fav.ui.adapter.f fVar = favTagEditUI.f94875o;
        ((HashSet) fVar.f94935g).remove(str);
        fVar.notifyDataSetChanged();
        FavTagPanel favTagPanel = favTagEditUI.f94870g;
        if (favTagPanel != null) {
            favTagPanel.s(str, false);
        }
        favTagEditUI.K6();
    }

    @Override // tw4.t6
    public void c() {
    }

    @Override // tw4.t6
    public void d(String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return;
        }
        FavTagEditUI favTagEditUI = this.f95514d;
        favTagEditUI.f94871h.d(str, true);
        favTagEditUI.K6();
    }

    @Override // tw4.t6
    public void f(String str) {
        FavTagEditUI favTagEditUI = this.f95514d;
        favTagEditUI.f94871h.p(str);
        com.tencent.mm.plugin.fav.ui.adapter.f fVar = favTagEditUI.f94875o;
        ((HashSet) fVar.f94935g).remove(str);
        fVar.notifyDataSetChanged();
        FavTagPanel favTagPanel = favTagEditUI.f94870g;
        if (favTagPanel != null) {
            favTagPanel.s(str, false);
        }
        favTagEditUI.K6();
    }

    @Override // tw4.t6
    public void g(String str) {
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(str);
        FavTagEditUI favTagEditUI = this.f95514d;
        if (zK0) {
            favTagEditUI.f94873m.setVisibility(8);
            favTagEditUI.f94872i.setVisibility(0);
        } else {
            com.tencent.mm.plugin.fav.ui.adapter.g gVar = favTagEditUI.f94876p;
            gVar.f94941g.clear();
            LinkedList linkedList = (LinkedList) gVar.f94940f;
            linkedList.clear();
            gVar.f94939e = str == null ? "" : str;
            vz1.s2 s2VarSb = ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).sb();
            s2VarSb.getClass();
            boolean zK02 = com.tencent.mm.sdk.platformtools.x8.K0(str);
            ArrayList arrayList = new ArrayList(16);
            Iterator it = s2VarSb.f387436a.f401717d.iterator();
            while (it.hasNext()) {
                Iterator it5 = ((hm0) it.next()).f400897e.iterator();
                while (it5.hasNext()) {
                    gm0 gm0Var = (gm0) it5.next();
                    if (zK02 || gm0Var.f400044d.contains(str)) {
                        arrayList.add(gm0Var.f400044d);
                    }
                }
            }
            linkedList.addAll(arrayList);
            gVar.notifyDataSetChanged();
            favTagEditUI.f94873m.setVisibility(0);
            favTagEditUI.f94872i.setVisibility(8);
        }
        int i16 = FavTagEditUI.f94867t;
        favTagEditUI.K6();
    }

    @Override // tw4.t6
    public void h(String str) {
    }

    @Override // tw4.t6
    public void j(boolean z16, int i16) {
        FavTagEditUI favTagEditUI = this.f95514d;
        favTagEditUI.f94877q = z16;
        favTagEditUI.f94874n.setVisibility((!z16 || i16 <= 0) ? 8 : 0);
        favTagEditUI.f94874n.setText(favTagEditUI.getString(R.string.cdm, Integer.valueOf(i16)));
        favTagEditUI.K6();
    }
}

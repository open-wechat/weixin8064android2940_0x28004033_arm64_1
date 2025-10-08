package com.tencent.mm.plugin.fav.ui;

import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes13.dex */
public class l4 implements a12.i {

    /* renamed from: a */
    public final /* synthetic */ FavSearchUI f95566a;

    public l4(FavSearchUI favSearchUI) {
        this.f95566a = favSearchUI;
    }

    @Override // a12.i
    public void a() {
        FavSearchUI favSearchUI = this.f95566a;
        if (FavoriteIndexUI.g7(favSearchUI.f94855o.j(false), favSearchUI, new h4(this))) {
            ob.g(favSearchUI.getContext(), 4105, favSearchUI.f94855o, favSearchUI.L);
        }
    }

    @Override // a12.i
    public void b() {
        FavSearchUI favSearchUI = this.f95566a;
        List<vz1.d2> listJ = favSearchUI.f94855o.j(true);
        LinkedList linkedList = (LinkedList) listJ;
        if (linkedList.size() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FavSearchUI", "FavEditFooter onDelRequest list == null", null);
            return;
        }
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        boolean z16 = false;
        for (vz1.d2 d2Var : listJ) {
            if (d2Var.f387299u1) {
                hashSet.add(Long.valueOf(d2Var.field_localId));
                z16 = true;
            } else {
                arrayList.add(d2Var);
            }
        }
        if (arrayList.size() != 0) {
            tw4.e1.t(favSearchUI.getContext(), favSearchUI.getString(R.string.c_i), "", new k4(this, arrayList, z16), null);
        } else if (hashSet.size() >= 2) {
            FavSearchUI.V6(favSearchUI.getContext());
        } else {
            FavSearchUI.O6(favSearchUI, null, 0, (vz1.d2) linkedList.get(0));
        }
    }

    @Override // a12.i
    public void c() {
    }
}

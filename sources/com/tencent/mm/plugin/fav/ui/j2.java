package com.tencent.mm.plugin.fav.ui;

import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes13.dex */
public class j2 implements a12.i {

    /* renamed from: a */
    public final /* synthetic */ FavFilterUI f95525a;

    public j2(FavFilterUI favFilterUI) {
        this.f95525a = favFilterUI;
    }

    @Override // a12.i
    public void a() {
        FavFilterUI favFilterUI = this.f95525a;
        if (FavoriteIndexUI.g7(favFilterUI.f94792p.j(false), favFilterUI, new f2(this))) {
            ob.g(favFilterUI.getContext(), 4105, favFilterUI.f94792p, favFilterUI.D);
            favFilterUI.Q6(3, 0, false);
        }
    }

    @Override // a12.i
    public void b() {
        FavFilterUI favFilterUI = this.f95525a;
        List<vz1.d2> listJ = favFilterUI.f94792p.j(true);
        LinkedList linkedList = (LinkedList) listJ;
        if (linkedList.size() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FavFilterUI", "FavEditFooter onDelRequest list == null", null);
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
            tw4.e1.t(favFilterUI.getContext(), favFilterUI.getString(R.string.c_i), "", new i2(this, arrayList, z16), null);
        } else if (hashSet.size() >= 2) {
            FavFilterUI.L6(favFilterUI);
        } else {
            FavFilterUI.M6(favFilterUI, null, 0, (vz1.d2) linkedList.get(0));
        }
    }

    @Override // a12.i
    public void c() {
    }
}

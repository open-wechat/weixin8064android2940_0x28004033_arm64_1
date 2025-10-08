package com.tencent.mm.plugin.fav.ui;

import android.content.Intent;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes13.dex */
public class oa implements a12.i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FavoriteIndexUI f95638a;

    public oa(FavoriteIndexUI favoriteIndexUI) {
        this.f95638a = favoriteIndexUI;
    }

    @Override // a12.i
    public void a() {
        FavoriteIndexUI favoriteIndexUI = this.f95638a;
        if (FavoriteIndexUI.g7(favoriteIndexUI.P.j(false), favoriteIndexUI, new ma(this))) {
            FavoriteIndexUI.e7(favoriteIndexUI, favoriteIndexUI.getContext(), 4105, favoriteIndexUI.P, favoriteIndexUI.W);
        }
    }

    @Override // a12.i
    public void b() {
        FavoriteIndexUI favoriteIndexUI = this.f95638a;
        tw4.e1.t(favoriteIndexUI.getContext(), favoriteIndexUI.getString(R.string.c_i), "", new na(this), null);
    }

    @Override // a12.i
    public void c() throws ClassNotFoundException {
        FavoriteIndexUI favoriteIndexUI = this.f95638a;
        if (favoriteIndexUI.P.k() <= 0) {
            return;
        }
        if (favoriteIndexUI.P.k() <= 1) {
            vz1.d2 d2Var = (vz1.d2) ((LinkedList) favoriteIndexUI.P.j(false)).get(0);
            Intent intent = new Intent();
            intent.putExtra("key_fav_scene", 3);
            intent.putExtra("key_fav_item_id", d2Var.field_localId);
            vz1.o1.D0(favoriteIndexUI.getContext(), ".ui.FavTagEditUI", intent, 4104, null);
            vz1.j2.a("FavTagEditUI");
            if (favoriteIndexUI.P.f94919q) {
                favoriteIndexUI.h7();
                return;
            }
            return;
        }
        Intent intent2 = new Intent();
        intent2.putExtra("key_fav_scene", 3);
        intent2.putExtra("key_fav_is_add_tag", true);
        ArrayList arrayList = new ArrayList();
        List listJ = favoriteIndexUI.P.j(false);
        int i16 = 0;
        while (true) {
            LinkedList linkedList = (LinkedList) listJ;
            if (i16 >= linkedList.size()) {
                break;
            }
            arrayList.add(Integer.valueOf(((vz1.d2) linkedList.get(i16)).field_id));
            i16++;
        }
        intent2.putExtra("key_fav_item_ids", arrayList);
        vz1.o1.D0(favoriteIndexUI.getContext(), ".ui.FavTagEditUI", intent2, 4104, null);
        vz1.j2.a("FavTagEditUI");
        for (vz1.d2 d2Var2 : favoriteIndexUI.P.j(false)) {
            if (d2Var2 != null) {
                ((g02.u0) ((vz1.t3) bv4.n0.c(vz1.t3.class))).ga(Long.valueOf(d2Var2.field_localId));
            }
        }
        if (favoriteIndexUI.P.f94919q) {
            favoriteIndexUI.h7();
        }
    }
}

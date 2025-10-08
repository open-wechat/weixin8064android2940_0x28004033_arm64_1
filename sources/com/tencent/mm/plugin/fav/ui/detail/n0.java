package com.tencent.mm.plugin.fav.ui.detail;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fav.ui.v3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.security.NoSuchAlgorithmException;
import tw4.t4;
import wq4.bm0;
import wq4.tl0;
import wq4.zk0;

/* loaded from: classes13.dex */
public class n0 implements t4 {

    /* renamed from: d */
    public final /* synthetic */ o0 f95169d;

    public n0(o0 o0Var) {
        this.f95169d = o0Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws NoSuchAlgorithmException, ClassNotFoundException {
        bm0 bm0Var;
        int itemId = menuItem.getItemId();
        o0 o0Var = this.f95169d;
        if (itemId == 0) {
            Intent intent = new Intent();
            intent.putExtra("key_fav_scene", 2);
            intent.putExtra("key_fav_item_id", o0Var.f95175e.f95043p.field_localId);
            vz1.o1.C0(o0Var.f95175e.getContext(), ".ui.FavTagEditUI", intent, null);
            FavoriteImgDetailUI favoriteImgDetailUI = o0Var.f95175e;
            favoriteImgDetailUI.f95016h.f387321o++;
            favoriteImgDetailUI.L6(7);
            return;
        }
        String strX = "";
        if (itemId == 1) {
            tw4.e1.t(o0Var.f95175e.getContext(), o0Var.f95175e.getString(R.string.t2), "", new m0(this), null);
            o0Var.f95175e.L6(6);
            return;
        }
        if (itemId != 2) {
            if (itemId != 3) {
                return;
            }
            FavoriteImgDetailUI favoriteImgDetailUI2 = o0Var.f95175e;
            v3.b(favoriteImgDetailUI2, o0Var.f95174d, favoriteImgDetailUI2.f95016h);
            o0Var.f95175e.L6(5);
            return;
        }
        ((ds2.b0) bv4.n0.c(ds2.b0.class)).getClass();
        ey4.a aVar = new ey4.a();
        vz1.d2 d2Var = o0Var.f95175e.f95043p;
        if (d2Var != null) {
            tl0 tl0Var = d2Var.field_favProto;
            if (tl0Var != null && (bm0Var = tl0Var.f410836d) != null) {
                String str = bm0Var.f395705f;
                String str2 = bm0Var.f395707h;
                if (!x8.K0(str) && !x8.K0(str2) && !x8.K0(bm0Var.f395715s)) {
                    long jU = x8.U(bm0Var.f395715s, 0L);
                    int i17 = aVar.f25376d;
                    aVar.set(i17 + 2, Long.valueOf(jU));
                    if (nt0.w1.s().equals(str)) {
                        aVar.set(i17 + 1, str2);
                    } else {
                        aVar.set(i17 + 1, str);
                    }
                }
            }
            zk0 zk0VarG = vz1.o1.G(o0Var.f95175e.f95043p);
            if (zk0VarG != null) {
                strX = vz1.o1.x(zk0VarG);
            }
        }
        if (w6.k(strX)) {
            aVar.s(strX);
            ds2.r rVar = new ds2.r();
            rVar.f215816a = true;
            rVar.f215819d.f215830a = 6;
            ((b45.d0) ((ds2.b0) bv4.n0.c(ds2.b0.class))).da(o0Var.f95175e, aVar, rVar);
        }
        vz1.f2.d(o0Var.f95175e.f95043p.field_localId, 1, 0, -1);
        FavoriteImgDetailUI favoriteImgDetailUI3 = o0Var.f95175e;
        favoriteImgDetailUI3.f95016h.f387318l++;
        favoriteImgDetailUI3.L6(3);
    }
}

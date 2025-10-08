package com.tencent.mm.plugin.fav.ui;

import android.content.Intent;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.R;
import java.util.LinkedList;
import wq4.vl0;

/* loaded from: classes13.dex */
public class t4 implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ int f95776d;

    /* renamed from: e */
    public final /* synthetic */ View f95777e;

    /* renamed from: f */
    public final /* synthetic */ FavSearchUI f95778f;

    public t4(FavSearchUI favSearchUI, int i16, View view) {
        this.f95778f = favSearchUI;
        this.f95776d = i16;
        this.f95777e = view;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws ClassNotFoundException {
        if (menuItem == null) {
            return;
        }
        FavSearchUI favSearchUI = this.f95778f;
        com.tencent.mm.plugin.fav.ui.adapter.c cVar = favSearchUI.f94855o;
        int headerViewsCount = favSearchUI.f94858r.getHeaderViewsCount();
        int i17 = this.f95776d;
        vz1.d2 item = cVar.getItem((i17 - headerViewsCount) - 1);
        int itemId = menuItem.getItemId();
        View view = this.f95777e;
        if (itemId == 0) {
            if (i17 < favSearchUI.f94858r.getHeaderViewsCount()) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavSearchUI", "do delete, long click info is %s (isExistDetail:%s)", Integer.valueOf(i17), Boolean.valueOf(item.f387299u1));
            if (item.f387299u1) {
                FavSearchUI.O6(favSearchUI, view, i17, item);
                return;
            } else {
                tw4.e1.A(favSearchUI.getContext(), favSearchUI.getContext().getString(R.string.c_h), "", favSearchUI.getContext().getString(R.string.t0), favSearchUI.getContext().getString(R.string.baz), new r4(this, item), null, R.color.a31);
                return;
            }
        }
        if (itemId == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavSearchUI", "do edit, long click info is %s", Integer.valueOf(i17));
            favSearchUI.f94855o.f(true, item);
            favSearchUI.f94858r.setOnItemLongClickListener(null);
            favSearchUI.M.d(false, true, false);
            return;
        }
        if (itemId == 2) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavSearchUI", "do tag, long click info is %s", Integer.valueOf(i17));
            Intent intent = new Intent();
            intent.putExtra("key_fav_scene", 4);
            intent.putExtra("key_fav_item_id", item.field_localId);
            vz1.o1.C0(favSearchUI.getContext(), ".ui.FavTagEditUI", intent, null);
            vz1.j2.a("FavTagEditUI");
            favSearchUI.S6(7, i17);
            return;
        }
        if (itemId == 3) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavSearchUI", "do transmit, long click info is %s", Integer.valueOf(i17));
            favSearchUI.L = item;
            favSearchUI.L = item.clone();
            LinkedList linkedList = new LinkedList();
            linkedList.add(favSearchUI.L);
            if (FavoriteIndexUI.g7(linkedList, favSearchUI, new s4(this))) {
                ob.g(favSearchUI.getContext(), 4106, favSearchUI.f94855o, favSearchUI.L);
                favSearchUI.S6(3, i17);
                return;
            }
            return;
        }
        if (itemId != 4) {
            if (itemId != 5) {
                return;
            }
            favSearchUI.f94855o.m(view, i17, item);
            favSearchUI.S6(8, i17);
            return;
        }
        vl0 vl0Var = new vl0();
        vl0Var.f412611m = 1;
        ((b12.i) ((vz1.s3) bv4.n0.c(vz1.s3.class))).aa(favSearchUI.getContext(), item, vl0Var);
    }
}

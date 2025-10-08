package com.tencent.mm.plugin.fav.ui;

import android.content.Intent;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;

/* loaded from: classes13.dex */
public class jb implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f95534d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f95535e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FavoriteIndexUI f95536f;

    public jb(FavoriteIndexUI favoriteIndexUI, int i16, View view) {
        this.f95536f = favoriteIndexUI;
        this.f95534d = i16;
        this.f95535e = view;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws ClassNotFoundException {
        int itemId = menuItem.getItemId();
        FavoriteIndexUI favoriteIndexUI = this.f95536f;
        if (itemId == 0) {
            tw4.e1.A(favoriteIndexUI.getContext(), favoriteIndexUI.getContext().getString(R.string.c_h), "", favoriteIndexUI.getContext().getString(R.string.f46338t0), favoriteIndexUI.getContext().getString(R.string.baz), new hb(this), null, R.color.f36314a31);
            return;
        }
        int i17 = this.f95534d;
        if (itemId == 1) {
            favoriteIndexUI.N = com.tencent.mm.sdk.platformtools.x8.i1();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavoriteIndexUI", "do edit, long click info is %s", Integer.valueOf(i17));
            favoriteIndexUI.R = favoriteIndexUI.P.getItem(i17 - favoriteIndexUI.f94732i.getHeaderViewsCount());
            favoriteIndexUI.P.f(true, favoriteIndexUI.R);
            favoriteIndexUI.f94732i.setOnItemLongClickListener(null);
            favoriteIndexUI.showOptionMenu(11, false);
            favoriteIndexUI.Q.d(false, false, false);
            favoriteIndexUI.P6(1);
            return;
        }
        if (itemId == 2) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavoriteIndexUI", "do tag, long click info is %s", Integer.valueOf(i17));
            vz1.d2 item = favoriteIndexUI.P.getItem(i17 - favoriteIndexUI.f94732i.getHeaderViewsCount());
            Intent intent = new Intent(favoriteIndexUI, (Class<?>) FavTagEditUI.class);
            intent.putExtra("key_fav_scene", 4);
            intent.putExtra("key_fav_item_id", item.field_localId);
            favoriteIndexUI.startActivityForResult(intent, 305);
            vz1.j2.a("FavTagEditUI");
            return;
        }
        if (itemId == 3) {
            favoriteIndexUI.N = com.tencent.mm.sdk.platformtools.x8.i1();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavoriteIndexUI", "do transmit, long click info is %s", Integer.valueOf(i17));
            favoriteIndexUI.S = i17 - favoriteIndexUI.f94732i.getHeaderViewsCount();
            favoriteIndexUI.W = favoriteIndexUI.P.getItem(favoriteIndexUI.S);
            favoriteIndexUI.W = favoriteIndexUI.W.clone();
            if (favoriteIndexUI.W == null) {
                return;
            }
            LinkedList linkedList = new LinkedList();
            linkedList.add(favoriteIndexUI.W);
            if (FavoriteIndexUI.g7(linkedList, favoriteIndexUI, new ib(this))) {
                FavoriteIndexUI.e7(favoriteIndexUI, favoriteIndexUI.getContext(), 4106, favoriteIndexUI.P, favoriteIndexUI.W);
                return;
            }
            return;
        }
        if (itemId != 5) {
            if (itemId != 6) {
                return;
            }
            favoriteIndexUI.P.m(this.f95535e, i17, favoriteIndexUI.P.getItem(i17 - favoriteIndexUI.f94732i.getHeaderViewsCount()));
            return;
        }
        Intent intent2 = new Intent();
        intent2.putExtra("key_detail_info_id", favoriteIndexUI.P.getItem(i17 - favoriteIndexUI.f94732i.getHeaderViewsCount()).field_localId);
        intent2.setClassName(favoriteIndexUI.getContext(), "com.tencent.mm.plugin.repairer.ui.RepairerFavDebugUI");
        FavoriteIndexUI favoriteIndexUI2 = this.f95536f;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent2);
        Collections.reverse(arrayList);
        ie0.a.d(favoriteIndexUI2, arrayList.toArray(), "com/tencent/mm/plugin/fav/ui/FavoriteIndexUI$7", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        favoriteIndexUI2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(favoriteIndexUI2, "com/tencent/mm/plugin/fav/ui/FavoriteIndexUI$7", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}

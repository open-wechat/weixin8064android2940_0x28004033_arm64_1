package com.tencent.mm.plugin.fav.ui;

import android.content.Intent;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import wq4.vl0;

/* loaded from: classes13.dex */
public class u1 implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ int f95795d;

    /* renamed from: e */
    public final /* synthetic */ View f95796e;

    /* renamed from: f */
    public final /* synthetic */ FavFilterUI f95797f;

    public u1(FavFilterUI favFilterUI, int i16, View view) {
        this.f95797f = favFilterUI;
        this.f95795d = i16;
        this.f95796e = view;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws ClassNotFoundException {
        if (menuItem == null) {
        }
        FavFilterUI favFilterUI = this.f95797f;
        com.tencent.mm.plugin.fav.ui.adapter.c cVar = favFilterUI.f94792p;
        int headerViewsCount = favFilterUI.f94793q.getHeaderViewsCount();
        int i17 = this.f95795d;
        vz1.d2 item = cVar.getItem((i17 - headerViewsCount) - 1);
        int itemId = menuItem.getItemId();
        View view = this.f95796e;
        switch (itemId) {
            case 0:
                if (i17 >= favFilterUI.f94793q.getHeaderViewsCount()) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavFilterUI", "do delete, long click info is %s (isExistDetail:%s)", Integer.valueOf(i17), Boolean.valueOf(item.f387299u1));
                    if (!item.f387299u1) {
                        tw4.e1.A(favFilterUI.getContext(), favFilterUI.getContext().getString(R.string.c_h), "", favFilterUI.getContext().getString(R.string.t0), favFilterUI.getContext().getString(R.string.baz), new r1(this, item), null, R.color.a31);
                        break;
                    } else {
                        FavFilterUI.M6(favFilterUI, view, i17, item);
                        break;
                    }
                }
                break;
            case 1:
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavFilterUI", "do edit, long click info is %s", Integer.valueOf(i17));
                favFilterUI.f94792p.f(true, item);
                favFilterUI.f94793q.setOnItemLongClickListener(null);
                favFilterUI.E.d(false, true, false);
                break;
            case 2:
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavFilterUI", "do tag, long click info is %s", Integer.valueOf(i17));
                Intent intent = new Intent();
                intent.putExtra("key_fav_scene", 4);
                intent.putExtra("key_fav_item_id", item.field_localId);
                vz1.o1.C0(favFilterUI.getContext(), ".ui.FavTagEditUI", intent, null);
                vz1.j2.a("FavTagEditUI");
                favFilterUI.Q6(7, i17, false);
                break;
            case 3:
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavFilterUI", "do transmit, long click info is %s", Integer.valueOf(i17));
                favFilterUI.D = item;
                favFilterUI.D = item.clone();
                LinkedList linkedList = new LinkedList();
                linkedList.add(favFilterUI.D);
                if (FavoriteIndexUI.g7(linkedList, favFilterUI, new t1(this))) {
                    ob.g(favFilterUI.getContext(), 4106, favFilterUI.f94792p, favFilterUI.D);
                    favFilterUI.Q6(3, i17, false);
                    break;
                }
                break;
            case 4:
                vl0 vl0Var = new vl0();
                vl0Var.f412611m = 1;
                ((b12.i) ((vz1.s3) bv4.n0.c(vz1.s3.class))).aa(favFilterUI.getContext(), item, vl0Var);
                break;
            case 5:
                favFilterUI.f94792p.m(view, i17, item);
                favFilterUI.Q6(8, i17, false);
                break;
            case 6:
                if (i17 >= favFilterUI.f94793q.getHeaderViewsCount()) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavFilterUI", "do remove, long click info is %s (isExistDetail:%s)", Integer.valueOf(i17), Boolean.valueOf(item.f387299u1));
                    tw4.e1.z(favFilterUI.getContext(), favFilterUI.getContext().getString(R.string.cci), "", favFilterUI.getContext().getString(R.string.yq), favFilterUI.getContext().getString(R.string.baz), new s1(this, item), null);
                    break;
                }
                break;
            case 7:
                Intent intent2 = new Intent();
                intent2.putExtra("key_detail_info_id", item.field_localId);
                intent2.setClassName(favFilterUI.getContext(), "com.tencent.mm.plugin.repairer.ui.RepairerFavDebugUI");
                FavFilterUI favFilterUI2 = this.f95797f;
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent2);
                Collections.reverse(arrayList);
                ie0.a.d(favFilterUI2, arrayList.toArray(), "com/tencent/mm/plugin/fav/ui/FavFilterUI$11", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                favFilterUI2.startActivity((Intent) arrayList.get(0));
                ie0.a.f(favFilterUI2, "com/tencent/mm/plugin/fav/ui/FavFilterUI$11", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                break;
        }
    }
}

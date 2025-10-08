package com.tencent.mm.plugin.fav.ui.detail;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fav.ui.v3;
import java.security.NoSuchAlgorithmException;
import tw4.t4;
import vz1.b3;

/* loaded from: classes13.dex */
public class g1 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f95133d;

    public g1(h1 h1Var) {
        this.f95133d = h1Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws NoSuchAlgorithmException, ClassNotFoundException {
        int itemId = menuItem.getItemId();
        h1 h1Var = this.f95133d;
        if (itemId == 0) {
            vz1.f2.d(h1Var.f95140d.f95057s.field_localId, 1, 0, -1);
            Intent intent = new Intent();
            b3.b(intent, h1Var.f95140d.f95057s);
            intent.putExtra("Select_Conv_Type", 3);
            intent.putExtra("scene_from", 1);
            intent.putExtra("mutil_select_is_ret", true);
            intent.putExtra("select_fav_local_id", h1Var.f95140d.f95057s.field_localId);
            oq4.l.v(h1Var.f95140d.getContext(), ".ui.transmit.SelectConversationUI", intent, 1);
            FavoriteSightDetailUI favoriteSightDetailUI = h1Var.f95140d;
            favoriteSightDetailUI.f95016h.f387318l++;
            favoriteSightDetailUI.L6(3);
            return;
        }
        if (itemId == 2) {
            tw4.e1.t(h1Var.f95140d.getContext(), h1Var.f95140d.getString(R.string.f46340t2), "", new f1(this), null);
            h1Var.f95140d.L6(6);
            return;
        }
        if (itemId != 3) {
            if (itemId != 4) {
                return;
            }
            FavoriteSightDetailUI favoriteSightDetailUI2 = h1Var.f95140d;
            v3.b(favoriteSightDetailUI2, favoriteSightDetailUI2.f95059u, favoriteSightDetailUI2.f95016h);
            h1Var.f95140d.L6(5);
            return;
        }
        h1Var.f95140d.f95016h.f387321o++;
        Intent intent2 = new Intent();
        intent2.putExtra("key_fav_scene", 2);
        intent2.putExtra("key_fav_item_id", h1Var.f95140d.f95057s.field_localId);
        vz1.o1.C0(h1Var.f95140d.getContext(), ".ui.FavTagEditUI", intent2, null);
        h1Var.f95140d.L6(7);
    }
}

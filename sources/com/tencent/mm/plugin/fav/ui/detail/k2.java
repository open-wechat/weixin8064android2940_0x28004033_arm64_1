package com.tencent.mm.plugin.fav.ui.detail;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fav.ui.v3;
import tw4.t4;

/* loaded from: classes13.dex */
public class k2 implements t4 {

    /* renamed from: d */
    public final /* synthetic */ l2 f95156d;

    public k2(l2 l2Var) {
        this.f95156d = l2Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws ClassNotFoundException {
        int itemId = menuItem.getItemId();
        l2 l2Var = this.f95156d;
        if (itemId == 0) {
            Intent intent = new Intent();
            intent.putExtra("key_fav_scene", 2);
            intent.putExtra("key_fav_item_id", l2Var.f95163d.f95091n.field_localId);
            vz1.o1.C0(l2Var.f95163d.getContext(), ".ui.FavTagEditUI", intent, null);
            FavoriteVoiceDetailUI favoriteVoiceDetailUI = l2Var.f95163d;
            favoriteVoiceDetailUI.f95016h.f387321o++;
            favoriteVoiceDetailUI.L6(7);
            return;
        }
        if (itemId == 1) {
            tw4.e1.t(l2Var.f95163d.getContext(), l2Var.f95163d.getString(R.string.t2), "", new j2(this), null);
            l2Var.f95163d.L6(6);
        } else {
            if (itemId != 2) {
                return;
            }
            FavoriteVoiceDetailUI favoriteVoiceDetailUI2 = l2Var.f95163d;
            v3.b(favoriteVoiceDetailUI2, favoriteVoiceDetailUI2.f95092o, favoriteVoiceDetailUI2.f95016h);
            l2Var.f95163d.L6(5);
        }
    }
}

package com.tencent.mm.plugin.fav.ui.detail;

import android.content.Intent;
import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fav.ui.v3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sendtowework.TextData;
import tw4.t4;
import wq4.tl0;

/* loaded from: classes13.dex */
public class p1 implements t4 {

    /* renamed from: d */
    public final /* synthetic */ q1 f95179d;

    public p1(q1 q1Var) {
        this.f95179d = q1Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws ClassNotFoundException {
        tl0 tl0Var;
        int itemId = menuItem.getItemId();
        q1 q1Var = this.f95179d;
        if (itemId == 0) {
            vz1.d2 d2Var = q1Var.f95183d.f95067o;
            if (d2Var == null || d2Var.field_favProto == null) {
                return;
            }
            Intent intent = new Intent();
            FavoriteTextDetailUI favoriteTextDetailUI = q1Var.f95183d;
            intent.putExtra("key_value", favoriteTextDetailUI.f95067o.field_favProto.f410848s);
            intent.putExtra("key_max_count", FavoriteTextDetailUI.f95065s);
            intent.putExtra("key_show_confirm", true);
            intent.putExtra("key_fav_item_id", favoriteTextDetailUI.f95067o.field_id);
            vz1.o1.D0(favoriteTextDetailUI, ".ui.FavTextEditUI", intent, 1, null);
            favoriteTextDetailUI.f95016h.f387320n++;
            return;
        }
        if (itemId == 1) {
            FavoriteTextDetailUI favoriteTextDetailUI2 = q1Var.f95183d;
            v3.b(favoriteTextDetailUI2, favoriteTextDetailUI2.f95069q, favoriteTextDetailUI2.f95016h);
            q1Var.f95183d.L6(5);
            return;
        }
        if (itemId != 2) {
            if (itemId != 3) {
                if (itemId != 4) {
                    return;
                }
                AppCompatActivity context = q1Var.f95183d.getContext();
                FavoriteTextDetailUI favoriteTextDetailUI3 = q1Var.f95183d;
                tw4.e1.t(context, favoriteTextDetailUI3.getString(R.string.t2), "", new o1(this), null);
                favoriteTextDetailUI3.L6(6);
                return;
            }
            Intent intent2 = new Intent();
            intent2.putExtra("key_fav_scene", 2);
            intent2.putExtra("key_fav_item_id", q1Var.f95183d.f95067o.field_localId);
            FavoriteTextDetailUI favoriteTextDetailUI4 = q1Var.f95183d;
            vz1.o1.C0(favoriteTextDetailUI4.getContext(), ".ui.FavTagEditUI", intent2, null);
            favoriteTextDetailUI4.f95016h.f387321o++;
            favoriteTextDetailUI4.L6(7);
            return;
        }
        FavoriteTextDetailUI favoriteTextDetailUI5 = q1Var.f95183d;
        vz1.d2 d2Var2 = favoriteTextDetailUI5.f95067o;
        FavoriteTextDetailUI favoriteTextDetailUI6 = q1Var.f95183d;
        if (d2Var2 != null && (tl0Var = d2Var2.field_favProto) != null) {
            favoriteTextDetailUI5.f95016h.f387318l++;
            String str = tl0Var.f410848s;
            r4 r4Var = vz1.o1.f387406a;
            if (x8.K0(str)) {
                m2.e("MicroMsg.Fav.FavApiLogic", "shareTextToFriend content null", null);
            } else {
                Intent intent3 = new Intent();
                if (str != null) {
                    TextData textData = new TextData(str);
                    intent3.putExtra("content_type_forward_to_wework", 1);
                    intent3.putExtra("Select_Data_Send_To_WeWork", textData);
                }
                intent3.putExtra("Retr_Msg_content", str);
                intent3.putExtra("Retr_Msg_Type", 4);
                intent3.putExtra("mutil_select_is_ret", true);
                oq4.l.u(favoriteTextDetailUI5, ".ui.transmit.MsgRetransmitUI", intent3, null);
            }
            vz1.f2.d(favoriteTextDetailUI6.f95067o.field_localId, 1, 0, -1);
        }
        favoriteTextDetailUI6.L6(3);
    }
}

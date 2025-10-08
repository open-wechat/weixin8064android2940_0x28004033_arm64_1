package com.tencent.mm.plugin.fav.ui.detail;

import android.content.Intent;
import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.security.NoSuchAlgorithmException;
import tw4.t4;

/* loaded from: classes13.dex */
public class v0 implements t4 {

    /* renamed from: d */
    public final /* synthetic */ x0 f95201d;

    /* renamed from: e */
    public final /* synthetic */ FavoriteImgDetailUI f95202e;

    public v0(FavoriteImgDetailUI favoriteImgDetailUI, x0 x0Var) {
        this.f95202e = favoriteImgDetailUI;
        this.f95201d = x0Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws NoSuchAlgorithmException {
        x0 x0Var = this.f95201d;
        String strX = vz1.o1.x(x0Var.f95209a);
        if (!w6.k(strX)) {
            m2.s("MicroMsg.FavoriteImgDetailUI", "file not exists", null);
            return;
        }
        int itemId = menuItem.getItemId();
        FavoriteImgDetailUI favoriteImgDetailUI = this.f95202e;
        if (itemId == 1) {
            vz1.o1.B0(strX, favoriteImgDetailUI.getContext());
            vz1.f2.d(favoriteImgDetailUI.f95043p.field_localId, 0, 0, -1);
            return;
        }
        if (itemId == 2) {
            if (com.tencent.mm.sdk.platformtools.y1.c(strX)) {
                Intent intent = new Intent();
                intent.putExtra("Select_Conv_Type", 3);
                intent.putExtra("select_is_ret", true);
                oq4.l.v(favoriteImgDetailUI, ".ui.transmit.SelectConversationUI", intent, 1);
            } else {
                vz1.o1.A0(strX, favoriteImgDetailUI.getContext(), x0Var.f95209a.f416086h2);
            }
            vz1.f2.d(favoriteImgDetailUI.f95043p.field_localId, 1, 0, -1);
            return;
        }
        if (itemId != 3) {
            return;
        }
        String string = favoriteImgDetailUI.getString(R.string.ccq);
        AppCompatActivity context = favoriteImgDetailUI.getContext();
        String str = x0Var.f95209a.f416086h2;
        int i17 = FavoriteImgDetailUI.f95040x;
        if (x8.K0(strX)) {
            m2.s("MicroMsg.FavoriteImgDetailUI", "save image fail, path is null", null);
            return;
        }
        ((m70.g) ((n70.b0) bv4.n0.c(n70.b0.class))).aa(context, strX, new g0(context, str, string));
    }
}

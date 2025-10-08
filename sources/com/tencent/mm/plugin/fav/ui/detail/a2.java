package com.tencent.mm.plugin.fav.ui.detail;

import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.x8;
import tw4.t4;

/* loaded from: classes3.dex */
public class a2 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FavoriteVideoPlayUI f95098d;

    public a2(FavoriteVideoPlayUI favoriteVideoPlayUI) {
        this.f95098d = favoriteVideoPlayUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        FavoriteVideoPlayUI favoriteVideoPlayUI = this.f95098d;
        if (itemId != 1) {
            if (itemId != 2) {
                return;
            }
            String str = favoriteVideoPlayUI.f95073g;
            favoriteVideoPlayUI.getClass();
            ((m70.g) ((n70.b0) bv4.n0.c(n70.b0.class))).ga(favoriteVideoPlayUI.getContext(), str, new c2(favoriteVideoPlayUI, str, favoriteVideoPlayUI));
            return;
        }
        ((ds2.b0) bv4.n0.c(ds2.b0.class)).getClass();
        rz4.a aVar = new rz4.a();
        String str2 = favoriteVideoPlayUI.f95072f;
        boolean z16 = x8.f182599a;
        if (str2 == null) {
            str2 = "";
        }
        aVar.o(str2);
        String str3 = favoriteVideoPlayUI.f95073g;
        aVar.s(str3 != null ? str3 : "");
        aVar.r(favoriteVideoPlayUI.f95074h);
        ds2.b0 b0Var = (ds2.b0) bv4.n0.c(ds2.b0.class);
        AppCompatActivity context = favoriteVideoPlayUI.getContext();
        ds2.r rVarA = ds2.r.a(1);
        rVarA.f215819d.f215830a = 6;
        ((b45.d0) b0Var).da(context, aVar, rVarA);
        if (favoriteVideoPlayUI.f95088y == 0) {
            vz1.f2.d(favoriteVideoPlayUI.getIntent().getLongExtra("key_detail_info_id", 0L), 1, 0, -1);
        }
    }
}

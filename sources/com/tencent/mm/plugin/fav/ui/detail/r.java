package com.tencent.mm.plugin.fav.ui.detail;

import android.view.View;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class r implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FavoriteFileDetailUI f95184d;

    public r(FavoriteFileDetailUI favoriteFileDetailUI) {
        this.f95184d = favoriteFileDetailUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws NoSuchAlgorithmException, ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fav/ui/detail/FavoriteFileDetailUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FavoriteFileDetailUI favoriteFileDetailUI = this.f95184d;
        String strX = vz1.o1.x(favoriteFileDetailUI.G);
        if (4 == favoriteFileDetailUI.R6()) {
            favoriteFileDetailUI.Q = false;
            favoriteFileDetailUI.X6();
        } else {
            FavoriteFileDetailUI.O6(favoriteFileDetailUI, strX);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/detail/FavoriteFileDetailUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

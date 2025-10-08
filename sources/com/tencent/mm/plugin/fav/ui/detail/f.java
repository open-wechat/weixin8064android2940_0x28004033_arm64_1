package com.tencent.mm.plugin.fav.ui.detail;

import android.content.res.Resources;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class f implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FavoriteFileDetailUI f95124d;

    public f(FavoriteFileDetailUI favoriteFileDetailUI) {
        this.f95124d = favoriteFileDetailUI;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fav/ui/detail/FavoriteFileDetailUI$11", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        FavoriteFileDetailUI favoriteFileDetailUI = this.f95124d;
        if (favoriteFileDetailUI.W == null) {
            favoriteFileDetailUI.W = new o55.r(favoriteFileDetailUI.getContext());
        }
        FavoriteFileDetailUI favoriteFileDetailUI2 = this.f95124d;
        favoriteFileDetailUI2.W.h(view, favoriteFileDetailUI2, favoriteFileDetailUI2.Z, favoriteFileDetailUI2.X, favoriteFileDetailUI2.Y);
        ie0.a.i(true, this, "com/tencent/mm/plugin/fav/ui/detail/FavoriteFileDetailUI$11", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}

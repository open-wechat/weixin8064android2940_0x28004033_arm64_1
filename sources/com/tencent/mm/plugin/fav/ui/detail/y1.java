package com.tencent.mm.plugin.fav.ui.detail;

import android.view.View;
import com.tencent.mm.plugin.fav.ui.widget.FavVideoView;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class y1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FavoriteVideoPlayUI f95223d;

    public y1(FavoriteVideoPlayUI favoriteVideoPlayUI) {
        this.f95223d = favoriteVideoPlayUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fav/ui/detail/FavoriteVideoPlayUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FavVideoView favVideoView = this.f95223d.f95079p;
        if (favVideoView != null) {
            favVideoView.a();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/detail/FavoriteVideoPlayUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

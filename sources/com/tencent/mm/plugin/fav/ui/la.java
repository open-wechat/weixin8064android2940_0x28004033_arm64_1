package com.tencent.mm.plugin.fav.ui;

import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class la implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FavoriteIndexUI f95578d;

    public la(FavoriteIndexUI favoriteIndexUI) {
        this.f95578d = favoriteIndexUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fav/ui/FavoriteIndexUI$14", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int iIntValue = ((Integer) view.getTag()).intValue();
        Intent intent = new Intent();
        intent.putExtra("key_enter_fav_search_from", 0);
        FavoriteIndexUI favoriteIndexUI = this.f95578d;
        if (iIntValue == 20) {
            ob.d(favoriteIndexUI.getContext(), intent);
        } else {
            intent.putExtra("key_preset_search_type", iIntValue);
            AppCompatActivity context = favoriteIndexUI.getContext();
            if (favoriteIndexUI.P.f94919q) {
                intent.putExtra("key_search_type", 2);
                vz1.o1.D0(context, ".ui.FavFilterUI", intent, 4103, null);
            } else {
                vz1.o1.C0(context, ".ui.FavFilterUI", intent, null);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/FavoriteIndexUI$14", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

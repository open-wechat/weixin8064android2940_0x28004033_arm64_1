package com.tencent.mm.plugin.fav.ui.detail;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import wq4.zk0;

/* loaded from: classes13.dex */
public class s0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FavoriteImgDetailUI f95190d;

    public s0(FavoriteImgDetailUI favoriteImgDetailUI) {
        this.f95190d = favoriteImgDetailUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fav/ui/detail/FavoriteImgDetailUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        zk0 zk0Var = (zk0) view.getTag();
        Intent intent = new Intent();
        FavoriteImgDetailUI favoriteImgDetailUI = this.f95190d;
        intent.putExtra("key_detail_info_id", favoriteImgDetailUI.f95043p.field_localId);
        intent.putExtra("key_detail_data_id", zk0Var.T);
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ia("clicfg_media_gallery_ui_fav", "0").equals("1")) {
            try {
                d05.j0.a(intent, f25.a.class);
                vz1.o1.C0(favoriteImgDetailUI.getContext(), "com.tencent.mm.ui.media.MediaGalleryContainerUI", intent, null);
            } catch (ClassNotFoundException unused) {
            }
        } else {
            vz1.o1.C0(favoriteImgDetailUI.getContext(), ".ui.FavImgGalleryUI", intent, null);
        }
        favoriteImgDetailUI.f95016h.f387317k++;
        ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/detail/FavoriteImgDetailUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

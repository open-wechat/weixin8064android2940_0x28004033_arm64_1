package com.tencent.mm.plugin.fav.ui.detail;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class s implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f95188d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FavoriteFileDetailUI f95189e;

    public s(FavoriteFileDetailUI favoriteFileDetailUI, String str) {
        this.f95189e = favoriteFileDetailUI;
        this.f95188d = str;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fav/ui/detail/FavoriteFileDetailUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FavoriteFileDetailUI favoriteFileDetailUI = this.f95189e;
        int i16 = favoriteFileDetailUI.F.field_id;
        long j16 = favoriteFileDetailUI.F.field_localId;
        Intent intent = new Intent();
        intent.putExtra("rawUrl", this.f95188d);
        intent.putExtra("is_favorite_item", true);
        intent.putExtra("fav_local_id", favoriteFileDetailUI.F.field_localId);
        intent.putExtra("geta8key_scene", 14);
        intent.putExtra("geta8key_scene", 14);
        oq4.l.j(favoriteFileDetailUI.getContext(), "webview", ".ui.tools.WebViewUI", intent, null);
        ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/detail/FavoriteFileDetailUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

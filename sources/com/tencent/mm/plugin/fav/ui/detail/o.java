package com.tencent.mm.plugin.fav.ui.detail;

import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.view.View;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class o implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ String f95172d;

    /* renamed from: e */
    public final /* synthetic */ FavoriteFileDetailUI f95173e;

    public o(FavoriteFileDetailUI favoriteFileDetailUI, String str) {
        this.f95173e = favoriteFileDetailUI;
        this.f95172d = str;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fav/ui/detail/FavoriteFileDetailUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        Bundle bundle = new Bundle();
        bundle.putString("key_snsad_statextstr", this.f95173e.G.I1);
        intent.putExtra("jsapiargs", bundle);
        intent.putExtra("rawUrl", this.f95172d);
        intent.putExtra("useJs", true);
        new q3(Looper.getMainLooper()).post(new d(this, intent));
        ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/detail/FavoriteFileDetailUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

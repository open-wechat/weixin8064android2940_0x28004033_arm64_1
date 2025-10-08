package com.tencent.mm.plugin.fav.ui.detail;

import android.widget.Toast;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class n implements n70.a0 {

    /* renamed from: a */
    public final /* synthetic */ String f95167a;

    /* renamed from: b */
    public final /* synthetic */ FavoriteFileDetailUI f95168b;

    public n(FavoriteFileDetailUI favoriteFileDetailUI, String str) {
        this.f95168b = favoriteFileDetailUI;
        this.f95167a = str;
    }

    @Override // n70.a0
    public void a(String str, String str2) {
        m2.j("MicroMsg.FavoriteFileDetailUI", "%d save video now video path %s out path %s", Integer.valueOf(hashCode()), this.f95167a, str2);
        FavoriteFileDetailUI favoriteFileDetailUI = this.f95168b;
        Toast.makeText(favoriteFileDetailUI.getContext(), favoriteFileDetailUI.getString(R.string.k7b, mt4.c.c(str2)), 1).show();
        mt4.c.f(str2, favoriteFileDetailUI.getContext());
    }

    @Override // n70.a0
    public void b(String str, String str2) {
        m2.j("MicroMsg.FavoriteFileDetailUI", "%d save video now video path %s out path %s", Integer.valueOf(hashCode()), this.f95167a, str2);
        FavoriteFileDetailUI favoriteFileDetailUI = this.f95168b;
        Toast.makeText(favoriteFileDetailUI.getContext(), favoriteFileDetailUI.getString(R.string.k7a), 1).show();
    }
}

package com.tencent.mm.plugin.fav.ui.detail;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fav.ui.fa;

/* loaded from: classes13.dex */
public class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f95129d;

    public g(h hVar) {
        this.f95129d = hVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        h hVar = this.f95129d;
        tw4.e1.i(hVar.f95135d.getContext(), R.string.k7_, R.string.k7u);
        FavoriteFileDetailUI favoriteFileDetailUI = hVar.f95135d;
        Bitmap bitmapI = fa.i(favoriteFileDetailUI.G, favoriteFileDetailUI.F);
        ImageView imageView = (ImageView) hVar.f95135d.findViewById(R.id.f43706p12);
        if (imageView != null) {
            imageView.setImageBitmap(bitmapI);
            imageView.setVisibility(0);
        }
    }
}

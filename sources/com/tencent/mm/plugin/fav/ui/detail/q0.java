package com.tencent.mm.plugin.fav.ui.detail;

import android.graphics.Bitmap;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.feature.emoji.api.j5;

/* loaded from: classes13.dex */
public class q0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f95181d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r0 f95182e;

    public q0(r0 r0Var, Bitmap bitmap) {
        this.f95182e = r0Var;
        this.f95181d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        r0 r0Var = this.f95182e;
        FavoriteImgDetailUI favoriteImgDetailUI = r0Var.f95186e;
        int i16 = FavoriteImgDetailUI.f95040x;
        favoriteImgDetailUI.getClass();
        x0 x0Var = r0Var.f95185d;
        Bitmap bitmapP6 = this.f95181d;
        if (bitmapP6 == null) {
            bitmapP6 = favoriteImgDetailUI.P6(x0Var.f95209a);
        }
        if (bitmapP6 != null) {
            bitmapP6.getWidth();
            bitmapP6.getHeight();
            x0Var.f95218j = bitmapP6.getWidth();
            x0Var.f95219k = bitmapP6.getHeight();
        }
        try {
            ViewGroup.LayoutParams layoutParams = x0Var.f95210b.getLayoutParams();
            layoutParams.width = -1;
            int width = bitmapP6.getWidth();
            int i17 = favoriteImgDetailUI.f95042o;
            if (width > i17 / 3) {
                int width2 = (int) ((i17 / bitmapP6.getWidth()) * bitmapP6.getHeight());
                layoutParams.height = width2;
                boolean z16 = com.tencent.mm.sdk.platformtools.l1.f182313a;
                com.tencent.mm.sdk.platformtools.v1 v1Var = com.tencent.mm.sdk.platformtools.u1.f182526a;
                if (width2 > v1Var.f182551a) {
                    int width3 = bitmapP6.getWidth();
                    int height = bitmapP6.getHeight();
                    int i18 = v1Var.f182551a;
                    if (width3 < i18 && height < i18) {
                        x0Var.f95210b.setScaleType(ImageView.ScaleType.FIT_XY);
                    } else {
                        layoutParams.height = i18 >> 2;
                        x0Var.f95210b.setScaleType(ImageView.ScaleType.CENTER_CROP);
                    }
                } else {
                    x0Var.f95210b.setScaleType(ImageView.ScaleType.FIT_XY);
                }
            } else {
                int height2 = bitmapP6.getHeight();
                boolean z17 = com.tencent.mm.sdk.platformtools.l1.f182313a;
                int i19 = com.tencent.mm.sdk.platformtools.u1.f182526a.f182551a;
                if (height2 > i19) {
                    layoutParams.height = i19 >> 2;
                    x0Var.f95210b.setScaleType(ImageView.ScaleType.CENTER_CROP);
                } else {
                    if (x0Var.f95210b.getMinimumWidth() > bitmapP6.getWidth()) {
                        layoutParams.width = x0Var.f95210b.getMinimumWidth();
                    }
                    x0Var.f95210b.setScaleType(ImageView.ScaleType.FIT_CENTER);
                }
            }
            String strX = vz1.o1.x(x0Var.f95209a);
            if (!com.tencent.mm.sdk.platformtools.y1.c(strX)) {
                x0Var.f95210b.setImageBitmap(bitmapP6);
                return;
            }
            try {
                ((com.tencent.mm.feature.emoji.e) ((j5) bv4.n0.c(j5.class))).getClass();
                com.tencent.mm.plugin.gif.b bVarA = com.tencent.mm.plugin.gif.d.c().a(strX + "_detail", strX);
                x0Var.f95210b.setImageDrawable(bVarA);
                bVarA.stop();
                bVarA.start();
            } catch (Exception unused) {
                x0Var.f95210b.setImageBitmap(bitmapP6);
            }
        } catch (Throwable unused2) {
        }
    }

    public String toString() {
        return super.toString() + "|renderView";
    }
}

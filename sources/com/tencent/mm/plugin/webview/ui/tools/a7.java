package com.tencent.mm.plugin.webview.ui.tools;

import android.graphics.Bitmap;
import android.os.RemoteException;
import android.view.MenuItem;
import android.widget.ImageView;
import java.util.HashMap;

/* loaded from: classes6.dex */
public class a7 implements tw4.j4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a6 f173863a;

    public a7(a6 a6Var) {
        this.f173863a = a6Var;
    }

    @Override // tw4.j4
    public void a(ImageView imageView, ImageView imageView2, MenuItem menuItem) {
        String str = ((Object) menuItem.getTitle()) + "";
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(((tw4.h4) menuItem).f367670z);
        a6 a6Var = this.f173863a;
        if (!zK0) {
            try {
                String strP8 = a6Var.c().C1.A.P8(((tw4.h4) menuItem).f367670z);
                HashMap map = z0.f177500a;
                Bitmap bitmapO0 = com.tencent.mm.sdk.platformtools.x.o0(vk4.z.f384099a.a(strP8), true, r11.getWidth() * 0.1f);
                imageView.setVisibility(8);
                imageView2.setImageBitmap(bitmapO0);
                imageView2.setScaleType(ImageView.ScaleType.FIT_XY);
                a6Var.f173838d.put(str, bitmapO0);
                return;
            } catch (RemoteException e16) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebViewMenuHelper", "handle share to recent friends, ex = " + e16.getMessage(), null);
                return;
            }
        }
        a6Var.getClass();
        if (menuItem.getItemId() >= 10000) {
            imageView.setVisibility(8);
            return;
        }
        com.tencent.mm.sdk.platformtools.u2 u2Var = a6Var.f173838d;
        if (u2Var.get(str) != null && !((Bitmap) u2Var.get(str)).isRecycled()) {
            imageView.setImageBitmap((Bitmap) u2Var.get(str));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebViewMenuHelper", "on attach icon, load from cache fail", null);
        try {
            String strP82 = a6Var.c().C1.A.P8(str);
            if (com.tencent.mm.sdk.platformtools.x8.K0(strP82)) {
                return;
            }
            HashMap map2 = z0.f177500a;
            Bitmap bitmapA = vk4.z.f384099a.a(strP82);
            if (bitmapA == null || bitmapA.isRecycled()) {
                return;
            }
            imageView.setImageBitmap(bitmapA);
            u2Var.put(str, bitmapA);
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebViewMenuHelper", "getheadimg, ex = " + e17.getMessage(), null);
        }
    }
}

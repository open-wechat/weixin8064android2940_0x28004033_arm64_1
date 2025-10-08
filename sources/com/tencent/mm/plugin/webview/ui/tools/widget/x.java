package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.graphics.Bitmap;
import android.os.RemoteException;
import android.view.MenuItem;
import android.widget.ImageView;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public final class x implements tw4.j4 {

    /* renamed from: a */
    public final /* synthetic */ d0 f177423a;

    public x(d0 d0Var) {
        this.f177423a = d0Var;
    }

    @Override // tw4.j4
    public final void a(ImageView imageView, ImageView imageView2, MenuItem menuItem) {
        d0 d0Var = this.f177423a;
        String str = ((Object) menuItem.getTitle()) + "";
        if (x8.K0(((tw4.h4) menuItem).f367670z)) {
            return;
        }
        try {
            String strP8 = d0Var.e().e0().P8(((tw4.h4) menuItem).f367670z);
            kotlin.jvm.internal.o.f(strP8, "getHeadImgPath(...)");
            Bitmap bitmapA = vk4.z.f384099a.a(strP8);
            if (bitmapA == null) {
                return;
            }
            Bitmap bitmapO0 = com.tencent.mm.sdk.platformtools.x.o0(bitmapA, true, bitmapA.getWidth() * 0.1f);
            imageView.setVisibility(8);
            imageView2.setImageBitmap(bitmapO0);
            imageView2.setScaleType(ImageView.ScaleType.FIT_XY);
            d0Var.f176986b.put(str, bitmapO0);
        } catch (RemoteException e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.HalfScreenWebViewMenuHelper", "handle share to recent friends, ex = " + e16.getMessage(), null);
        }
    }
}

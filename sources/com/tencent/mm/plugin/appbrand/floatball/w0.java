package com.tencent.mm.plugin.appbrand.floatball;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes8.dex */
public class w0 implements com.tencent.mm.plugin.appbrand.utils.c0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c1 f73735a;

    public w0(c1 c1Var) {
        this.f73735a = c1Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.c0
    public void a(String str) {
        m2.j("MicroMsg.AppBrand.AppBrandVideoBackgroundPlayFloatBallHelper", "loadAlbum, localPath: " + str, null);
        Bitmap bitmapD0 = com.tencent.mm.sdk.platformtools.x.d0(str);
        if (bitmapD0 == null) {
            m2.s("MicroMsg.AppBrand.AppBrandVideoBackgroundPlayFloatBallHelper", "loadAlbum, albumBitmap is null", null);
            x3.h(new v0(this));
        } else {
            c1 c1Var = this.f73735a;
            c1Var.G2(bitmapD0, c1Var.f73648y.j());
        }
    }
}

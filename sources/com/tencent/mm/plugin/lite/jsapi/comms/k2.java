package com.tencent.mm.plugin.lite.jsapi.comms;

import android.graphics.Bitmap;
import org.json.JSONException;

/* loaded from: classes9.dex */
public final class k2 implements d30.y {

    /* renamed from: a */
    public final /* synthetic */ l2 f135098a;

    public k2(l2 l2Var) {
        this.f135098a = l2Var;
    }

    @Override // d30.y
    public final void a(Bitmap bitmap, byte[] bArr) throws JSONException {
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(bitmap != null ? bitmap.getWidth() : 0);
        objArr[1] = Integer.valueOf(bitmap != null ? bitmap.getHeight() : 0);
        com.tencent.mm.sdk.platformtools.m2.j("LiteAppJsApiGetThemeColorForImage", "loadImage done size:%d,%d", objArr);
        boolean z16 = l2.f135104g.length() > 0;
        l2 l2Var = this.f135098a;
        if (z16) {
            l2Var.A(bitmap, l2.f135104g);
            return;
        }
        String strZ = l2Var.z(bitmap);
        com.tencent.mm.sdk.platformtools.m2.j("LiteAppJsApiGetThemeColorForImage", "color:%s", strZ);
        l2Var.f134947f.c(ph5.b1.d(new oh5.l("color", strZ)));
    }
}

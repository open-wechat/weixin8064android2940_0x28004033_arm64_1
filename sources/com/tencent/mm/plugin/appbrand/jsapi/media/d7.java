package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import java.io.InputStream;

@cv4.b
/* loaded from: classes6.dex */
public class d7 extends bv4.w implements x1 {
    @Override // com.tencent.mm.plugin.appbrand.jsapi.media.x1
    public Bitmap O9(InputStream inputStream, Rect rect, BitmapFactory.Options options) {
        return com.tencent.mm.graphics.e.g(inputStream, rect, options);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.media.x1
    public Bitmap fg(InputStream inputStream) {
        return com.tencent.mm.sdk.platformtools.x.K(inputStream);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.media.x1
    public Bitmap kb(String str, BitmapFactory.Options options) {
        return com.tencent.mm.graphics.e.d(str, options);
    }
}

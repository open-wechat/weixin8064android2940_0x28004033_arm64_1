package com.tencent.mm.plugin.music.ui;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class d implements wt0.r {

    /* renamed from: d */
    public static final d f141914d = new d();

    @Override // wt0.r
    public Bitmap c(Bitmap bitmap) {
        Bitmap bitmapF0;
        kotlin.jvm.internal.o.g(bitmap, "bitmap");
        if (bitmap.getWidth() > 0 && bitmap.getHeight() > 0) {
            try {
                if (bitmap.getWidth() == bitmap.getHeight()) {
                    bitmapF0 = bitmap;
                } else {
                    int iMin = Math.min(bitmap.getWidth(), bitmap.getHeight());
                    if (iMin <= 0) {
                        iMin = Math.max(bitmap.getWidth(), bitmap.getHeight());
                    }
                    bitmapF0 = com.tencent.mm.sdk.platformtools.x.f0(bitmap, iMin, iMin, true);
                }
                if (bitmapF0 != null) {
                    return bitmapF0;
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.FloatBallMusicView", e16, "getRoundBitmap exception", new Object[0]);
            }
        }
        return bitmap;
    }

    @Override // wt0.i0
    public String key() {
        return "FloatBallMusicCoverNew";
    }
}

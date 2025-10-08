package eo3;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.scanner.api.ScanGoodsRequest;
import com.tencent.mm.plugin.scanner.model.s1;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class b0 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ScanGoodsRequest f222493a;

    public b0(ScanGoodsRequest scanGoodsRequest) {
        this.f222493a = scanGoodsRequest;
    }

    @Override // a65.a
    public Object call(Object obj) {
        Bitmap bitmapA = s1.f149694a.a(this.f222493a.f149334r);
        if (bitmapA == null || bitmapA.isRecycled()) {
            e65.u.b().a(h65.j.c(Boolean.FALSE, "tipsImage getResource failed"));
            return null;
        }
        try {
            if (!bitmapA.isRecycled()) {
                bitmapA = com.tencent.mm.sdk.platformtools.x.o0(bitmapA, false, (float) Math.floor(((bitmapA.getWidth() > bitmapA.getHeight() ? bitmapA.getWidth() : bitmapA.getHeight()) / 2.0d) + 0.5d));
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.ScanViewUtils", e16, "decodeRoundBitmap exception", new Object[0]);
            bitmapA = null;
        }
        return bitmapA;
    }
}

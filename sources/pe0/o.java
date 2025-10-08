package pe0;

import android.graphics.Bitmap;

/* loaded from: classes7.dex */
public final class o extends ct4.t {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(ct4.r pipeline) {
        super(pipeline);
        kotlin.jvm.internal.o.g(pipeline, "pipeline");
    }

    @Override // ct4.t
    public void c() {
        zs4.c cVar = (zs4.c) h().d("Common_ImageViewRef");
        if (cVar != null) {
            zs4.b.g(new m(h().k("Common_ImageKey"), cVar));
        }
    }

    @Override // ct4.t
    public void e() {
        String strK = h().k("Common_ImageKey");
        Bitmap bitmapE = vu0.a.b().e(strK);
        if (bitmapE != null) {
            zs4.b.g(new n(strK, this, bitmapE));
        }
    }
}

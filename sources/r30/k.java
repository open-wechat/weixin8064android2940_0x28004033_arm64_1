package r30;

import android.graphics.Bitmap;
import bv4.n0;
import com.tencent.mm.modelimage.c2;
import ct4.r;
import ct4.t;
import d30.c0;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class k extends t {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(r pipeline) {
        super(pipeline);
        o.g(pipeline, "pipeline");
    }

    @Override // ct4.t
    public void c() {
        zs4.c cVar = (zs4.c) h().d("Common_ImageViewRef");
        if (cVar != null) {
            zs4.b.g(new i(h().k("Common_ImageKey"), cVar));
        }
    }

    @Override // ct4.t
    public void e() {
        String strK = h().k("Common_ImageKey");
        ((c30.i) ((c0) n0.c(c0.class))).getClass();
        Bitmap bitmap = (Bitmap) ((mn0.h) c2.ya().f67012d).i(strK);
        if (bitmap != null) {
            zs4.b.g(new j(strK, this, bitmap));
        }
    }
}

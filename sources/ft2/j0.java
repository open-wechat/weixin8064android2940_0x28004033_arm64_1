package ft2;

import android.graphics.Bitmap;

/* loaded from: classes10.dex */
public class j0 implements rj.h {
    public j0(o0 o0Var) {
    }

    @Override // rj.h
    public void a(Object obj, Object obj2, Object obj3) {
        Bitmap bitmap;
        m0 m0Var = (m0) obj2;
        if (m0Var == null || (bitmap = m0Var.f233454a) == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GalleryCache", "bitmap recycle %s.", bitmap.toString());
        bitmap.recycle();
    }
}

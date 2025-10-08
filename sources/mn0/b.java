package mn0;

import android.graphics.Bitmap;

/* loaded from: classes3.dex */
public class b implements g {
    @Override // mn0.g
    public int a(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap == null || bitmap.isRecycled()) {
            return 0;
        }
        return eo.h.a(19) ? bitmap.getByteCount() : bitmap.getAllocationByteCount();
    }
}

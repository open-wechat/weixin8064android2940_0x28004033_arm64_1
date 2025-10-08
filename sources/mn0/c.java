package mn0;

import android.graphics.Bitmap;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public class c implements g {
    @Override // mn0.g
    public int a(Object obj) {
        Bitmap bitmap;
        WeakReference weakReference = (WeakReference) obj;
        if (weakReference == null || (bitmap = (Bitmap) weakReference.get()) == null || bitmap.isRecycled()) {
            return 0;
        }
        return eo.h.a(19) ? bitmap.getByteCount() : bitmap.getAllocationByteCount();
    }
}

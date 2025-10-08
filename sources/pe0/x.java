package pe0;

import android.graphics.Bitmap;

/* loaded from: classes9.dex */
public abstract class x {
    public static final String a(Bitmap bitmap) {
        if (bitmap == null) {
            return "null";
        }
        return "[" + xj0.a.a(bitmap) + ';' + bitmap.getWidth() + ';' + bitmap.getHeight() + ']';
    }
}

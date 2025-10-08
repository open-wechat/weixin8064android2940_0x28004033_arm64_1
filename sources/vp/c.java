package vp;

import android.graphics.Bitmap;
import java.util.Objects;
import mn0.h;

/* loaded from: classes10.dex */
public final class c {

    /* renamed from: a */
    public static final c f385283a = new c();

    /* renamed from: b */
    public static final h f385284b = new h(500, c.class);

    public final Bitmap a(String str) {
        Bitmap bitmap;
        if (str == null || (bitmap = (Bitmap) f385284b.get(str)) == null || bitmap.isRecycled()) {
            return null;
        }
        return bitmap;
    }

    public final void b(String str, Bitmap bitmap) {
        Objects.toString(bitmap);
        if (str != null) {
            h hVar = f385284b;
            if (bitmap == null || bitmap.isRecycled()) {
                hVar.remove(str);
            } else {
                hVar.put(str, bitmap);
            }
        }
    }
}

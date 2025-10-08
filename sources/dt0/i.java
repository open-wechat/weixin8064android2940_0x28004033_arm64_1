package dt0;

import a2.a0;
import android.graphics.Bitmap;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public abstract class i {
    static {
        oh5.h.b(oh5.i.f319905f, h.f215944d);
    }

    public static final d2.c a(Drawable drawable) {
        o.g(drawable, "<this>");
        if (drawable instanceof BitmapDrawable) {
            Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
            o.f(bitmap, "getBitmap(...)");
            return new d2.a(a2.e.b(bitmap), 0L, 0L, 6, null);
        }
        if (drawable instanceof ColorDrawable) {
            return new d2.b(a0.b(((ColorDrawable) drawable).getColor()), null);
        }
        if (drawable instanceof AnimationDrawable) {
            Drawable drawableMutate = drawable.mutate();
            o.f(drawableMutate, "mutate(...)");
            return new f(drawableMutate);
        }
        Drawable drawableMutate2 = drawable.mutate();
        o.f(drawableMutate2, "mutate(...)");
        return new g(drawableMutate2);
    }
}

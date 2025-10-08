package g4;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.view.PointerIcon;

/* loaded from: classes12.dex */
public abstract class q0 {
    public static PointerIcon a(Bitmap bitmap, float f16, float f17) {
        return PointerIcon.create(bitmap, f16, f17);
    }

    public static PointerIcon b(Context context, int i16) {
        return PointerIcon.getSystemIcon(context, i16);
    }

    public static PointerIcon c(Resources resources, int i16) {
        return PointerIcon.load(resources, i16);
    }
}

package w3;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* loaded from: classes11.dex */
public abstract class l {
    public static Drawable a(Resources resources, int i16, Resources.Theme theme) {
        return resources.getDrawable(i16, theme);
    }

    public static Drawable b(Resources resources, int i16, int i17, Resources.Theme theme) {
        return resources.getDrawableForDensity(i16, i17, theme);
    }
}

package r75;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.TypedValue;

/* loaded from: classes7.dex */
public abstract class j1 {
    public static int a(Context context, int i16) throws Resources.NotFoundException {
        TypedValue typedValue = new TypedValue();
        Resources.Theme theme = context.getTheme();
        theme.resolveAttribute(i16, typedValue, true);
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(typedValue.resourceId, new int[]{i16});
        try {
            return typedArrayObtainStyledAttributes.getResourceId(0, 0);
        } catch (Exception unused) {
            typedArrayObtainStyledAttributes.recycle();
            return 0;
        }
    }
}

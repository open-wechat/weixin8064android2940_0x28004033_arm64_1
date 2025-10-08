package wi0;

import android.content.Context;

/* loaded from: classes.dex */
public abstract class h {
    public static int a(Context context, float f16) {
        return (int) ((f16 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }
}

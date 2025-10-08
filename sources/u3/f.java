package u3;

import android.content.Context;

/* loaded from: classes8.dex */
public abstract class f {
    public static int a(Context context, int i16) {
        return context.getColor(i16);
    }

    public static <T> T b(Context context, Class<T> cls) {
        return (T) context.getSystemService(cls);
    }

    public static String c(Context context, Class<?> cls) {
        return context.getSystemServiceName(cls);
    }
}

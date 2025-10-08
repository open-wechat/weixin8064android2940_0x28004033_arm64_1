package androidx.camera.core.internal.compat;

import android.media.ImageWriter;
import android.os.Build;
import android.view.Surface;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes6.dex */
final class ImageWriterCompatApi26Impl {
    private static final String TAG = "ImageWriterCompatApi26";
    private static Method sNewInstanceMethod;

    static {
        try {
            Class cls = Integer.TYPE;
            sNewInstanceMethod = ImageWriter.class.getMethod("newInstance", Surface.class, cls, cls);
        } catch (NoSuchMethodException unused) {
        }
    }

    private ImageWriterCompatApi26Impl() {
    }

    public static ImageWriter newInstance(Surface surface, int i16, int i17) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Throwable th6 = null;
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                Object objInvoke = sNewInstanceMethod.invoke(null, surface, Integer.valueOf(i16), Integer.valueOf(i17));
                objInvoke.getClass();
                return (ImageWriter) objInvoke;
            } catch (IllegalAccessException | InvocationTargetException e16) {
                th6 = e16;
            }
        }
        throw new RuntimeException("Unable to invoke newInstance(Surface, int, int) via reflection.", th6);
    }
}

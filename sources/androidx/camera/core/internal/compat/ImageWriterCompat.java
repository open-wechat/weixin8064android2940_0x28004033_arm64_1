package androidx.camera.core.internal.compat;

import android.media.Image;
import android.media.ImageWriter;
import android.os.Build;
import android.view.Surface;

/* loaded from: classes13.dex */
public final class ImageWriterCompat {
    private ImageWriterCompat() {
    }

    public static void close(ImageWriter imageWriter) {
        ImageWriterCompatApi23Impl.close(imageWriter);
    }

    public static Image dequeueInputImage(ImageWriter imageWriter) {
        return ImageWriterCompatApi23Impl.dequeueInputImage(imageWriter);
    }

    public static ImageWriter newInstance(Surface surface, int i16, int i17) {
        int i18 = Build.VERSION.SDK_INT;
        if (i18 >= 29) {
            return ImageWriterCompatApi29Impl.newInstance(surface, i16, i17);
        }
        if (i18 >= 26) {
            return ImageWriterCompatApi26Impl.newInstance(surface, i16, i17);
        }
        throw new RuntimeException("Unable to call newInstance(Surface, int, int) on API " + i18 + ". Version 26 or higher required.");
    }

    public static void queueInputImage(ImageWriter imageWriter, Image image) {
        ImageWriterCompatApi23Impl.queueInputImage(imageWriter, image);
    }

    public static ImageWriter newInstance(Surface surface, int i16) {
        return ImageWriterCompatApi23Impl.newInstance(surface, i16);
    }
}

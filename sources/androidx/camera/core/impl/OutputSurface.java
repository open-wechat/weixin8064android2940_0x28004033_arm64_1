package androidx.camera.core.impl;

import android.util.Size;
import android.view.Surface;

/* loaded from: classes14.dex */
public abstract class OutputSurface {
    public static OutputSurface create(Surface surface, Size size, int i16) {
        return new AutoValue_OutputSurface(surface, size, i16);
    }

    public abstract int getImageFormat();

    public abstract Size getSize();

    public abstract Surface getSurface();
}

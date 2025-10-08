package androidx.camera.core;

import android.graphics.Rect;
import android.util.Size;

/* loaded from: classes14.dex */
public abstract class ResolutionInfo {
    public static ResolutionInfo create(Size size, Rect rect, int i16) {
        return new AutoValue_ResolutionInfo(size, rect, i16);
    }

    public abstract Rect getCropRect();

    public abstract Size getResolution();

    public abstract int getRotationDegrees();
}

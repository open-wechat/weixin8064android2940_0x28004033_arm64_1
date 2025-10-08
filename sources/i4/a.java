package i4;

import android.graphics.Path;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;

/* loaded from: classes7.dex */
public abstract class a {
    public static Interpolator a(float f16, float f17) {
        return new PathInterpolator(f16, f17);
    }

    public static Interpolator b(float f16, float f17, float f18, float f19) {
        return new PathInterpolator(f16, f17, f18, f19);
    }

    public static Interpolator c(Path path) {
        return new PathInterpolator(path);
    }
}

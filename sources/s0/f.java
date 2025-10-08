package s0;

import android.graphics.drawable.Drawable;

/* loaded from: classes12.dex */
public abstract class f extends Drawable {

    /* renamed from: a, reason: collision with root package name */
    public static final double f351273a = Math.cos(Math.toRadians(45.0d));

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f351274b = 0;

    public static float a(float f16, float f17, boolean z16) {
        return z16 ? (float) ((f16 * 1.5f) + ((1.0d - f351273a) * f17)) : f16 * 1.5f;
    }
}

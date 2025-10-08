package x0;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.EdgeEffect;

/* loaded from: classes12.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final e f418703a = new e();

    public final EdgeEffect a(Context context, AttributeSet attributeSet) {
        kotlin.jvm.internal.o.g(context, "context");
        try {
            return new EdgeEffect(context, attributeSet);
        } catch (Throwable unused) {
            return new EdgeEffect(context);
        }
    }

    public final float b(EdgeEffect edgeEffect) {
        kotlin.jvm.internal.o.g(edgeEffect, "edgeEffect");
        try {
            return edgeEffect.getDistance();
        } catch (Throwable unused) {
            return 0.0f;
        }
    }

    public final float c(EdgeEffect edgeEffect, float f16, float f17) {
        kotlin.jvm.internal.o.g(edgeEffect, "edgeEffect");
        try {
            return edgeEffect.onPullDistance(f16, f17);
        } catch (Throwable unused) {
            edgeEffect.onPull(f16, f17);
            return 0.0f;
        }
    }
}

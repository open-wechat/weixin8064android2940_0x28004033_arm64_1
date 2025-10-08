package x0;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.EdgeEffect;

/* loaded from: classes12.dex */
public final class p1 {

    /* renamed from: a, reason: collision with root package name */
    public static final p1 f418906a = new p1();

    public final EdgeEffect a(Context context, AttributeSet attributeSet) {
        kotlin.jvm.internal.o.g(context, "context");
        return Build.VERSION.SDK_INT >= 31 ? e.f418703a.a(context, attributeSet) : new EdgeEffect(context);
    }

    public final float b(EdgeEffect edgeEffect) {
        kotlin.jvm.internal.o.g(edgeEffect, "<this>");
        if (Build.VERSION.SDK_INT >= 31) {
            return e.f418703a.b(edgeEffect);
        }
        return 0.0f;
    }

    public final float c(EdgeEffect edgeEffect, float f16, float f17) {
        kotlin.jvm.internal.o.g(edgeEffect, "<this>");
        if (Build.VERSION.SDK_INT >= 31) {
            return e.f418703a.c(edgeEffect, f16, f17);
        }
        edgeEffect.onPull(f16, f17);
        return f16;
    }
}

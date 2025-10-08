package ld2;

import android.content.Context;
import android.view.ViewConfiguration;

/* loaded from: classes9.dex */
public final class w0 {

    /* renamed from: b, reason: collision with root package name */
    public static final float f297834b = (float) (Math.log(0.78d) / Math.log(0.9d));

    /* renamed from: c, reason: collision with root package name */
    public static final float f297835c = ViewConfiguration.getScrollFriction();

    /* renamed from: a, reason: collision with root package name */
    public final float f297836a;

    public w0(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f297836a = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
    }

    public final double a(int i16) {
        float fAbs = Math.abs(i16) * 0.35f;
        float f16 = f297835c;
        float f17 = this.f297836a;
        double dLog = Math.log(fAbs / (f16 * f17));
        float f18 = f297834b;
        return Math.exp(dLog * (f18 / (f18 - 1.0d))) * f16 * f17;
    }

    public final int b(double d16) {
        double d17 = f297834b;
        float f16 = f297835c;
        return Math.abs((int) (((Math.exp(((d17 - 1.0d) * Math.log(d16 / (f16 * r5))) / d17) * f16) * this.f297836a) / 0.3499999940395355d));
    }
}

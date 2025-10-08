package a2;

import android.graphics.PathMeasure;

/* loaded from: classes12.dex */
public final class j implements s0 {

    /* renamed from: a, reason: collision with root package name */
    public final PathMeasure f733a;

    public j(PathMeasure internalPathMeasure) {
        kotlin.jvm.internal.o.g(internalPathMeasure, "internalPathMeasure");
        this.f733a = internalPathMeasure;
    }

    public boolean a(float f16, float f17, p0 destination, boolean z16) {
        kotlin.jvm.internal.o.g(destination, "destination");
        if (destination instanceof i) {
            return this.f733a.getSegment(f16, f17, ((i) destination).f721a, z16);
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }
}

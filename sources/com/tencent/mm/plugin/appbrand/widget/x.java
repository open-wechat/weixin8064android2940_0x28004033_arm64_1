package com.tencent.mm.plugin.appbrand.widget;

import android.graphics.Path;
import android.view.animation.Interpolator;

/* loaded from: classes12.dex */
public abstract class x {

    /* renamed from: a, reason: collision with root package name */
    public static final Interpolator f86847a;

    static {
        Path path = new Path();
        path.lineTo(0.5f, 0.0f);
        path.cubicTo(0.7f, 0.0f, 0.6f, 1.0f, 1.0f, 1.0f);
        f86847a = i4.a.c(path);
    }
}

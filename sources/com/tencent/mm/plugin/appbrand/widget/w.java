package com.tencent.mm.plugin.appbrand.widget;

import android.graphics.Path;
import android.view.animation.Interpolator;

/* loaded from: classes12.dex */
public abstract class w {

    /* renamed from: a, reason: collision with root package name */
    public static final Interpolator f86846a;

    static {
        Path path = new Path();
        path.cubicTo(0.2f, 0.0f, 0.1f, 1.0f, 0.5f, 1.0f);
        path.lineTo(1.0f, 1.0f);
        f86846a = i4.a.c(path);
    }
}

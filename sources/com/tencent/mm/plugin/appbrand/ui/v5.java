package com.tencent.mm.plugin.appbrand.ui;

import android.graphics.Bitmap;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes3.dex */
public final class v5 implements wt0.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w5 f85045d;

    public v5(w5 w5Var) {
        this.f85045d = w5Var;
    }

    @Override // wt0.r
    public Bitmap c(Bitmap bitmap) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        kotlin.jvm.internal.o.g(bitmap, "bitmap");
        Bitmap bitmapP0 = com.tencent.mm.sdk.platformtools.x.p0(bitmap, false, is4.a.a(this.f85045d.f85071c, 30.0f), false, null);
        kotlin.jvm.internal.o.f(bitmapP0, "getRoundedCornerBitmap(...)");
        return bitmapP0;
    }

    @Override // wt0.i0
    public String key() {
        return "";
    }
}

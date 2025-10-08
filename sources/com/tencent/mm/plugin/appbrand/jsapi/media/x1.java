package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import java.io.InputStream;

/* loaded from: classes6.dex */
public interface x1 extends bv4.m {

    /* renamed from: t0, reason: collision with root package name */
    public static final x1 f77275t0 = new v1();

    Bitmap O9(InputStream inputStream, Rect rect, BitmapFactory.Options options);

    Bitmap fg(InputStream inputStream);

    Bitmap kb(String str, BitmapFactory.Options options);
}

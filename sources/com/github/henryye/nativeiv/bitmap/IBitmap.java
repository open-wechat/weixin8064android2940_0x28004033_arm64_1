package com.github.henryye.nativeiv.bitmap;

import com.github.henryye.nativeiv.ImageDecodeConfig;
import java.io.InputStream;
import v7.c;

/* loaded from: classes8.dex */
public interface IBitmap<Type> {
    void decodeInputStream(InputStream inputStream, ImageDecodeConfig imageDecodeConfig, c cVar);

    long getDecodeTime();

    BitmapType getType();

    Object provide();

    void recycle();
}

package com.davemorrissey.labs.subscaleview.decoder;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.net.Uri;

/* loaded from: classes13.dex */
public interface ImageRegionDecoder {
    Bitmap decodeRegion(Rect rect, int i16);

    Point init(Context context, Uri uri);

    boolean isReady();

    void recycle();
}

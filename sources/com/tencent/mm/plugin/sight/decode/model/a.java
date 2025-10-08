package com.tencent.mm.plugin.sight.decode.model;

import android.graphics.Bitmap;

/* loaded from: classes4.dex */
public interface a {
    void c(String str, boolean z16, int i16);

    void d(int i16, int i17);

    Object getTagObject();

    String getVideoPath();

    void setCanPlay(boolean z16);

    void setDrawableWidth(int i16);

    void setPosition(int i16);

    void setThumbBmp(Bitmap bitmap);
}

package a74;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.view.Surface;

/* loaded from: classes14.dex */
public interface b {
    void a(int i16, int i17);

    Bitmap getBitmap();

    Surface getSurface();

    int getVideoHeight();

    int getVideoWidth();

    void reset();

    void setCropRect(Rect rect);

    void setOpaqueInfo(boolean z16);

    void setScaleType(int i16);

    void setSurfaceListener(a aVar);

    void setTagPrefix(String str);
}

package xm2;

import android.graphics.Bitmap;
import android.view.View;

/* loaded from: classes13.dex */
public interface l9 {
    void a(di5.a aVar, di5.a aVar2, di5.l lVar);

    void destroy();

    Bitmap getBitmap();

    long getCurrentPositionMs();

    View getView();

    void resume();

    void seekTo(long j16);
}

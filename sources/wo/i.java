package wo;

import android.graphics.Canvas;
import android.view.View;

/* loaded from: classes14.dex */
public interface i {
    void a(h hVar);

    float b();

    View getView();

    Canvas lockCanvas();

    void setOnTouchListener(View.OnTouchListener onTouchListener);

    void unlock();

    void unlockCanvasAndPost(Canvas canvas);
}

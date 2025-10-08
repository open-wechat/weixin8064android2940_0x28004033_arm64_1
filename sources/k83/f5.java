package k83;

import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewOutlineProvider;

/* loaded from: classes3.dex */
public final class f5 extends ViewOutlineProvider {

    /* renamed from: a, reason: collision with root package name */
    public final float f287387a;

    public f5(float f16) {
        this.f287387a = f16;
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        Rect rect = new Rect();
        if (view != null) {
            view.getDrawingRect(rect);
        }
        RectF rectF = new RectF(0.0f, 0.0f, (rect.right - rect.left) - 0.0f, (rect.bottom - rect.top) - 0.0f);
        float f16 = this.f287387a;
        float[] fArr = {f16, f16, f16, f16, 0.0f, 0.0f, 0.0f, 0.0f};
        if (outline != null) {
            Path path = new Path();
            path.addRoundRect(rectF, fArr, Path.Direction.CCW);
            outline.setConvexPath(path);
        }
    }
}

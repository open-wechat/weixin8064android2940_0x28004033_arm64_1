package d15;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* loaded from: classes3.dex */
public final class d extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public Path f207477d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        setWillNotDraw(false);
    }

    public final void a(RectF rect, float f16, float f17, float f18, float f19) {
        kotlin.jvm.internal.o.g(rect, "rect");
        Path path = new Path();
        path.addRoundRect(rect, new float[]{f16, f17, f18, f17, f18, f19, f16, f19}, Path.Direction.CW);
        this.f207477d = path;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        Path path = this.f207477d;
        if (path == null) {
            super.draw(canvas);
            return;
        }
        canvas.save();
        try {
            canvas.clipPath(path);
            super.draw(canvas);
        } finally {
            canvas.restore();
        }
    }
}

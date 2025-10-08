package ua2;

import android.content.Context;
import android.graphics.Canvas;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class b extends a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context, d data) {
        super(context, data);
        o.g(context, "context");
        o.g(data, "data");
    }

    @Override // ua2.a
    public void a(Canvas canvas) {
        o.g(canvas, "canvas");
        canvas.save();
        float f16 = 2;
        canvas.drawCircle(getViewWidth() / f16, getViewHeight() / f16, getCircleRadius() - getPaint().getStrokeWidth(), getPaint());
        canvas.restore();
    }
}

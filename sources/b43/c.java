package b43;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import java.util.Objects;

/* loaded from: classes3.dex */
public final class c extends Drawable {

    /* renamed from: a, reason: collision with root package name */
    public final Paint f11860a;

    /* renamed from: b, reason: collision with root package name */
    public final Rect f11861b;

    public c(int i16) {
        Paint paint = new Paint(1);
        paint.setColor(i16);
        paint.setStyle(Paint.Style.FILL);
        this.f11860a = paint;
        this.f11861b = new Rect();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        float fWidth;
        int iHeight;
        kotlin.jvm.internal.o.g(canvas, "canvas");
        Rect rect = this.f11861b;
        if (rect.width() <= 0 || rect.height() <= 0) {
            fWidth = getBounds().width();
            iHeight = getBounds().height();
        } else {
            fWidth = rect.width();
            iHeight = rect.height();
        }
        float f16 = iHeight;
        Objects.toString(rect);
        float f17 = f16 / 2.0f;
        Paint paint = this.f11860a;
        canvas.drawCircle(f17, f17, f17, paint);
        float f18 = fWidth - f17;
        canvas.drawCircle(f18, f17, f17, paint);
        float f19 = 1;
        canvas.drawRect(f17 - f19, 0.0f, f18 + f19, f16, paint);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect bounds) {
        kotlin.jvm.internal.o.g(bounds, "bounds");
        super.onBoundsChange(bounds);
        int i16 = bounds.left;
        Rect rect = this.f11861b;
        rect.left = i16;
        rect.right = bounds.right;
        rect.top = bounds.top;
        rect.bottom = bounds.bottom;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i16) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}

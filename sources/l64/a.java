package l64;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class a extends Drawable {

    /* renamed from: a, reason: collision with root package name */
    public final float f296164a;

    /* renamed from: b, reason: collision with root package name */
    public final Paint f296165b;

    public a(float f16, int i16) {
        this.f296164a = f16;
        Paint paint = new Paint(1);
        this.f296165b = paint;
        paint.setColor(i16);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        o.g(canvas, "canvas");
        o.f(getBounds(), "getBounds(...)");
        float fHeight = r0.height() * this.f296164a;
        canvas.drawRoundRect(r0.left, r0.top, r0.right, r0.bottom, fHeight, fHeight, this.f296165b);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i16) {
        this.f296165b.setAlpha(i16);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f296165b.setColorFilter(colorFilter);
    }
}

package n83;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* loaded from: classes3.dex */
public class b extends Drawable {

    /* renamed from: a, reason: collision with root package name */
    public final float f309400a;

    /* renamed from: b, reason: collision with root package name */
    public final Paint f309401b;

    /* renamed from: c, reason: collision with root package name */
    public final RectF f309402c;

    /* renamed from: d, reason: collision with root package name */
    public final Rect f309403d;

    public b(int i16, float f16) {
        this.f309400a = f16;
        Paint paint = new Paint(5);
        this.f309401b = paint;
        paint.setColor(i16);
        this.f309402c = new RectF();
        this.f309403d = new Rect();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        RectF rectF = this.f309402c;
        Paint paint = this.f309401b;
        float f16 = this.f309400a;
        canvas.drawRoundRect(rectF, f16, f16, paint);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        outline.setRoundRect(this.f309403d, this.f309400a);
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        if (rect == null) {
            rect = getBounds();
        }
        this.f309402c.set(rect.left, rect.top, rect.right, rect.bottom);
        this.f309403d.set(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i16) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}

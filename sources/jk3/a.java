package jk3;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public final class a extends Drawable {

    /* renamed from: a, reason: collision with root package name */
    public final float f280631a;

    /* renamed from: b, reason: collision with root package name */
    public final Paint f280632b;

    /* renamed from: c, reason: collision with root package name */
    public final float f280633c;

    /* renamed from: d, reason: collision with root package name */
    public final float f280634d;

    public a(Resources resources) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(resources, "resources");
        this.f280631a = 2.0f;
        Paint paint = new Paint();
        this.f280632b = paint;
        paint.setColor(-1);
        paint.setAntiAlias(true);
        paint.setStrokeWidth(resources.getDimension(R.dimen.f37151uv));
        paint.setStyle(Paint.Style.FILL);
        this.f280633c = resources.getDimension(R.dimen.f37151uv);
        this.f280634d = resources.getDimension(R.dimen.f37149ut);
        resources.getDimension(R.dimen.f37150uu);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        float f16 = getBounds().left;
        float f17 = this.f280634d;
        float f18 = this.f280631a;
        float f19 = f16 - (f17 / f18);
        float f26 = getBounds().top - (f17 / f18);
        float f27 = getBounds().right + (f17 / f18);
        float f28 = getBounds().bottom + (f17 / f18);
        Paint paint = this.f280632b;
        paint.setStrokeWidth(this.f280633c / f18);
        paint.setAntiAlias(true);
        canvas.drawLines(new float[]{f19, f26, f27, f26, f27, f26, f27, f28, f27, f28, f19, f28, f19, f28, f19, f26}, paint);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i16) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}

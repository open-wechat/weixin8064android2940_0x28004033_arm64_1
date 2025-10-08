package je1;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes9.dex */
public class d extends Drawable {

    /* renamed from: a, reason: collision with root package name */
    public final Paint f279568a;

    /* renamed from: b, reason: collision with root package name */
    public final Drawable f279569b;

    /* renamed from: c, reason: collision with root package name */
    public RectF f279570c;

    /* renamed from: d, reason: collision with root package name */
    public float f279571d;

    /* renamed from: e, reason: collision with root package name */
    public final int f279572e = is4.a.f(a3.f181960a, R.dimen.f36506cn);

    public d(Drawable drawable) {
        this.f279569b = drawable;
        Paint paint = new Paint(1);
        this.f279568a = paint;
        paint.setColor(a3.f181964e.getColor(R.color.f36129vg));
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f279569b;
        Rect bounds = drawable.getBounds();
        int iSave = canvas.save();
        canvas.rotate(this.f279571d, ((bounds.right - bounds.left) * 0.5f) + bounds.left, ((bounds.bottom - bounds.top) * 0.5f) + bounds.top);
        canvas.drawOval(this.f279570c, this.f279568a);
        drawable.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f279572e;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f279572e;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f279569b;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i16) {
        Drawable drawable = this.f279569b;
        if (drawable != null) {
            drawable.setAlpha(i16);
        }
        this.f279568a.setAlpha(i16);
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int i16, int i17, int i18, int i19) {
        Drawable drawable = this.f279569b;
        if (drawable != null) {
            drawable.setBounds(i16, i17, i18, i19);
        }
        this.f279570c = new RectF(i16, i17, i18, i19);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f279568a.setColorFilter(colorFilter);
    }
}

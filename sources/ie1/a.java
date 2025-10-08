package ie1;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes3.dex */
public class a extends Drawable {

    /* renamed from: a, reason: collision with root package name */
    public final Paint f269459a;

    /* renamed from: b, reason: collision with root package name */
    public final Paint f269460b;

    /* renamed from: c, reason: collision with root package name */
    public final Path f269461c;

    /* renamed from: d, reason: collision with root package name */
    public final Path f269462d;

    /* renamed from: e, reason: collision with root package name */
    public final RectF f269463e = new RectF();

    /* renamed from: f, reason: collision with root package name */
    public float f269464f = 0.0f;

    /* renamed from: g, reason: collision with root package name */
    public int f269465g = 0;

    /* renamed from: h, reason: collision with root package name */
    public final int f269466h;

    /* renamed from: i, reason: collision with root package name */
    public int f269467i;

    public a() {
        int iB = is4.a.b(a3.f181960a, 3);
        this.f269466h = iB;
        this.f269467i = iB;
        Paint paint = new Paint(1);
        this.f269459a = paint;
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint(1);
        this.f269460b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.f269461c = new Path();
        this.f269462d = new Path();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        RectF rectF = this.f269463e;
        float fWidth = rectF.width();
        float fHeight = rectF.height();
        float f16 = rectF.left;
        float f17 = rectF.top;
        float f18 = rectF.right;
        float f19 = rectF.bottom;
        float fMin = Math.min(this.f269464f, Math.min(fWidth, fHeight) * 0.5f);
        int i16 = this.f269467i;
        RectF rectF2 = new RectF(i16 + f16, i16 + f17, f18 - i16, f19 - i16);
        Paint paint = this.f269460b;
        canvas.drawRoundRect(rectF2, fMin, fMin, paint);
        canvas.drawPath(this.f269462d, paint);
        int i17 = this.f269467i;
        int i18 = this.f269465g;
        RectF rectF3 = new RectF(f16 + i17 + i18, f17 + i17 + i18, (f18 - i17) - i18, (f19 - i17) - i18);
        Paint paint2 = this.f269459a;
        canvas.drawRoundRect(rectF3, fMin, fMin, paint2);
        canvas.drawPath(this.f269461c, paint2);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i16) {
        this.f269459a.setAlpha(i16);
        this.f269460b.setAlpha(i16);
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int i16, int i17, int i18, int i19) {
        super.setBounds(i16, i17, i18, i19);
        float f16 = i19;
        this.f269463e.set(i16, i17, i18, f16);
        float f17 = (i16 + i18) / 2.0f;
        Path path = this.f269462d;
        path.moveTo(f17, f16);
        path.lineTo(f17 - this.f269467i, i19 - r7);
        path.lineTo(this.f269467i + f17, i19 - r7);
        path.close();
        Path path2 = this.f269461c;
        path2.moveTo(f17, i19 - this.f269465g);
        path2.lineTo(f17 - this.f269467i, (i19 - r7) - this.f269465g);
        path2.lineTo(f17 + this.f269467i, (i19 - r7) - this.f269465g);
        path2.close();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f269459a.setColorFilter(colorFilter);
        this.f269460b.setColorFilter(colorFilter);
    }
}

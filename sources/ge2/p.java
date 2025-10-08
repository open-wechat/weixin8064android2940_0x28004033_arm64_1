package ge2;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;

/* loaded from: classes3.dex */
public final class p extends View {

    /* renamed from: d, reason: collision with root package name */
    public final int f237765d;

    /* renamed from: e, reason: collision with root package name */
    public final int f237766e;

    /* renamed from: f, reason: collision with root package name */
    public final int f237767f;

    /* renamed from: g, reason: collision with root package name */
    public final Paint f237768g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f237769h;

    /* renamed from: i, reason: collision with root package name */
    public final int f237770i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(Context context, int i16, int i17, int i18) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f237765d = i16;
        this.f237766e = i17;
        this.f237767f = i18;
        Paint paint = new Paint();
        this.f237768g = paint;
        this.f237770i = i18 - i17;
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
    }

    public final int getColor() {
        return this.f237765d;
    }

    public final int getSelectedStokeWidth() {
        return this.f237767f;
    }

    public final int getUnselectedStokeWidth() {
        return this.f237766e;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        Paint paint = this.f237768g;
        paint.setColor(-1);
        boolean z16 = this.f237769h;
        int i16 = this.f237767f;
        int i17 = this.f237765d;
        if (z16) {
            canvas.drawCircle(width, height, width, paint);
            paint.setColor(i17);
            canvas.drawCircle(width, height, width - i16, paint);
        } else {
            canvas.drawCircle(width, height, width - this.f237770i, paint);
            paint.setColor(i17);
            canvas.drawCircle(width, height, width - i16, paint);
        }
        super.onDraw(canvas);
    }

    public final void setHasSelected(boolean z16) {
        if (this.f237769h != z16) {
            this.f237769h = z16;
            invalidate();
        }
    }
}

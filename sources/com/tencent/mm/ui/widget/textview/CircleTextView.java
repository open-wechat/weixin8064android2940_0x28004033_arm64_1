package com.tencent.mm.ui.widget.textview;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import s55.a;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u00a2\u0006\u0004\b\u001b\u0010\u001cJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006J\u000e\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0006J\u0006\u0010\r\u001a\u00020\u0006R*\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e8\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015\u00a8\u0006\u001d"}, d2 = {"Lcom/tencent/mm/ui/widget/textview/CircleTextView;", "Landroid/view/View;", "", "color", "Loh5/f0;", "setTextColor", "", "textSize", "setTextSize", "alpha", "setTextAlpha", "startAngle", "setStartAngle", "getStartAngle", "", "value", "h", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "setText", "(Ljava/lang/String;)V", MimeTypes.BASE_TYPE_TEXT, "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "weui-native-android-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class CircleTextView extends View {

    /* renamed from: d, reason: collision with root package name */
    public final Paint f199112d;

    /* renamed from: e, reason: collision with root package name */
    public final Path f199113e;

    /* renamed from: f, reason: collision with root package name */
    public final float f199114f;

    /* renamed from: g, reason: collision with root package name */
    public float f199115g;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public String text;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CircleTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        Paint paint = new Paint(1);
        paint.setColor(-16777216);
        paint.setTextSize(17.0f);
        paint.setStyle(Paint.Style.FILL);
        this.f199112d = paint;
        this.f199113e = new Path();
        this.f199115g = 270.0f;
        this.text = "";
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f352101c);
            o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            paint.setTextSize(typedArrayObtainStyledAttributes.getDimensionPixelSize(3, 0));
            paint.setColor(typedArrayObtainStyledAttributes.getColor(1, -16777216));
            this.f199114f = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0);
            this.f199115g = typedArrayObtainStyledAttributes.getFloat(4, 270.0f);
            setText(String.valueOf(typedArrayObtainStyledAttributes.getString(0)));
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* renamed from: getStartAngle, reason: from getter */
    public final float getF199115g() {
        return this.f199115g;
    }

    public final String getText() {
        return this.text;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        o.g(canvas, "canvas");
        super.onDraw(canvas);
        Paint paint = this.f199112d;
        float fMeasureText = paint.measureText(this.text);
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        float f16 = this.f199114f - ((fontMetrics.descent - fontMetrics.ascent) / 2.0f);
        Path path = this.f199113e;
        path.reset();
        path.addCircle(getWidth() / 2.0f, getHeight() / 2.0f, f16, Path.Direction.CW);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(0.8f);
        canvas.drawTextOnPath(this.text, path, ((new PathMeasure(path, false).getLength() * this.f199115g) / 360.0f) - (fMeasureText / 2.0f), 0.0f, paint);
    }

    public final void setStartAngle(float f16) {
        this.f199115g = f16;
        invalidate();
    }

    public final void setText(String value) {
        o.g(value, "value");
        this.text = value;
        invalidate();
    }

    public final void setTextAlpha(float f16) {
        this.f199112d.setAlpha((int) (f16 * 255));
        invalidate();
    }

    public final void setTextColor(int i16) {
        this.f199112d.setColor(i16);
        invalidate();
    }

    public final void setTextSize(float f16) {
        this.f199112d.setTextSize(f16);
        invalidate();
    }
}

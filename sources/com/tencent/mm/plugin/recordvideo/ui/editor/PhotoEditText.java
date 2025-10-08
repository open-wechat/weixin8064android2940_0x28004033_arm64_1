package com.tencent.mm.plugin.recordvideo.ui.editor;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.Editable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatEditText;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002\u00a8\u0006\f"}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/ui/editor/PhotoEditText;", "Landroidx/appcompat/widget/AppCompatEditText;", "", "color", "Loh5/f0;", "setTextBackground", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class PhotoEditText extends AppCompatEditText {

    /* renamed from: d, reason: collision with root package name */
    public int f146820d;

    /* renamed from: e, reason: collision with root package name */
    public final float f146821e;

    /* renamed from: f, reason: collision with root package name */
    public final Path f146822f;

    /* renamed from: g, reason: collision with root package name */
    public final Paint f146823g;

    /* renamed from: h, reason: collision with root package name */
    public final RectF f146824h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f146822f = new Path();
        Paint paint = new Paint();
        this.f146823g = paint;
        this.f146824h = new RectF();
        this.f146821e = is4.a.b(context, 12);
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        o.g(canvas, "canvas");
        if (this.f146820d != 0) {
            Editable text = getText();
            if (!(text == null || text.length() == 0)) {
                Paint paint = this.f146823g;
                paint.setColor(this.f146820d);
                float f16 = this.f146821e;
                float f17 = 2 * f16;
                Path path = this.f146822f;
                path.reset();
                if (getLineCount() != 0) {
                    float lineBottom = getLayout().getLineBottom(getLineCount() - 1) + getPaddingTop() + getPaddingBottom();
                    int lineCount = getLineCount();
                    RectF rectF = this.f146824h;
                    if (lineCount == 1) {
                        rectF.set(0.0f, 0.0f, getLayout().getLineWidth(0) + getPaddingLeft() + getPaddingRight(), lineBottom);
                        path.addRoundRect(rectF, f16, f16, Path.Direction.CW);
                    } else {
                        float measuredWidth = getMeasuredWidth();
                        float lineWidth = getLayout().getLineWidth(getLineCount() - 1);
                        float f18 = measuredWidth - f17;
                        if (lineWidth >= (f18 - getPaddingLeft()) - getPaddingRight()) {
                            rectF.set(0.0f, 0.0f, measuredWidth, lineBottom);
                            path.addRoundRect(rectF, f16, f16, Path.Direction.CW);
                        } else {
                            float lineTop = getLayout().getLineTop(getLineCount() - 1) + getPaddingTop() + getPaddingBottom();
                            float paddingRight = lineWidth + getPaddingRight() + getPaddingLeft();
                            path.moveTo(0.0f, f16);
                            rectF.set(0.0f, 0.0f, f17, f17);
                            path.arcTo(rectF, 180.0f, 90.0f);
                            path.lineTo(f18, 0.0f);
                            rectF.set(f18, 0.0f, measuredWidth, f17);
                            path.arcTo(rectF, 270.0f, 90.0f);
                            path.lineTo(measuredWidth, lineTop - f16);
                            rectF.set(f18, lineTop - f17, measuredWidth, lineTop);
                            path.arcTo(rectF, 0.0f, 90.0f);
                            path.lineTo(paddingRight + f16, lineTop);
                            rectF.set(paddingRight, lineTop, paddingRight + f17, lineTop + f17);
                            path.arcTo(rectF, 270.0f, -90.0f);
                            path.lineTo(paddingRight, lineBottom - f16);
                            float f19 = lineBottom - f17;
                            rectF.set(paddingRight - f17, f19, paddingRight, lineBottom);
                            path.arcTo(rectF, 0.0f, 90.0f);
                            path.lineTo(f16, lineBottom);
                            rectF.set(0.0f, f19, f17, lineBottom);
                            path.arcTo(rectF, 90.0f, 90.0f);
                            path.lineTo(0.0f, f16);
                        }
                    }
                    path.close();
                    canvas.drawPath(path, paint);
                }
            }
        }
        super.onDraw(canvas);
    }

    public final void setTextBackground(int i16) {
        this.f146820d = i16;
        invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PhotoEditText(Context context) {
        this(context, null);
        o.g(context, "context");
    }
}

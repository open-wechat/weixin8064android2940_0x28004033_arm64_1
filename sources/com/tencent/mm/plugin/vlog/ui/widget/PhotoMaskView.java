package com.tencent.mm.plugin.vlog.ui.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0004\b\u000b\u0010\fB%\b\u0016\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000e\u001a\u00020\r\u00a2\u0006\u0004\b\u000b\u0010\u000fJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0006\u00a8\u0006\u0010"}, d2 = {"Lcom/tencent/mm/plugin/vlog/ui/widget/PhotoMaskView;", "Landroid/view/View;", "Landroid/graphics/RectF;", "rect", "Loh5/f0;", "setVisibleRect", "Landroid/graphics/Rect;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-vlog_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class PhotoMaskView extends View {

    /* renamed from: d, reason: collision with root package name */
    public final RectF f166072d;

    /* renamed from: e, reason: collision with root package name */
    public final Paint f166073e;

    public PhotoMaskView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f166072d = new RectF();
        Paint paint = new Paint();
        this.f166073e = paint;
        paint.setColor(-16777216);
        paint.setStyle(Paint.Style.FILL);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        o.g(canvas, "canvas");
        super.onDraw(canvas);
        RectF rectF = this.f166072d;
        if (rectF.isEmpty()) {
            return;
        }
        float width = getWidth();
        float f16 = rectF.top;
        Paint paint = this.f166073e;
        canvas.drawRect(0.0f, 0.0f, width, f16, paint);
        canvas.drawRect(0.0f, rectF.bottom, getWidth(), getHeight(), paint);
    }

    public final void setVisibleRect(RectF rect) {
        o.g(rect, "rect");
        this.f166072d.set(rect);
        invalidate();
    }

    public final void setVisibleRect(Rect rect) {
        o.g(rect, "rect");
        this.f166072d.set(rect);
        invalidate();
    }

    public PhotoMaskView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f166072d = new RectF();
        Paint paint = new Paint();
        this.f166073e = paint;
        paint.setColor(-16777216);
        paint.setStyle(Paint.Style.FILL);
    }
}

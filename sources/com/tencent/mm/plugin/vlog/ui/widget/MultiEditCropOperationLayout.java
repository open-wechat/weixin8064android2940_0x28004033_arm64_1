package com.tencent.mm.plugin.vlog.ui.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.tencent.mm.plugin.recordvideo.ui.WxCropOperationLayout;
import is4.a;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0004\b\f\u0010\rB#\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u00a2\u0006\u0004\b\f\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00028\u0006\u00a2\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0011"}, d2 = {"Lcom/tencent/mm/plugin/vlog/ui/widget/MultiEditCropOperationLayout;", "Lcom/tencent/mm/plugin/recordvideo/ui/WxCropOperationLayout;", "Landroid/graphics/RectF;", "x0", "Landroid/graphics/RectF;", "getMaxVisibilityRect", "()Landroid/graphics/RectF;", "maxVisibilityRect", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-vlog_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class MultiEditCropOperationLayout extends WxCropOperationLayout {

    /* renamed from: l1, reason: collision with root package name */
    public boolean f166060l1;

    /* renamed from: p0, reason: collision with root package name */
    public final Paint f166061p0;

    /* renamed from: p1, reason: collision with root package name */
    public boolean f166062p1;

    /* renamed from: x0, reason: collision with root package name and from kotlin metadata */
    public final RectF maxVisibilityRect;

    /* renamed from: y0, reason: collision with root package name */
    public boolean f166064y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiEditCropOperationLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        Paint paint = new Paint();
        this.f166061p0 = paint;
        this.maxVisibilityRect = new RectF();
        paint.setColor(-1);
        paint.setAntiAlias(true);
        paint.setStrokeWidth(a.b(getContext(), 2));
        paint.setStyle(Paint.Style.STROKE);
        getGridLinePaint().setColor(Color.parseColor("#4DFFFFFF"));
        getGridLinePaint().setAntiAlias(true);
        getGridLinePaint().setStrokeWidth(a.b(getContext(), 1));
        getGridLinePaint().setStyle(Paint.Style.STROKE);
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.WxCropOperationLayout
    public void a(Canvas canvas) {
        o.g(canvas, "canvas");
        if (!this.f166060l1) {
            super.a(canvas);
        } else if (getStyle() == cj3.o.f24218e || getStyle() == cj3.o.f24220g) {
            if (getShowGridLine()) {
                canvas.drawPath(getGridLinePath(), getGridLinePaint());
            }
            canvas.drawRect(getBoxRect(), this.f166061p0);
        }
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.WxCropOperationLayout
    public void c(int i16, long j16) throws Resources.NotFoundException {
        if (this.f166060l1) {
            return;
        }
        super.c(i16, j16);
    }

    public final RectF getMaxVisibilityRect() {
        return this.maxVisibilityRect;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.WxCropOperationLayout, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent event) {
        o.g(event, "event");
        if (!this.f166060l1) {
            return super.onDown(event);
        }
        if (getStyle() == cj3.o.f24218e) {
            this.f166064y0 = false;
            if (getVisibilityRect().contains(event.getX(), event.getY())) {
                this.f166064y0 = true;
            }
        }
        return true;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.WxCropOperationLayout, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent e26, float f16, float f17) {
        o.g(e26, "e2");
        if (!this.f166060l1) {
            return super.onScroll(motionEvent, e26, f16, f17);
        }
        Objects.toString(motionEvent);
        if (this.f166064y0) {
            getVisibilityRect().offset(-f16, -f17);
            float f18 = getVisibilityRect().top;
            RectF rectF = this.maxVisibilityRect;
            if (f18 < rectF.top) {
                getVisibilityRect().offset(0.0f, rectF.top - getVisibilityRect().top);
            }
            if (getVisibilityRect().bottom > rectF.bottom) {
                getVisibilityRect().offset(0.0f, rectF.bottom - getVisibilityRect().bottom);
            }
            if (getVisibilityRect().left < rectF.left) {
                getVisibilityRect().offset(rectF.left - getVisibilityRect().left, 0.0f);
            }
            if (getVisibilityRect().right > rectF.right) {
                getVisibilityRect().offset(rectF.right - getVisibilityRect().right, 0.0f);
            }
        }
        postInvalidate();
        return this.f166064y0;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.WxCropOperationLayout, android.view.View
    public boolean onTouchEvent(MotionEvent event) throws Resources.NotFoundException {
        o.g(event, "event");
        if (!this.f166060l1) {
            return super.onTouchEvent(event);
        }
        super.onTouchEvent(event);
        boolean z16 = this.f166064y0 | this.isBelongTopBlock | this.isBelongBottomBlock;
        if (event.getAction() == 1 || event.getAction() == 3) {
            this.f166064y0 = false;
            setBelongTopBlock(false);
            setBelongBottomBlock(false);
        }
        if (getStyle() != cj3.o.f24218e) {
            return false;
        }
        if (this.f166062p1) {
            return z16;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiEditCropOperationLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        Paint paint = new Paint();
        this.f166061p0 = paint;
        this.maxVisibilityRect = new RectF();
        paint.setColor(-1);
        paint.setAntiAlias(true);
        paint.setStrokeWidth(a.b(getContext(), 2));
        paint.setStyle(Paint.Style.STROKE);
        getGridLinePaint().setColor(Color.parseColor("#4DFFFFFF"));
        getGridLinePaint().setAntiAlias(true);
        getGridLinePaint().setStrokeWidth(a.b(getContext(), 1));
        getGridLinePaint().setStyle(Paint.Style.STROKE);
    }
}

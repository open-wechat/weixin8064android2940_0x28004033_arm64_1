package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.util.AttributeSet;
import android.view.View;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u00a2\u0006\u0004\b\u001c\u0010\u001dB!\b\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u00a2\u0006\u0004\b\u001c\u0010 R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\n\u0010\u0004\u001a\u0004\b\u000b\u0010\u0006\"\u0004\b\f\u0010\bR$\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006\"\u0004\b\u0010\u0010\bR\u0017\u0010\u0017\u001a\u00020\u00128\u0006\u00a2\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\u00a8\u0006!"}, d2 = {"Lcom/tencent/mm/plugin/finder/convert/PathView;", "Landroid/view/View;", "Landroid/graphics/Point;", "d", "Landroid/graphics/Point;", "getStartPoint", "()Landroid/graphics/Point;", "setStartPoint", "(Landroid/graphics/Point;)V", "startPoint", "e", "getMiddlePoint", "setMiddlePoint", "middlePoint", "f", "getEndPoint", "setEndPoint", "endPoint", "Landroid/graphics/Paint;", "g", "Landroid/graphics/Paint;", "getPaint", "()Landroid/graphics/Paint;", "paint", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class PathView extends View {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public Point startPoint;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public Point middlePoint;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public Point endPoint;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public final Paint paint;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PathView(Context context, AttributeSet attrs) {
        super(context, attrs);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(attrs, "attrs");
        Paint paint = new Paint();
        paint.setColor(-65536);
        paint.setStrokeWidth(3.0f);
        paint.setStyle(Paint.Style.STROKE);
        this.paint = paint;
    }

    public final Point getEndPoint() {
        return this.endPoint;
    }

    public final Point getMiddlePoint() {
        return this.middlePoint;
    }

    public final Paint getPaint() {
        return this.paint;
    }

    public final Point getStartPoint() {
        return this.startPoint;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        super.onDraw(canvas);
        if (this.startPoint == null || this.middlePoint == null || this.endPoint == null) {
            return;
        }
        Path path = new Path();
        Point point = this.startPoint;
        kotlin.jvm.internal.o.d(point);
        float f16 = point.x;
        kotlin.jvm.internal.o.d(this.startPoint);
        path.moveTo(f16, r2.y);
        Point point2 = this.middlePoint;
        kotlin.jvm.internal.o.d(point2);
        float f17 = point2.x;
        Point point3 = this.middlePoint;
        kotlin.jvm.internal.o.d(point3);
        float f18 = point3.y;
        Point point4 = this.endPoint;
        kotlin.jvm.internal.o.d(point4);
        float f19 = point4.x;
        kotlin.jvm.internal.o.d(this.endPoint);
        path.quadTo(f17, f18, f19, r4.y);
        canvas.drawPath(path, this.paint);
    }

    public final void setEndPoint(Point point) {
        this.endPoint = point;
    }

    public final void setMiddlePoint(Point point) {
        this.middlePoint = point;
    }

    public final void setStartPoint(Point point) {
        this.startPoint = point;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PathView(Context context, AttributeSet attrs, int i16) {
        super(context, attrs, i16);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(attrs, "attrs");
        Paint paint = new Paint();
        paint.setColor(-65536);
        paint.setStrokeWidth(3.0f);
        paint.setStyle(Paint.Style.STROKE);
        this.paint = paint;
    }
}

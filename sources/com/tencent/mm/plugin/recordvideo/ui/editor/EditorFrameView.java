package com.tencent.mm.plugin.recordvideo.ui.editor;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.mm.R;
import hj3.p0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u00a2\u0006\u0004\b\r\u0010\u000eB!\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u00a2\u0006\u0004\b\r\u0010\u0010J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006\u00a8\u0006\u0011"}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/ui/editor/EditorFrameView;", "Landroid/view/View;", "", "maskColor", "Loh5/f0;", "setMaskColor", "Lhj3/p0;", "position", "setPosition", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class EditorFrameView extends View {

    /* renamed from: d, reason: collision with root package name */
    public int f146744d;

    /* renamed from: e, reason: collision with root package name */
    public final int f146745e;

    /* renamed from: f, reason: collision with root package name */
    public p0 f146746f;

    /* renamed from: g, reason: collision with root package name */
    public final Paint f146747g;

    /* renamed from: h, reason: collision with root package name */
    public final Path f146748h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditorFrameView(Context context) {
        super(context);
        o.g(context, "context");
        this.f146744d = -1;
        this.f146745e = -1;
        this.f146746f = p0.f262222d;
        this.f146747g = new Paint();
        this.f146748h = new Path();
        a();
    }

    public final void a() {
        this.f146744d = getContext().getResources().getColor(R.color.a7i);
        int iB = is4.a.b(getContext(), 1);
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = this.f146747g;
        paint.setStyle(style);
        paint.setAntiAlias(true);
        float f16 = iB;
        paint.setStrokeWidth(2.0f * f16);
        paint.setColor(this.f146745e);
        float f17 = f16 * 4.0f;
        paint.setPathEffect(new DashPathEffect(new float[]{f17, f17}, 0.0f));
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        o.g(canvas, "canvas");
        super.onDraw(canvas);
        canvas.save();
        canvas.drawColor(this.f146744d);
        int iOrdinal = this.f146746f.ordinal();
        Paint paint = this.f146747g;
        Path path = this.f146748h;
        if (iOrdinal == 0) {
            path.moveTo(getWidth(), 0.0f);
            path.lineTo(getWidth(), getHeight());
            canvas.drawPath(path, paint);
        } else if (iOrdinal == 1) {
            path.moveTo(0.0f, getHeight());
            path.lineTo(getWidth(), getHeight());
            canvas.drawPath(path, paint);
        } else if (iOrdinal == 2) {
            path.moveTo(0.0f, 0.0f);
            path.lineTo(0.0f, getHeight());
            canvas.drawPath(path, paint);
        } else if (iOrdinal == 3) {
            path.moveTo(0.0f, 0.0f);
            path.lineTo(getWidth(), 0.0f);
            canvas.drawPath(path, paint);
        }
        canvas.restore();
    }

    public final void setMaskColor(int i16) {
        this.f146744d = i16;
    }

    public final void setPosition(p0 position) {
        o.g(position, "position");
        this.f146746f = position;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditorFrameView(Context context, AttributeSet attrs) {
        super(context, attrs);
        o.g(context, "context");
        o.g(attrs, "attrs");
        this.f146744d = -1;
        this.f146745e = -1;
        this.f146746f = p0.f262222d;
        this.f146747g = new Paint();
        this.f146748h = new Path();
        a();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditorFrameView(Context context, AttributeSet attrs, int i16) {
        super(context, attrs, i16);
        o.g(context, "context");
        o.g(attrs, "attrs");
        this.f146744d = -1;
        this.f146745e = -1;
        this.f146746f = p0.f262222d;
        this.f146747g = new Paint();
        this.f146748h = new Path();
        a();
    }
}

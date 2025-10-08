package com.tencent.mm.plugin.vlog.ui.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import is4.a;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007B%\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\u0006\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/vlog/ui/widget/FinderPreviewView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-vlog_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderPreviewView extends View {

    /* renamed from: d, reason: collision with root package name */
    public final Paint f166057d;

    /* renamed from: e, reason: collision with root package name */
    public final Paint f166058e;

    public FinderPreviewView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint();
        this.f166057d = paint;
        Paint paint2 = new Paint();
        this.f166058e = paint2;
        paint.setColor(-1);
        paint.setAntiAlias(true);
        paint.setStrokeWidth(a.b(getContext(), 2));
        paint.setStyle(Paint.Style.STROKE);
        paint2.setColor(Color.parseColor("#4DFFFFFF"));
        paint2.setAntiAlias(true);
        paint2.setStrokeWidth(a.b(getContext(), 1));
        paint2.setStyle(Paint.Style.STROKE);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        o.g(canvas, "canvas");
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.f166057d);
        for (int i16 = 1; i16 < 3; i16++) {
            float f16 = i16;
            float f17 = 3;
            float height = (getHeight() * f16) / f17;
            float width = (getWidth() * f16) / f17;
            canvas.drawLine(0.0f, height, getWidth(), height, this.f166058e);
            canvas.drawLine(width, 0.0f, width, getHeight(), this.f166058e);
        }
    }

    public FinderPreviewView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        Paint paint = new Paint();
        this.f166057d = paint;
        Paint paint2 = new Paint();
        this.f166058e = paint2;
        paint.setColor(-1);
        paint.setAntiAlias(true);
        paint.setStrokeWidth(a.b(getContext(), 2));
        paint.setStyle(Paint.Style.STROKE);
        paint2.setColor(Color.parseColor("#4DFFFFFF"));
        paint2.setAntiAlias(true);
        paint2.setStrokeWidth(a.b(getContext(), 1));
        paint2.setStyle(Paint.Style.STROKE);
    }
}

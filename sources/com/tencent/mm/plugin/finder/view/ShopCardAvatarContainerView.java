package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\b\b\u0010\t\u00a8\u0006\n"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/ShopCardAvatarContainerView;", "Landroidx/appcompat/widget/AppCompatImageView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "finder-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class ShopCardAvatarContainerView extends AppCompatImageView {

    /* renamed from: f, reason: collision with root package name */
    public final float f123744f;

    /* renamed from: g, reason: collision with root package name */
    public final Paint f123745g;

    /* renamed from: h, reason: collision with root package name */
    public final Path f123746h;

    /* renamed from: i, reason: collision with root package name */
    public final RectF f123747i;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ShopCardAvatarContainerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        kotlin.jvm.internal.o.g(context, "context");
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        super.onDraw(canvas);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int i16 = measuredWidth > measuredHeight ? measuredHeight : measuredWidth;
        float f16 = 2;
        float f17 = this.f123744f;
        float f18 = (i16 / 2.0f) - (f17 / f16);
        RectF rectF = this.f123747i;
        float f19 = measuredWidth;
        float f26 = measuredHeight;
        rectF.set(f17 / f16, f17 / f16, f19 - (f17 / f16), f26 - (f17 / f16));
        canvas.drawRoundRect(rectF, f18, f18, this.f123745g);
        Path path = this.f123746h;
        path.addCircle(f19 / 2.0f, f26 / 2.0f, f18, Path.Direction.CW);
        canvas.clipPath(path);
        super.onDraw(canvas);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (measuredWidth > measuredHeight) {
            measuredWidth = measuredHeight;
        }
        setMeasuredDimension(measuredWidth, measuredWidth);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShopCardAvatarContainerView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        this.f123744f = 0.5f;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-5592406);
        paint.setStrokeWidth(0.5f);
        this.f123745g = paint;
        this.f123746h = new Path();
        this.f123747i = new RectF();
    }
}

package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.tencent.mm.R;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\b\b\u0010\t\u00a8\u0006\n"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/AppMsgShopCardImageView;", "Landroidx/appcompat/widget/AppCompatImageView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "finder-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class AppMsgShopCardImageView extends AppCompatImageView {

    /* renamed from: f, reason: collision with root package name */
    public final float f123037f;

    /* renamed from: g, reason: collision with root package name */
    public final float f123038g;

    /* renamed from: h, reason: collision with root package name */
    public final Path f123039h;

    /* renamed from: i, reason: collision with root package name */
    public final Paint f123040i;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AppMsgShopCardImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        kotlin.jvm.internal.o.g(context, "context");
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        float width = getWidth();
        float height = getHeight();
        Path path = this.f123039h;
        path.reset();
        float f16 = this.f123037f;
        path.moveTo(0.0f, f16);
        path.quadTo(0.0f, 0.0f, f16, 0.0f);
        path.lineTo(width - f16, 0.0f);
        path.quadTo(width, 0.0f, width, f16);
        path.lineTo(width, height);
        path.lineTo(0.0f, height);
        path.close();
        canvas.clipPath(path);
        super.onDraw(canvas);
        canvas.drawRect(0.0f, 0.0f, width, height, this.f123040i);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i16, int i17) {
        int mode = View.MeasureSpec.getMode(i16);
        int mode2 = View.MeasureSpec.getMode(i17);
        int size = View.MeasureSpec.getSize(i16);
        int size2 = View.MeasureSpec.getSize(i17);
        float f16 = this.f123038g;
        if (mode == 1073741824) {
            int i18 = (int) (size * f16);
            if (mode2 != Integer.MIN_VALUE || i18 <= size2) {
                size2 = i18;
            }
        } else {
            size = (int) getResources().getDimension(R.dimen.f36466bo);
            size2 = (int) (size * f16);
        }
        setMeasuredDimension(size, size2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppMsgShopCardImageView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        this.f123037f = getResources().getDimension(R.dimen.f36462bl);
        this.f123038g = 0.32f;
        this.f123039h = new Path();
        Paint paint = new Paint();
        paint.setColor(Color.parseColor("#08000000"));
        paint.setStyle(Paint.Style.FILL);
        this.f123040i = paint;
    }
}

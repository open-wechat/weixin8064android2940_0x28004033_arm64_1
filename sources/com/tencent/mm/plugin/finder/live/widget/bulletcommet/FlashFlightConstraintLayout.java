package com.tencent.mm.plugin.finder.live.widget.bulletcommet;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.sdk.platformtools.m2;
import he2.d1;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import md2.j4;
import oh5.g;
import oh5.n;
import org.chromium.base.BaseSwitches;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u00a2\u0006\u0004\b\u000e\u0010\u000fB!\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u00a2\u0006\u0004\b\u000e\u0010\u0012R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b\u00a8\u0006\u0013"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/widget/bulletcommet/FlashFlightConstraintLayout;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/graphics/RectF;", BaseSwitches.V, "Landroid/graphics/RectF;", "getRectF", "()Landroid/graphics/RectF;", "setRectF", "(Landroid/graphics/RectF;)V", "rectF", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FlashFlightConstraintLayout extends ConstraintLayout {

    /* renamed from: v */
    public RectF rectF;

    /* renamed from: w */
    public d1 f111362w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlashFlightConstraintLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        o.g(context, "context");
        o.g(attrs, "attrs");
        this.rectF = new RectF(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) throws NumberFormatException {
        o.g(canvas, "canvas");
        d1 d1Var = this.f111362w;
        if (d1Var != null) {
            RectF rectF = this.rectF;
            o.g(rectF, "rectF");
            if (d1Var.f260780e) {
                Bitmap bitmap = d1Var.f260781f;
                if (bitmap != null) {
                    canvas.save();
                    g gVar = d1Var.f260784i;
                    ((Path) ((n) gVar).getValue()).reset();
                    float f16 = d1Var.f260782g / 2.0f;
                    Path path = (Path) ((n) gVar).getValue();
                    float f17 = rectF.left - f16;
                    float f18 = rectF.top - f16;
                    float f19 = rectF.right + f16;
                    float f26 = rectF.bottom + f16;
                    float f27 = d1Var.f260786k;
                    path.addRoundRect(f17, f18, f19, f26, f27, f27, Path.Direction.CW);
                    canvas.clipPath((Path) ((n) gVar).getValue());
                    g gVar2 = d1Var.f260785j;
                    ((Matrix) ((n) gVar2).getValue()).reset();
                    float f28 = d1Var.f260783h;
                    View view = d1Var.f260776a;
                    float width = ((-bitmap.getWidth()) / 2.0f) + (f28 * view.getWidth());
                    float height = ((-bitmap.getHeight()) / 2.0f) + (d1Var.f260783h * view.getHeight());
                    ((Matrix) ((n) gVar2).getValue()).postRotate(36.0f, bitmap.getWidth() / 2.0f, bitmap.getHeight() / 2.0f);
                    ((Matrix) ((n) gVar2).getValue()).postTranslate(width, height);
                    Paint paint = new Paint();
                    paint.setAntiAlias(true);
                    paint.setDither(true);
                    canvas.drawBitmap(bitmap, (Matrix) ((n) gVar2).getValue(), paint);
                    canvas.restore();
                }
            } else if (j4.f304079a.E()) {
                m2.j(d1Var.f260777b, "onDraw END!", null);
            }
        }
        super.dispatchDraw(canvas);
    }

    public final RectF getRectF() {
        return this.rectF;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d1 d1Var = this.f111362w;
        if (d1Var != null) {
            d1Var.b(2);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        super.onSizeChanged(i16, i17, i18, i19);
        this.rectF = new RectF(0.0f, 0.0f, i16, i17);
        m2.j("FlashFlightConstraintLayout", "onSizeChanged new:" + i16 + ',' + i17 + ",old:" + i18 + ',' + i19, null);
    }

    public final void setRectF(RectF rectF) {
        o.g(rectF, "<set-?>");
        this.rectF = rectF;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlashFlightConstraintLayout(Context context, AttributeSet attrs, int i16) {
        super(context, attrs, i16);
        o.g(context, "context");
        o.g(attrs, "attrs");
        this.rectF = new RectF(0.0f, 0.0f, getWidth(), getHeight());
    }
}

package com.tencent.mm.plugin.finder.live.widget.bulletcommet;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.tencent.mm.sdk.platformtools.m2;
import he2.e1;
import he2.i1;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import md2.j4;
import nt0.kc;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u00a2\u0006\u0004\b\u000e\u0010\u000fB!\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u00a2\u0006\u0004\b\u000e\u0010\u0012R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b\u00a8\u0006\u0013"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/widget/bulletcommet/LightStartFrameLayout;", "Landroid/widget/FrameLayout;", "Landroid/graphics/RectF;", "d", "Landroid/graphics/RectF;", "getRectF", "()Landroid/graphics/RectF;", "setRectF", "(Landroid/graphics/RectF;)V", "rectF", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class LightStartFrameLayout extends FrameLayout {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public RectF rectF;

    /* renamed from: e, reason: collision with root package name */
    public i1 f111364e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LightStartFrameLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        o.g(context, "context");
        o.g(attrs, "attrs");
        this.rectF = new RectF(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        o.g(canvas, "canvas");
        i1 i1Var = this.f111364e;
        if (i1Var != null) {
            RectF rectF = this.rectF;
            o.g(rectF, "rectF");
            if (i1Var.f260823c) {
                long jC = kc.c();
                long j16 = i1Var.f260826f;
                long j17 = j16 != 0 ? jC - j16 : 0L;
                i1Var.f260826f = jC;
                i1Var.f260825e += j17;
                Bitmap bitmap = i1Var.f260824d;
                if (bitmap != null) {
                    canvas.save();
                    float f16 = rectF.right - rectF.left;
                    int height = bitmap.getHeight() / 2;
                    float f17 = f16 / 2;
                    float width = bitmap.getWidth() / 2;
                    float f18 = 22;
                    float f19 = height;
                    i1Var.a(canvas, (rectF.left + f17) - width, (rectF.top + f18) - f19, 1.2f, 0.0f);
                    i1Var.a(canvas, ((rectF.left + f17) + 20) - width, (rectF.top + f18) - f19, 1.2f, 266.0f);
                    float f26 = 10;
                    float f27 = 8;
                    i1Var.a(canvas, ((rectF.left + f17) + 80) - width, ((rectF.bottom - f26) - f19) - f27, 1.2f, 532.0f);
                    i1Var.a(canvas, ((rectF.left + f17) + 100) - width, ((rectF.bottom - f26) - f19) - f27, 1.2f, 798.0f);
                    i1Var.a(canvas, (rectF.right - 14) - width, ((rectF.bottom - f26) - f19) - 12, 1.2f, 1064.0f);
                    canvas.restore();
                }
                i1Var.f260821a.postDelayed(new e1(i1Var), 100L);
            } else if (j4.f304079a.E()) {
                m2.j(i1Var.f260822b, "onDraw END!", null);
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
        i1 i1Var = this.f111364e;
        if (i1Var != null) {
            i1Var.b(2);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        super.onSizeChanged(i16, i17, i18, i19);
        this.rectF = new RectF(0.0f, 0.0f, i16, i17);
        m2.j("LightStartFrameLayout", "onSizeChanged new:" + i16 + ',' + i17 + ",old:" + i18 + ',' + i19, null);
    }

    public final void setRectF(RectF rectF) {
        o.g(rectF, "<set-?>");
        this.rectF = rectF;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LightStartFrameLayout(Context context, AttributeSet attrs, int i16) {
        super(context, attrs, i16);
        o.g(context, "context");
        o.g(attrs, "attrs");
        this.rectF = new RectF(0.0f, 0.0f, getWidth(), getHeight());
    }
}

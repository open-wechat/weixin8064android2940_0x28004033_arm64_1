package com.tencent.mm.plugin.finder.view.indictor;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.mm.R;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oa.b;
import s65.n1;
import s65.o1;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0007\u00a2\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\n\u001a\u00020\u0007H\u0016J\u0010\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0007H\u0016J\b\u0010\r\u001a\u00020\u0007H\u0016J\b\u0010\u000e\u001a\u00020\u0001H\u0016J\u0010\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J\n\u0010\u0012\u001a\u0004\u0018\u00010\u000fH\u0016\u00a8\u0006\u001a"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/indictor/FinderPageIndicatorView;", "Landroid/view/View;", "Ls65/o1;", "", "isShow", "Loh5/f0;", "setShowOnlyOneIndicator", "", "count", "setCount", "getCount", b.INDEX, "setCurrentIndex", "getCurrentIndex", "getView", "Ls65/n1;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnSelectedPageListener", "getOnSelectedPageListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderPageIndicatorView extends View implements o1 {

    /* renamed from: d, reason: collision with root package name */
    public final Paint f124398d;

    /* renamed from: e, reason: collision with root package name */
    public final Paint f124399e;

    /* renamed from: f, reason: collision with root package name */
    public int f124400f;

    /* renamed from: g, reason: collision with root package name */
    public int f124401g;

    /* renamed from: h, reason: collision with root package name */
    public float f124402h;

    /* renamed from: i, reason: collision with root package name */
    public final float f124403i;

    /* renamed from: m, reason: collision with root package name */
    public final float f124404m;

    /* renamed from: n, reason: collision with root package name */
    public ValueAnimator f124405n;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FinderPageIndicatorView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    @Override // s65.o1
    /* renamed from: getCount, reason: from getter */
    public int getF124400f() {
        return this.f124400f;
    }

    /* renamed from: getCurrentIndex, reason: from getter */
    public int getF124401g() {
        return this.f124401g;
    }

    public n1 getOnSelectedPageListener() {
        return null;
    }

    @Override // s65.o1
    public View getView() {
        return this;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.f124405n;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        boolean z16;
        o.g(canvas, "canvas");
        super.onDraw(canvas);
        if (this.f124400f == 0) {
            return;
        }
        float f16 = 2;
        int i16 = this.f124400f;
        float f17 = this.f124404m;
        float width = ((getWidth() - (0.0f * f16)) - ((i16 - 1) * f17)) / i16;
        float height = getHeight() / 2.0f;
        int i17 = this.f124400f;
        int i18 = 0;
        float f18 = 0.0f;
        while (i18 < i17) {
            float f19 = f18 + width;
            float f26 = height / f16;
            float f27 = height - f26;
            float f28 = height + f26;
            float f29 = this.f124403i;
            int i19 = i18;
            canvas.drawRoundRect(f18, f27, f19, f28, f29, f29, this.f124398d);
            int i26 = this.f124401g;
            Paint paint = this.f124399e;
            if (i19 == i26) {
                float f36 = this.f124402h;
                z16 = false;
                if (f36 > 0.0f) {
                    float f37 = this.f124403i;
                    canvas.drawRoundRect(f18, f27, f18 + (f36 * width), f28, f37, f37, paint);
                }
                f18 += width + f17;
                i18 = i19 + 1;
            } else {
                z16 = false;
            }
            if (i19 < i26) {
                float f38 = this.f124403i;
                canvas.drawRoundRect(f18, f27, f19, f28, f38, f38, paint);
            }
            f18 += width + f17;
            i18 = i19 + 1;
        }
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        if (this.f124400f == 0) {
            setMeasuredDimension(0, 0);
        } else {
            setMeasuredDimension(View.MeasureSpec.getSize(i16), View.MeasureSpec.getSize(i17));
        }
    }

    @Override // s65.o1
    public void setCount(int i16) {
        this.f124400f = i16;
    }

    @Override // s65.o1
    public void setCurrentIndex(int i16) {
        if (this.f124401g != i16) {
            this.f124401g = i16;
            this.f124402h = 0.0f;
            invalidate();
        }
    }

    @Override // s65.o1
    public void setOnSelectedPageListener(n1 listener) {
        o.g(listener, "listener");
    }

    @Override // s65.o1
    public void setShowOnlyOneIndicator(boolean z16) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderPageIndicatorView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        Paint paint = new Paint(1);
        paint.setColor(context.getResources().getColor(R.color.BW_100_Alpha_0_1));
        paint.setStyle(Paint.Style.FILL);
        this.f124398d = paint;
        Paint paint2 = new Paint(1);
        paint2.setColor(context.getResources().getColor(R.color.BW_100_Alpha_0_3));
        paint2.setStyle(Paint.Style.FILL);
        this.f124399e = paint2;
        this.f124403i = context.getResources().getDimension(R.dimen.f36511cs);
        this.f124404m = context.getResources().getDimension(R.dimen.f36550dv);
    }
}

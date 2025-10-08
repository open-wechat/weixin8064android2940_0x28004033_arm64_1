package com.tencent.mm.plugin.finder.live.util;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.mm.R;
import java.util.Iterator;
import ji5.p;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ph5.x0;
import u3.f;
import u3.j;
import v52.j5;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0004\u00a2\u0006\u0004\b\u0010\u0010\u0011J\u0006\u0010\u0003\u001a\u00020\u0002R$\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048\u0002@BX\u0082\u000e\u00a2\u0006\f\n\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t\u00a8\u0006\u0012"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/util/CommonCircleIndicator;", "Landroid/view/View;", "", "getIndicatorHeight", "", "value", "m", "I", "setSelected", "(I)V", "selected", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class CommonCircleIndicator extends View {

    /* renamed from: d, reason: collision with root package name */
    public int f109370d;

    /* renamed from: e, reason: collision with root package name */
    public final Paint f109371e;

    /* renamed from: f, reason: collision with root package name */
    public final int f109372f;

    /* renamed from: g, reason: collision with root package name */
    public final int f109373g;

    /* renamed from: h, reason: collision with root package name */
    public final float f109374h;

    /* renamed from: i, reason: collision with root package name */
    public final float f109375i;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public int selected;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CommonCircleIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    private final void setSelected(int i16) {
        this.selected = Math.min(this.f109370d - 1, i16);
        invalidate();
    }

    public final void a(int i16) {
        int i17 = this.f109370d;
        if (i16 >= i17) {
            i16 = i17 - 1;
        }
        setSelected(i16);
        invalidate();
    }

    /* renamed from: getIndicatorHeight, reason: from getter */
    public final float getF109374h() {
        return this.f109374h;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        o.g(canvas, "canvas");
        super.onDraw(canvas);
        Iterator it = p.l(0, this.f109370d).iterator();
        while (it.hasNext()) {
            int iB = ((x0) it).b();
            int i16 = this.selected;
            Paint paint = this.f109371e;
            if (iB == i16) {
                paint.setColor(this.f109372f);
            } else {
                paint.setColor(this.f109373g);
            }
            float f16 = this.f109375i;
            float f17 = this.f109374h;
            canvas.drawCircle((iB * (f16 + f17)) + (f17 / 2.0f), f17 / 2.0f, f17 / 2.0f, paint);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        int i18;
        int i19 = this.f109370d;
        float f16 = this.f109374h;
        if (i19 > 0) {
            i18 = (int) ((i19 * f16) + (this.f109375i * (i19 - 1)));
        } else {
            i18 = 0;
        }
        setMeasuredDimension(i18, (int) f16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonCircleIndicator(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f109371e = new Paint(1);
        Object obj = j.f369215a;
        this.f109372f = f.a(context, R.color.BW_100_Alpha_0_6);
        this.f109373g = f.a(context, R.color.BW_100_Alpha_0_3);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j5.f378524a, i16, 0);
            o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            this.f109372f = typedArrayObtainStyledAttributes.getColor(3, getResources().getColor(R.color.aaw));
            this.f109373g = typedArrayObtainStyledAttributes.getColor(2, getResources().getColor(R.color.BW_100_Alpha_0_3));
            this.f109374h = typedArrayObtainStyledAttributes.getDimension(1, 12.0f);
            this.f109375i = typedArrayObtainStyledAttributes.getDimension(0, 16.0f);
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}

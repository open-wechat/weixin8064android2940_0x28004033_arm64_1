package com.tencent.mm.plugin.finder.view.crit;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import is4.a;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007B#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\u0006\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/crit/PKCritBuffStageBackground;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class PKCritBuffStageBackground extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public final Paint f124007d;

    /* renamed from: e, reason: collision with root package name */
    public final int f124008e;

    /* renamed from: f, reason: collision with root package name */
    public final int f124009f;

    /* renamed from: g, reason: collision with root package name */
    public int f124010g;

    /* renamed from: h, reason: collision with root package name */
    public long f124011h;

    /* renamed from: i, reason: collision with root package name */
    public int f124012i;

    /* renamed from: m, reason: collision with root package name */
    public final float f124013m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PKCritBuffStageBackground(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f124007d = new Paint();
        this.f124008e = Color.parseColor("#00ffffff");
        this.f124009f = Color.parseColor("#26ffffff");
        this.f124013m = getContext().getResources().getDimension(R.dimen.f36490c9);
        a();
    }

    public final void a() {
        Paint paint = this.f124007d;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(this.f124013m);
        this.f124012i = a.b(getContext(), 43);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int i16;
        o.g(canvas, "canvas");
        super.draw(canvas);
        int height = getHeight();
        int i17 = this.f124010g;
        Paint paint = this.f124007d;
        if (height != i17) {
            int i18 = this.f124008e;
            paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, getHeight() / 0.93f, new int[]{i18, this.f124009f, i18}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP));
        }
        this.f124010g = getHeight();
        float f16 = this.f124013m;
        int height2 = ((int) (getHeight() / 2.74f)) + ((int) f16);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.f124011h > 0) {
            i16 = (int) ((((jCurrentTimeMillis - r4) / 1000.0f) * this.f124012i) % height2);
        } else {
            this.f124011h = jCurrentTimeMillis;
            i16 = 0;
        }
        float f17 = height2;
        float f18 = (0.0f - f17) + i16;
        while (f18 < getWidth()) {
            float f19 = f18 + f17;
            canvas.drawLine(f18, getHeight(), f19 - f16, 0.0f, paint);
            f18 = f19;
        }
        invalidate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PKCritBuffStageBackground(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f124007d = new Paint();
        this.f124008e = Color.parseColor("#00ffffff");
        this.f124009f = Color.parseColor("#26ffffff");
        this.f124013m = getContext().getResources().getDimension(R.dimen.f36490c9);
        a();
    }
}

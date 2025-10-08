package com.tencent.mm.ui.widget.progress;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.tencent.mm.R;
import com.tencent.mm.ui.lk;
import com.tencent.wxmm.v2helper;

/* loaded from: classes7.dex */
public class RoundProgressBtn extends View {

    /* renamed from: d, reason: collision with root package name */
    public Paint f198981d;

    /* renamed from: e, reason: collision with root package name */
    public int f198982e;

    /* renamed from: f, reason: collision with root package name */
    public float f198983f;

    /* renamed from: g, reason: collision with root package name */
    public int f198984g;

    /* renamed from: h, reason: collision with root package name */
    public float f198985h;

    /* renamed from: i, reason: collision with root package name */
    public int f198986i;

    /* renamed from: m, reason: collision with root package name */
    public int f198987m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f198988n;

    /* renamed from: o, reason: collision with root package name */
    public int f198989o;

    /* renamed from: p, reason: collision with root package name */
    public int f198990p;

    /* renamed from: q, reason: collision with root package name */
    public int f198991q;

    public RoundProgressBtn(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.f198990p = 0;
        this.f198991q = 0;
        lk.e(getContext(), R.dimen.f36462bl);
        a(context, attributeSet, 0);
    }

    public final void a(Context context, AttributeSet attributeSet, int i16) {
        this.f198981d = new Paint();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s55.a.f352117s, i16, 0);
            this.f198982e = typedArrayObtainStyledAttributes.getColor(5, getContext().getResources().getColor(R.color.a3d));
            this.f198983f = typedArrayObtainStyledAttributes.getDimension(6, 0.0f);
            this.f198984g = typedArrayObtainStyledAttributes.getColor(3, getContext().getResources().getColor(R.color.aaq));
            this.f198985h = typedArrayObtainStyledAttributes.getDimension(4, this.f198983f);
            this.f198986i = typedArrayObtainStyledAttributes.getInt(1, 100);
            this.f198989o = typedArrayObtainStyledAttributes.getInt(2, 0);
            this.f198987m = typedArrayObtainStyledAttributes.getInt(7, -90);
            this.f198988n = typedArrayObtainStyledAttributes.getBoolean(0, true);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public int getProgress() {
        return this.f198989o;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth() / 2;
        if (this.f198983f == 0.0f) {
            this.f198983f = (int) ((getWidth() / 2) * 0.167d);
        }
        float f16 = this.f198983f;
        this.f198985h = f16;
        this.f198990p = (int) f16;
        float f17 = width;
        this.f198991q = (int) (0.667f * f17);
        int i16 = (int) (f17 - (f16 / 2.0f));
        this.f198981d.setStrokeWidth(f16);
        this.f198981d.setColor(this.f198982e);
        this.f198981d.setAntiAlias(true);
        this.f198981d.setStyle(Paint.Style.STROKE);
        canvas.drawCircle(f17, f17, i16, this.f198981d);
        this.f198981d.setStrokeWidth(this.f198985h);
        this.f198981d.setStrokeCap(Paint.Cap.ROUND);
        this.f198981d.setColor(this.f198984g);
        float f18 = width - i16;
        float f19 = i16 + width;
        canvas.drawArc(new RectF(f18, f18, f19, f19), this.f198987m, (this.f198989o * v2helper.VOIP_ENC_HEIGHT_LV1) / this.f198986i, false, this.f198981d);
        this.f198981d.setStrokeWidth(0.0f);
        this.f198981d.setStyle(Paint.Style.FILL);
        if (this.f198988n) {
            float f26 = this.f198983f;
            int i17 = this.f198991q;
            canvas.drawRect(f17 - (f26 * 1.5f), width - (i17 / 2), f17 - (f26 * 0.5f), (i17 / 2) + width, this.f198981d);
            int i18 = this.f198990p;
            int i19 = this.f198991q;
            canvas.drawRect(f17 + (i18 * 0.5f), width - (i19 / 2), f17 + (i18 * 1.5f), width + (i19 / 2), this.f198981d);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setText(((this.f198989o * 100) / this.f198986i) + "%");
    }

    public void setHasPause(boolean z16) {
        this.f198988n = z16;
        invalidate();
    }

    public void setProgress(int i16) {
        this.f198989o = Math.max(0, i16);
        this.f198989o = Math.min(i16, this.f198986i);
        invalidate();
    }

    public void setProgressColor(int i16) {
        this.f198984g = i16;
    }

    public RoundProgressBtn(Context context, AttributeSet attributeSet, int i16) throws Resources.NotFoundException {
        super(context, attributeSet, i16);
        this.f198990p = 0;
        this.f198991q = 0;
        lk.e(getContext(), R.dimen.f36462bl);
        a(context, attributeSet, i16);
    }
}

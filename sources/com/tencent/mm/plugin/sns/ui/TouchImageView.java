package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class TouchImageView extends ImageView {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f157919m = 0;

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.sdk.platformtools.q3 f157920d;

    /* renamed from: e, reason: collision with root package name */
    public Runnable f157921e;

    /* renamed from: f, reason: collision with root package name */
    public final RectF f157922f;

    /* renamed from: g, reason: collision with root package name */
    public final Paint f157923g;

    /* renamed from: h, reason: collision with root package name */
    public final int f157924h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f157925i;

    public TouchImageView(Context context) {
        super(context);
        this.f157922f = new RectF();
        this.f157923g = new Paint();
        this.f157924h = 90;
        this.f157925i = true;
        a();
    }

    public final void a() {
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.TouchImageView");
        this.f157920d = new com.tencent.mm.sdk.platformtools.q3();
        this.f157921e = new ny(this);
        super.setOnTouchListener(new oy(this));
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.TouchImageView");
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        SnsMethodCalculate.markStartTimeMs("onAttachedToWindow", "com.tencent.mm.plugin.sns.ui.TouchImageView");
        super.onAttachedToWindow();
        SnsMethodCalculate.markEndTimeMs("onAttachedToWindow", "com.tencent.mm.plugin.sns.ui.TouchImageView");
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        SnsMethodCalculate.markStartTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.ui.TouchImageView");
        super.onDetachedFromWindow();
        SnsMethodCalculate.markEndTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.ui.TouchImageView");
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        SnsMethodCalculate.markStartTimeMs("onDraw", "com.tencent.mm.plugin.sns.ui.TouchImageView");
        super.onDraw(canvas);
        if (isPressed()) {
            float paddingLeft = getPaddingLeft();
            RectF rectF = this.f157922f;
            rectF.left = paddingLeft;
            rectF.top = getPaddingTop();
            rectF.right = getWidth() - getPaddingRight();
            rectF.bottom = getHeight() - getPaddingBottom();
            Paint paint = this.f157923g;
            paint.setARGB(this.f157924h, 0, 0, 0);
            canvas.drawRoundRect(rectF, getWidth() / 10, getHeight() / 10, paint);
        }
        SnsMethodCalculate.markEndTimeMs("onDraw", "com.tencent.mm.plugin.sns.ui.TouchImageView");
    }

    @Override // android.view.View
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        SnsMethodCalculate.markStartTimeMs("setOnTouchListener", "com.tencent.mm.plugin.sns.ui.TouchImageView");
        SnsMethodCalculate.markEndTimeMs("setOnTouchListener", "com.tencent.mm.plugin.sns.ui.TouchImageView");
    }

    public void settouchEnable(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("settouchEnable", "com.tencent.mm.plugin.sns.ui.TouchImageView");
        this.f157925i = z16;
        SnsMethodCalculate.markEndTimeMs("settouchEnable", "com.tencent.mm.plugin.sns.ui.TouchImageView");
    }

    public TouchImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f157922f = new RectF();
        this.f157923g = new Paint();
        this.f157924h = 90;
        this.f157925i = true;
        a();
    }
}

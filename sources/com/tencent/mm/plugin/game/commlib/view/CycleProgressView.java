package com.tencent.mm.plugin.game.commlib.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.wxmm.v2helper;
import u3.f;
import u3.j;

/* loaded from: classes3.dex */
public class CycleProgressView extends View {

    /* renamed from: d, reason: collision with root package name */
    public int f131016d;

    /* renamed from: e, reason: collision with root package name */
    public Paint f131017e;

    /* renamed from: f, reason: collision with root package name */
    public float f131018f;

    public CycleProgressView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f131016d = 0;
        this.f131017e = new Paint();
    }

    public int getProgress() {
        return this.f131016d;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth() / 2;
        if (this.f131018f == 0.0f) {
            this.f131018f = (int) ((getWidth() / 2) * 0.167d);
        }
        float f16 = width;
        float f17 = this.f131018f;
        int i16 = (int) (f16 - (f17 / 2.0f));
        this.f131017e.setStrokeWidth(f17);
        Paint paint = this.f131017e;
        Context context = getContext();
        Object obj = j.f369215a;
        paint.setColor(f.a(context, R.color.BW_0_Alpha_0_1));
        this.f131017e.setAntiAlias(true);
        this.f131017e.setStyle(Paint.Style.STROKE);
        canvas.drawCircle(f16, f16, i16, this.f131017e);
        this.f131017e.setStrokeWidth(this.f131018f);
        this.f131017e.setColor(f.a(getContext(), R.color.aaw));
        float f18 = width - i16;
        float f19 = width + i16;
        canvas.drawArc(new RectF(f18, f18, f19, f19), -90.0f, (this.f131016d * v2helper.VOIP_ENC_HEIGHT_LV1) / 100, false, this.f131017e);
        this.f131017e.setStrokeWidth(0.0f);
        this.f131017e.setStyle(Paint.Style.FILL);
    }

    public void setProgress(int i16) {
        this.f131016d = Math.max(0, i16);
        this.f131016d = Math.min(i16, 100);
        invalidate();
    }

    public CycleProgressView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f131016d = 0;
        this.f131017e = new Paint();
    }
}

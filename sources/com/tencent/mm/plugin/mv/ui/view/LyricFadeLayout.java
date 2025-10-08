package com.tencent.mm.plugin.mv.ui.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;

/* loaded from: classes2.dex */
public class LyricFadeLayout extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public Paint f142799d;

    /* renamed from: e, reason: collision with root package name */
    public int f142800e;

    /* renamed from: f, reason: collision with root package name */
    public int f142801f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f142802g;

    public LyricFadeLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j16) {
        if (!this.f142802g) {
            return super.drawChild(canvas, view, j16);
        }
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null);
        boolean zDrawChild = super.drawChild(canvas, view, j16);
        canvas.drawRect(0.0f, 0.0f, this.f142800e, this.f142801f, this.f142799d);
        canvas.restoreToCount(iSaveLayer);
        return zDrawChild;
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        super.onSizeChanged(i16, i17, i18, i19);
        this.f142799d.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, i17, new int[]{-1, 0, -1}, new float[]{0.0f, 0.4f, 1.0f}, Shader.TileMode.CLAMP));
        this.f142800e = i16;
        this.f142801f = i17;
    }

    public void setFade(boolean z16) {
        this.f142802g = z16;
        invalidate();
    }

    public LyricFadeLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        Paint paint = new Paint(1);
        this.f142799d = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f142799d.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }
}

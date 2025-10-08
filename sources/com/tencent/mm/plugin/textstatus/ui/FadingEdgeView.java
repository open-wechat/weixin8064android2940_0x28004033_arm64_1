package com.tencent.mm.plugin.textstatus.ui;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public class FadingEdgeView extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public Paint f163489d;

    /* renamed from: e, reason: collision with root package name */
    public int f163490e;

    /* renamed from: f, reason: collision with root package name */
    public float f163491f;

    /* renamed from: g, reason: collision with root package name */
    public final int f163492g;

    /* renamed from: h, reason: collision with root package name */
    public final int f163493h;

    /* renamed from: i, reason: collision with root package name */
    public final int f163494i;

    /* renamed from: m, reason: collision with root package name */
    public final int f163495m;

    /* renamed from: n, reason: collision with root package name */
    public int f163496n;

    /* renamed from: o, reason: collision with root package name */
    public int f163497o;

    public FadingEdgeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j16) {
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
        boolean zDrawChild = super.drawChild(canvas, view, j16);
        int i16 = this.f163490e;
        if (i16 == 0 || (i16 & this.f163492g) != 0) {
            canvas.drawRect(0.0f, 0.0f, this.f163496n, this.f163491f, this.f163489d);
        }
        int i17 = this.f163490e;
        if (i17 == 0 || (i17 & this.f163493h) != 0) {
            int iSave = canvas.save();
            canvas.rotate(180.0f, this.f163496n / 2, this.f163497o / 2);
            canvas.drawRect(0.0f, 0.0f, this.f163496n, this.f163491f, this.f163489d);
            canvas.restoreToCount(iSave);
        }
        int i18 = (this.f163497o - this.f163496n) / 2;
        int i19 = this.f163490e;
        if (i19 == 0 || (i19 & this.f163494i) != 0) {
            int iSave2 = canvas.save();
            canvas.rotate(90.0f, this.f163496n / 2, this.f163497o / 2);
            canvas.translate(0.0f, i18);
            canvas.drawRect(0 - i18, 0.0f, this.f163496n + i18, this.f163491f, this.f163489d);
            canvas.restoreToCount(iSave2);
        }
        int i26 = this.f163490e;
        if (i26 == 0 || (i26 & this.f163495m) != 0) {
            int iSave3 = canvas.save();
            canvas.rotate(270.0f, this.f163496n / 2, this.f163497o / 2);
            canvas.translate(0.0f, i18);
            canvas.drawRect(0 - i18, 0.0f, this.f163496n + i18, this.f163491f, this.f163489d);
            canvas.restoreToCount(iSave3);
        }
        canvas.restoreToCount(iSaveLayer);
        return zDrawChild;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        super.onSizeChanged(i16, i17, i18, i19);
        this.f163496n = getWidth();
        this.f163497o = getHeight();
    }

    public void setPosition(int i16) {
        this.f163490e = i16;
        invalidate();
    }

    public FadingEdgeView(Context context, AttributeSet attributeSet, int i16) throws Resources.NotFoundException {
        super(context, attributeSet, i16);
        this.f163492g = 1;
        this.f163493h = 2;
        this.f163494i = 4;
        this.f163495m = 8;
        int dimensionPixelOffset = 0;
        int[] iArr = {-16777216, 0};
        float[] fArr = {0.0f, 1.0f};
        Paint paint = new Paint(1);
        this.f163489d = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f163489d.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, q44.o.f333105a);
        this.f163490e = typedArrayObtainStyledAttributes.getInt(0, 0);
        Integer numValueOf = Integer.valueOf(R.dimen.f36518cz);
        if (numValueOf != null) {
            dimensionPixelOffset = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimensionPixelOffset(numValueOf.intValue());
        }
        this.f163491f = typedArrayObtainStyledAttributes.getDimension(1, dimensionPixelOffset);
        typedArrayObtainStyledAttributes.recycle();
        this.f163489d.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, this.f163491f, iArr, fArr, Shader.TileMode.CLAMP));
    }
}

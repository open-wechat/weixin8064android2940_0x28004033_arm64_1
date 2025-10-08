package com.tencent.mm.ui.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.sdk.platformtools.j;

/* loaded from: classes3.dex */
public class VolumeMeter extends ImageView implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public Paint f198080d;

    /* renamed from: e, reason: collision with root package name */
    public final Context f198081e;

    /* renamed from: f, reason: collision with root package name */
    public View f198082f;

    /* renamed from: g, reason: collision with root package name */
    public int f198083g;

    /* renamed from: h, reason: collision with root package name */
    public int f198084h;

    /* renamed from: i, reason: collision with root package name */
    public final int f198085i;

    /* renamed from: m, reason: collision with root package name */
    public final int f198086m;

    /* renamed from: n, reason: collision with root package name */
    public float f198087n;

    /* renamed from: o, reason: collision with root package name */
    public float f198088o;

    public VolumeMeter(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f198083g = -1;
        this.f198084h = -1;
        this.f198085i = -6751336;
        this.f198086m = 70;
        this.f198081e = context;
        this.f198080d = new Paint();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        getWidth();
        getHeight();
        View view = this.f198082f;
        Context context = this.f198081e;
        if (view != null && view.getVisibility() != 4) {
            int[] iArr = new int[2];
            this.f198082f.getLocationInWindow(iArr);
            if (iArr[0] != 0 && iArr[1] != 0) {
                int width = this.f198082f.getWidth();
                int height = this.f198082f.getHeight();
                if (width != 0 && height != 0) {
                    int iD = j.d(context, 50.0f);
                    int i16 = width / 2;
                    this.f198083g = iArr[0] + i16;
                    this.f198084h = (iArr[1] + (height / 2)) - (iD / 2);
                    float f16 = i16;
                    this.f198088o = f16;
                    this.f198087n = f16 * 2.0f;
                }
            }
        }
        if (this.f198083g < 0 || this.f198084h < 0) {
            return;
        }
        this.f198080d.setColor(this.f198085i);
        this.f198080d.setAlpha(this.f198086m);
        float fD = j.d(context, 0.0f);
        float f17 = this.f198087n;
        if (fD > f17) {
            fD = f17;
        }
        float f18 = this.f198088o;
        if (fD < f18) {
            fD = f18;
        }
        canvas.drawCircle(this.f198083g, this.f198084h, fD, this.f198080d);
    }

    @Override // java.lang.Runnable
    public void run() {
    }

    public void setArchView(View view) {
        this.f198082f = view;
    }

    public void setVolume(float f16) {
    }

    public VolumeMeter(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f198083g = -1;
        this.f198084h = -1;
        this.f198085i = -6751336;
        this.f198086m = 70;
        this.f198081e = context;
        this.f198080d = new Paint();
    }
}

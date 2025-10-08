package com.tencent.mm.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;

/* loaded from: classes3.dex */
public class BorderNumView extends View {

    /* renamed from: g, reason: collision with root package name */
    public static int f185011g = 22;

    /* renamed from: h, reason: collision with root package name */
    public static int f185012h = 100;

    /* renamed from: d, reason: collision with root package name */
    public final Context f185013d;

    /* renamed from: e, reason: collision with root package name */
    public Paint f185014e;

    /* renamed from: f, reason: collision with root package name */
    public int f185015f;

    public BorderNumView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f185013d = null;
        this.f185015f = 100;
        this.f185013d = context;
        this.f185014e = new Paint();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i16 = this.f185015f;
        if (i16 < 100) {
            f185011g += 15;
        }
        if (i16 >= 1000) {
            f185012h -= 20;
        }
        float f16 = f185011g;
        Context context = this.f185013d;
        float fD = com.tencent.mm.sdk.platformtools.j.d(context, f16);
        float fD2 = com.tencent.mm.sdk.platformtools.j.d(context, 105);
        String str = this.f185015f + "";
        this.f185014e.setAntiAlias(true);
        this.f185014e.setTextSize(f185012h);
        this.f185014e.setColor(-11491572);
        this.f185014e.setStyle(Paint.Style.STROKE);
        this.f185014e.setStrokeWidth(8.0f);
        canvas.drawText(str, fD, fD2, this.f185014e);
        this.f185014e.setTextSize(f185012h);
        this.f185014e.setColor(-1770573);
        this.f185014e.setStyle(Paint.Style.FILL);
        this.f185014e.setStrokeWidth(8.0f);
        canvas.drawText(str, fD, fD2, this.f185014e);
    }

    public void setPaintNum(int i16) {
        this.f185015f = i16;
    }

    public BorderNumView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f185013d = null;
        this.f185015f = 100;
        this.f185013d = context;
        this.f185014e = new Paint();
    }
}

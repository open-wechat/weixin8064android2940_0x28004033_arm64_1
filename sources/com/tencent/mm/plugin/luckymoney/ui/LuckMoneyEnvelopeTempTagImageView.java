package com.tencent.mm.plugin.luckymoney.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.widget.ImageView;

/* loaded from: classes3.dex */
public class LuckMoneyEnvelopeTempTagImageView extends ImageView {

    /* renamed from: d, reason: collision with root package name */
    public final Paint f137255d;

    /* renamed from: e, reason: collision with root package name */
    public final Path f137256e;

    /* renamed from: f, reason: collision with root package name */
    public String f137257f;

    public LuckMoneyEnvelopeTempTagImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint();
        this.f137255d = paint;
        this.f137256e = new Path();
        this.f137257f = "";
        paint.setAntiAlias(true);
        a(context, attributeSet, -1);
    }

    public final void a(Context context, AttributeSet attributeSet, int i16) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.tencent.mm.plugin.wxpay.j.f178363b, i16, 0);
        this.f137257f = typedArrayObtainStyledAttributes.getString(0);
        int color = typedArrayObtainStyledAttributes.getColor(1, 0);
        Paint paint = this.f137255d;
        paint.setColor(color);
        paint.setTextSize(typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Path path = this.f137256e;
        path.moveTo(0.0f, 0.0f);
        float fB = is4.a.b(getContext(), 98);
        path.lineTo(fB, fB);
        float fB2 = is4.a.b(getContext(), 139);
        canvas.drawTextOnPath(this.f137257f, path, (int) ((fB2 - r5.measureText(this.f137257f)) / 2.0f), -30.0f, this.f137255d);
    }

    public LuckMoneyEnvelopeTempTagImageView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        Paint paint = new Paint();
        this.f137255d = paint;
        this.f137256e = new Path();
        this.f137257f = "";
        paint.setAntiAlias(true);
        a(context, attributeSet, i16);
    }
}

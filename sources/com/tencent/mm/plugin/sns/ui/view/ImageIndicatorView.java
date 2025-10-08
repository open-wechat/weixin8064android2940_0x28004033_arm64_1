package com.tencent.mm.plugin.sns.ui.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.lk;

/* loaded from: classes4.dex */
public class ImageIndicatorView extends View {

    /* renamed from: d, reason: collision with root package name */
    public final Paint f160784d;

    /* renamed from: e, reason: collision with root package name */
    public int f160785e;

    /* renamed from: f, reason: collision with root package name */
    public int f160786f;

    /* renamed from: g, reason: collision with root package name */
    public int f160787g;

    /* renamed from: h, reason: collision with root package name */
    public int f160788h;

    /* renamed from: i, reason: collision with root package name */
    public int f160789i;

    public ImageIndicatorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f160784d = new Paint();
        this.f160785e = 0;
        this.f160786f = 0;
        this.f160787g = 0;
        this.f160788h = 0;
        this.f160789i = 0;
        this.f160786f = lk.a(getContext(), 4);
        this.f160787g = lk.a(getContext(), 2);
    }

    public void a(int i16) {
        this.f160785e = i16;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.f160785e > 0) {
            int measuredWidth = getMeasuredWidth() / 2;
            int i16 = this.f160785e;
            if (i16 > 1) {
                int i17 = this.f160787g;
                measuredWidth -= (((i17 + i17) * i16) + ((i16 - 1) * this.f160786f)) / 2;
            }
            for (int i18 = 0; i18 < this.f160785e; i18++) {
                Paint paint = this.f160784d;
                if (i18 == 0) {
                    if (this.f160788h != 0) {
                        paint.setColor(getContext().getResources().getColor(this.f160788h));
                    } else {
                        paint.setColor(getContext().getResources().getColor(R.color.Orange_100));
                    }
                } else if (this.f160789i != 0) {
                    paint.setColor(getContext().getResources().getColor(this.f160789i));
                } else {
                    paint.setColor(getContext().getResources().getColor(R.color.BW_90));
                }
                int measuredHeight = getMeasuredHeight() - (getPaddingBottom() + getPaddingTop());
                int i19 = this.f160786f;
                int i26 = this.f160787g;
                canvas.drawCircle(((i19 + i26 + i26) * i18) + measuredWidth, getPaddingTop() + (measuredHeight / 2), this.f160787g, paint);
            }
        }
    }

    public ImageIndicatorView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f160784d = new Paint();
        this.f160785e = 0;
        this.f160786f = 0;
        this.f160787g = 0;
        this.f160788h = 0;
        this.f160789i = 0;
        this.f160786f = lk.a(getContext(), 4);
        this.f160787g = lk.a(getContext(), 2);
    }
}

package com.tencent.mm.plugin.scanner.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.Arrays;

/* loaded from: classes9.dex */
public class CardHighLightEdgeView extends View {

    /* renamed from: d, reason: collision with root package name */
    public boolean[] f150492d;

    /* renamed from: e, reason: collision with root package name */
    public boolean[] f150493e;

    /* renamed from: f, reason: collision with root package name */
    public Rect f150494f;

    /* renamed from: g, reason: collision with root package name */
    public Paint f150495g;

    /* renamed from: h, reason: collision with root package name */
    public int f150496h;

    /* renamed from: i, reason: collision with root package name */
    public long f150497i;

    /* renamed from: m, reason: collision with root package name */
    public final q3 f150498m;

    public CardHighLightEdgeView(Context context) {
        super(context);
        this.f150492d = new boolean[4];
        this.f150493e = new boolean[4];
        this.f150498m = new a(this);
        a();
    }

    public final void a() {
        this.f150496h = ao.b.decodeResource(getResources(), R.drawable.ceu, null).getWidth() / 4;
        Paint paint = new Paint();
        this.f150495g = paint;
        paint.setColor(508256);
        this.f150495g.setAlpha(255);
        this.f150495g.setStrokeWidth(this.f150496h);
        this.f150495g.setStyle(Paint.Style.STROKE);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Rect rect = this.f150494f;
        if (rect != null) {
            if (this.f150492d[0]) {
                int i16 = rect.left;
                int i17 = this.f150496h;
                canvas.drawLine((i17 / 2) + i16, rect.top, i16 + (i17 / 2), rect.bottom, this.f150495g);
            }
            if (this.f150492d[1]) {
                int i18 = this.f150494f.right;
                int i19 = this.f150496h;
                canvas.drawLine(i18 - (i19 / 2), r0.top, i18 - (i19 / 2), r0.bottom, this.f150495g);
            }
            if (this.f150492d[2]) {
                Rect rect2 = this.f150494f;
                float f16 = rect2.left;
                int i26 = rect2.top;
                int i27 = this.f150496h;
                canvas.drawLine(f16, (i27 / 2) + i26, rect2.right, i26 + (i27 / 2), this.f150495g);
            }
            if (this.f150492d[3]) {
                Rect rect3 = this.f150494f;
                float f17 = rect3.left;
                int i28 = rect3.bottom;
                int i29 = this.f150496h;
                canvas.drawLine(f17, i28 - (i29 / 2), rect3.right, i28 - (i29 / 2), this.f150495g);
            }
        }
    }

    public void setCardRect(Rect rect) {
        this.f150494f = new Rect(rect);
    }

    public void setHighLightEdges(boolean[] zArr) {
        if (zArr.length == 4) {
            boolean z16 = false;
            boolean z17 = zArr[0];
            boolean z18 = zArr[1];
            boolean z19 = zArr[2];
            boolean z26 = zArr[3];
            int i16 = 0;
            while (true) {
                if (i16 >= 4) {
                    z16 = true;
                    break;
                } else if (this.f150492d[i16]) {
                    break;
                } else {
                    i16++;
                }
            }
            long jCurrentTimeMillis = !z16 ? 600 - (System.currentTimeMillis() - this.f150497i) : 0L;
            this.f150493e = Arrays.copyOf(zArr, 4);
            q3 q3Var = this.f150498m;
            q3Var.removeMessages(1);
            q3Var.sendEmptyMessageDelayed(1, jCurrentTimeMillis > 0 ? jCurrentTimeMillis : 0L);
        }
    }

    public CardHighLightEdgeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f150492d = new boolean[4];
        this.f150493e = new boolean[4];
        this.f150498m = new a(this);
        a();
    }

    public CardHighLightEdgeView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f150492d = new boolean[4];
        this.f150493e = new boolean[4];
        this.f150498m = new a(this);
        a();
    }
}

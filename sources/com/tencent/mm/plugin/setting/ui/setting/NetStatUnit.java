package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;

/* loaded from: classes3.dex */
class NetStatUnit extends View {

    /* renamed from: f, reason: collision with root package name */
    public static long f150783f;

    /* renamed from: d, reason: collision with root package name */
    public long f150784d;

    /* renamed from: e, reason: collision with root package name */
    public long f150785e;

    public NetStatUnit(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void a(long j16, long j17) {
        this.f150784d = j16;
        this.f150785e = j17;
        if (j16 > 94371840) {
            this.f150784d = 94371840L;
        }
        if (j17 > 94371840) {
            this.f150785e = 94371840L;
        }
        if (j16 <= j17) {
            j16 = j17;
        }
        long j18 = ((j16 / 1572864) + 1) * 1572864;
        long j19 = 94371840 > j18 ? j18 : 94371840L;
        if (3145728 >= j19) {
            j19 = 3145728;
        }
        if (j19 > f150783f) {
            f150783f = j19;
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Paint paint = new Paint();
        Rect rect = new Rect();
        getDrawingRect(rect);
        int i16 = rect.left;
        int i17 = rect.bottom;
        Rect rect2 = new Rect(i16, (int) (i17 - ((rect.height() * this.f150785e) / f150783f)), (int) (i16 + (rect.width() * 0.6f)), i17);
        paint.setColor(-7829368);
        canvas.drawRect(rect2, paint);
        float fHeight = (rect.height() * this.f150784d) / f150783f;
        float fWidth = rect.width() * 0.6f;
        int i18 = rect.left;
        int i19 = rect.bottom;
        Rect rect3 = new Rect(i18, (int) (i19 - fHeight), (int) (i18 + fWidth), i19);
        paint.setColor(-16711936);
        canvas.drawRect(rect3, paint);
    }

    public NetStatUnit(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }
}

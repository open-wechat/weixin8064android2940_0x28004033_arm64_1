package com.tencent.mm.plugin.webview.luggage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;

/* loaded from: classes3.dex */
public class RedDotView extends View {

    /* renamed from: d, reason: collision with root package name */
    public final Paint f172103d;

    public RedDotView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f172103d = new Paint();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Paint paint = this.f172103d;
        paint.setColor(-65536);
        canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, getWidth() / 2, paint);
    }
}

package com.tencent.mm.plugin.facedetect.views;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public class FaceDetectDecorView extends View {

    /* renamed from: d, reason: collision with root package name */
    public boolean f94577d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f94578e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f94579f;

    /* renamed from: g, reason: collision with root package name */
    public RectF f94580g;

    /* renamed from: h, reason: collision with root package name */
    public Paint f94581h;

    public FaceDetectDecorView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        m2.j("MicroMsg.FaceDetectDecorView", "mTargetCoverMode: %b, mIsInCoverMode: %b, %s", Boolean.valueOf(this.f94578e), Boolean.valueOf(this.f94577d), this.f94580g);
        boolean z16 = this.f94578e;
        if (z16 != this.f94577d || this.f94579f) {
            if (z16) {
                canvas.drawColor(getResources().getColor(R.color.f35772lg));
                canvas.drawRect(this.f94580g, this.f94581h);
            } else {
                canvas.drawColor(getResources().getColor(R.color.a9e));
            }
        }
        this.f94577d = this.f94578e;
    }

    public FaceDetectDecorView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f94577d = false;
        this.f94578e = false;
        this.f94579f = false;
        this.f94580g = null;
        this.f94581h = null;
        Paint paint = new Paint();
        this.f94581h = paint;
        paint.setColor(getResources().getColor(R.color.f35550f3));
        this.f94581h.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        setLayerType(1, null);
    }
}

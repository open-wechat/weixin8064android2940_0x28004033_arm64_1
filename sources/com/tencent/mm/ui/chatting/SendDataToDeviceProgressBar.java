package com.tencent.mm.ui.chatting;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Looper;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.wxmm.v2helper;
import org.chromium.net.NetError;

/* loaded from: classes3.dex */
public class SendDataToDeviceProgressBar extends ImageView {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.q3 f186675d;

    /* renamed from: e, reason: collision with root package name */
    public final Context f186676e;

    /* renamed from: f, reason: collision with root package name */
    public final Paint f186677f;

    /* renamed from: g, reason: collision with root package name */
    public volatile int f186678g;

    /* renamed from: h, reason: collision with root package name */
    public final int f186679h;

    /* renamed from: i, reason: collision with root package name */
    public final int f186680i;

    /* renamed from: m, reason: collision with root package name */
    public int f186681m;

    /* renamed from: n, reason: collision with root package name */
    public int f186682n;

    /* renamed from: o, reason: collision with root package name */
    public final int f186683o;

    /* renamed from: p, reason: collision with root package name */
    public final Runnable f186684p;

    public SendDataToDeviceProgressBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public int getProgress() {
        return (int) ((this.f186678g / 360.0f) * 100.0f);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth() / 2;
        this.f186677f.setColor(this.f186676e.getResources().getColor(R.color.a1z));
        this.f186677f.setStrokeWidth(this.f186683o);
        if (this.f186681m == -1) {
            this.f186681m = (width * 2) - this.f186679h;
        }
        if (this.f186682n == -1) {
            this.f186682n = this.f186681m;
        }
        RectF rectF = new RectF(this.f186679h, this.f186680i, this.f186681m, this.f186682n);
        canvas.drawArc(rectF, 270.0f, this.f186678g, false, this.f186677f);
        int i16 = this.f186678g + 270;
        if (i16 > 360) {
            i16 += NetError.ERR_HTTP2_INADEQUATE_TRANSPORT_SECURITY;
        }
        this.f186677f.setColor(this.f186676e.getResources().getColor(R.color.a1x));
        canvas.drawArc(rectF, i16, v2helper.VOIP_ENC_HEIGHT_LV1 - this.f186678g, false, this.f186677f);
    }

    public void setProgress(int i16) {
        if (i16 >= 100) {
            i16 = 100;
        }
        this.f186678g = (int) ((i16 / 100.0f) * 360.0f);
        com.tencent.mm.sdk.platformtools.q3 q3Var = this.f186675d;
        Runnable runnable = this.f186684p;
        q3Var.removeCallbacks(runnable);
        q3Var.postDelayed(runnable, 0);
    }

    public SendDataToDeviceProgressBar(Context context, AttributeSet attributeSet, int i16) throws Resources.NotFoundException {
        super(context, attributeSet, i16);
        this.f186678g = 2;
        this.f186679h = -1;
        this.f186680i = -1;
        this.f186681m = -1;
        this.f186682n = -1;
        this.f186683o = -1;
        this.f186684p = new ob(this);
        setImageResource(R.drawable.avs);
        this.f186676e = context;
        Paint paint = new Paint();
        this.f186677f = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.a9n);
        this.f186679h = dimensionPixelSize;
        this.f186680i = dimensionPixelSize;
        this.f186683o = context.getResources().getDimensionPixelSize(R.dimen.a9o);
        this.f186675d = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());
    }
}

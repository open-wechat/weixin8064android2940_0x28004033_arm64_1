package hv3;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.wxmm.v2helper;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class a extends View {

    /* renamed from: d, reason: collision with root package name */
    public float f265333d;

    /* renamed from: e, reason: collision with root package name */
    public final Paint f265334e;

    /* renamed from: f, reason: collision with root package name */
    public final float f265335f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f265336g;

    public a(Context context, float f16, int i16) {
        Display defaultDisplay;
        super(context);
        Paint paint = new Paint();
        this.f265334e = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setAntiAlias(true);
        paint.setColor(i16);
        paint.setStrokeWidth(f16);
        Object systemService = context != null ? context.getSystemService("window") : null;
        WindowManager windowManager = systemService instanceof WindowManager ? (WindowManager) systemService : null;
        float refreshRate = (windowManager == null || (defaultDisplay = windowManager.getDefaultDisplay()) == null) ? 60.0f : defaultDisplay.getRefreshRate();
        this.f265335f = refreshRate >= 30.0f ? refreshRate : 60.0f;
    }

    public final float getCurrentFPS() {
        SnsMethodCalculate.markStartTimeMs("getCurrentFPS", "com.tencent.mm.plugin.sns.ad.widget.admedia.PlayActionButton$AnimCircleView");
        SnsMethodCalculate.markEndTimeMs("getCurrentFPS", "com.tencent.mm.plugin.sns.ad.widget.admedia.PlayActionButton$AnimCircleView");
        return this.f265335f;
    }

    public final Paint getPaint() {
        SnsMethodCalculate.markStartTimeMs("getPaint", "com.tencent.mm.plugin.sns.ad.widget.admedia.PlayActionButton$AnimCircleView");
        Paint paint = this.f265334e;
        SnsMethodCalculate.markEndTimeMs("getPaint", "com.tencent.mm.plugin.sns.ad.widget.admedia.PlayActionButton$AnimCircleView");
        return paint;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        SnsMethodCalculate.markStartTimeMs("onDraw", "com.tencent.mm.plugin.sns.ad.widget.admedia.PlayActionButton$AnimCircleView");
        o.g(canvas, "canvas");
        super.onDraw(canvas);
        Paint paint = this.f265334e;
        float strokeWidth = paint.getStrokeWidth();
        int width = getWidth();
        int height = getHeight();
        if (this.f265336g) {
            float f16 = strokeWidth + 0.0f;
            canvas.drawArc(f16, f16, width - strokeWidth, height - strokeWidth, this.f265333d + 270, 330.0f, false, paint);
            this.f265333d = (this.f265333d + (180.0f / this.f265335f)) % v2helper.VOIP_ENC_HEIGHT_LV1;
            invalidate();
        } else {
            float f17 = strokeWidth + 0.0f;
            canvas.drawArc(f17, f17, width - strokeWidth, height - strokeWidth, 0.0f, 360.0f, false, paint);
        }
        SnsMethodCalculate.markEndTimeMs("onDraw", "com.tencent.mm.plugin.sns.ad.widget.admedia.PlayActionButton$AnimCircleView");
    }

    public final void setLoading(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setLoading", "com.tencent.mm.plugin.sns.ad.widget.admedia.PlayActionButton$AnimCircleView");
        this.f265336g = z16;
        invalidate();
        SnsMethodCalculate.markEndTimeMs("setLoading", "com.tencent.mm.plugin.sns.ad.widget.admedia.PlayActionButton$AnimCircleView");
    }
}

package hv3;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class b extends View {

    /* renamed from: d, reason: collision with root package name */
    public final Paint f265337d;

    public b(Context context) {
        super(context);
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setAntiAlias(true);
        this.f265337d = paint;
    }

    public final Paint getP() {
        SnsMethodCalculate.markStartTimeMs("getP", "com.tencent.mm.plugin.sns.ad.widget.admedia.SeekBarView$PointView");
        Paint paint = this.f265337d;
        SnsMethodCalculate.markEndTimeMs("getP", "com.tencent.mm.plugin.sns.ad.widget.admedia.SeekBarView$PointView");
        return paint;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        SnsMethodCalculate.markStartTimeMs("onDraw", "com.tencent.mm.plugin.sns.ad.widget.admedia.SeekBarView$PointView");
        o.g(canvas, "canvas");
        super.onDraw(canvas);
        canvas.drawArc(0.0f, 0.0f, getHeight(), getHeight(), 0.0f, 360.0f, false, this.f265337d);
        SnsMethodCalculate.markEndTimeMs("onDraw", "com.tencent.mm.plugin.sns.ad.widget.admedia.SeekBarView$PointView");
    }

    public final void setColor(int i16) {
        SnsMethodCalculate.markStartTimeMs("setColor", "com.tencent.mm.plugin.sns.ad.widget.admedia.SeekBarView$PointView");
        this.f265337d.setColor(i16);
        SnsMethodCalculate.markEndTimeMs("setColor", "com.tencent.mm.plugin.sns.ad.widget.admedia.SeekBarView$PointView");
    }
}

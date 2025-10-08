package com.tencent.mm.plugin.sns.ui.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.repairer.config.ad.RepairerConfigAdGestureShowSamplePoints;

/* loaded from: classes4.dex */
public final class t extends View {

    /* renamed from: d, reason: collision with root package name */
    public final Paint f161399d;

    /* renamed from: e, reason: collision with root package name */
    public final Paint f161400e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ SnsAdBreakFrameVideoView f161401f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(SnsAdBreakFrameVideoView snsAdBreakFrameVideoView, Context context) {
        super(context);
        this.f161401f = snsAdBreakFrameVideoView;
        Paint paint = new Paint();
        paint.setColor(-16711936);
        paint.setStyle(Paint.Style.FILL);
        this.f161399d = paint;
        Paint paint2 = new Paint();
        paint2.setColor(-16711936);
        paint2.setStyle(Paint.Style.STROKE);
        this.f161400e = paint2;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        SnsMethodCalculate.markStartTimeMs("onDraw", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView$initDebugOverlay$1");
        kotlin.jvm.internal.o.g(canvas, "canvas");
        super.onDraw(canvas);
        SnsAdBreakFrameVideoView snsAdBreakFrameVideoView = this.f161401f;
        if (!bv3.b0.b(snsAdBreakFrameVideoView.getGestureDebugInfo().f374950a) && v55.c1.f378898a.g(new RepairerConfigAdGestureShowSamplePoints()) == 1) {
            for (PointF pointF : snsAdBreakFrameVideoView.getGestureDebugInfo().f374950a) {
                canvas.drawCircle(pointF.x + snsAdBreakFrameVideoView.getGestureDebugInfo().f374952c, pointF.y + snsAdBreakFrameVideoView.getGestureDebugInfo().f374953d, 10.0f, this.f161399d);
                canvas.drawCircle(pointF.x + snsAdBreakFrameVideoView.getGestureDebugInfo().f374952c, pointF.y + snsAdBreakFrameVideoView.getGestureDebugInfo().f374953d, snsAdBreakFrameVideoView.getGestureDebugInfo().f374951b, this.f161400e);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onDraw", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView$initDebugOverlay$1");
    }
}

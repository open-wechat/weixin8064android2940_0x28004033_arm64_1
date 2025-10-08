package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_feed_retransmission extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 24;
        if (i16 != 0 && i16 != 1) {
            i17 = 0;
            if (i16 == 2) {
                Canvas canvas = (Canvas) objArr[0];
                Looper looper = (Looper) objArr[1];
                c.instanceMatrix(looper);
                c.instanceMatrixArray(looper);
                Paint paintInstancePaint = c.instancePaint(looper);
                paintInstancePaint.setFlags(385);
                paintInstancePaint.setStyle(Paint.Style.FILL);
                Paint paintInstancePaint2 = c.instancePaint(looper);
                paintInstancePaint2.setFlags(385);
                paintInstancePaint2.setStyle(Paint.Style.STROKE);
                paintInstancePaint.setColor(-16777216);
                paintInstancePaint2.setStrokeWidth(1.0f);
                paintInstancePaint2.setStrokeCap(Paint.Cap.BUTT);
                paintInstancePaint2.setStrokeJoin(Paint.Join.MITER);
                paintInstancePaint2.setStrokeMiter(4.0f);
                paintInstancePaint2.setPathEffect(null);
                c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-16777216);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(4.8440943f, 7.672352f);
                pathInstancePath.lineTo(6.25884f, 9.086903f);
                pathInstancePath.cubicTo(5.48387f, 9.816408f, 5.0f, 10.851697f, 5.0f, 12.0f);
                pathInstancePath.cubicTo(5.0f, 14.209139f, 6.790861f, 16.0f, 9.0f, 16.0f);
                pathInstancePath.lineTo(13.447f, 15.998f);
                pathInstancePath.lineTo(11.642458f, 14.333333f);
                pathInstancePath.lineTo(13.0876665f, 13.0f);
                pathInstancePath.lineTo(16.700687f, 16.333334f);
                pathInstancePath.cubicTo(17.099771f, 16.701523f, 17.099771f, 17.298477f, 16.700687f, 17.666666f);
                pathInstancePath.lineTo(13.0876665f, 21.0f);
                pathInstancePath.lineTo(11.642458f, 19.666666f);
                pathInstancePath.lineTo(13.447f, 18.0f);
                pathInstancePath.lineTo(9.0f, 18.0f);
                pathInstancePath.cubicTo(5.6862917f, 18.0f, 3.0f, 15.313708f, 3.0f, 12.0f);
                pathInstancePath.cubicTo(3.0f, 10.299465f, 3.70745f, 8.764164f, 4.8440943f, 7.672352f);
                pathInstancePath.close();
                pathInstancePath.moveTo(12.357542f, 9.666667f);
                pathInstancePath.lineTo(10.9123335f, 11.0f);
                pathInstancePath.lineTo(7.2993126f, 7.6666665f);
                pathInstancePath.cubicTo(6.900229f, 7.2984767f, 6.900229f, 6.7015233f, 7.2993126f, 6.3333335f);
                pathInstancePath.lineTo(10.9123335f, 3.0f);
                pathInstancePath.lineTo(12.357542f, 4.3333335f);
                pathInstancePath.lineTo(10.551f, 6.0f);
                pathInstancePath.lineTo(15.0f, 6.0f);
                pathInstancePath.cubicTo(18.31371f, 6.0f, 21.0f, 8.686292f, 21.0f, 12.0f);
                pathInstancePath.cubicTo(21.0f, 13.700535f, 20.292551f, 15.235836f, 19.155907f, 16.327648f);
                pathInstancePath.lineTo(17.74116f, 14.913096f);
                pathInstancePath.cubicTo(18.51613f, 14.183592f, 19.0f, 13.148303f, 19.0f, 12.0f);
                pathInstancePath.cubicTo(19.0f, 9.790861f, 17.209139f, 8.0f, 15.0f, 8.0f);
                pathInstancePath.lineTo(10.552f, 8.0f);
                pathInstancePath.lineTo(12.357542f, 9.666667f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}

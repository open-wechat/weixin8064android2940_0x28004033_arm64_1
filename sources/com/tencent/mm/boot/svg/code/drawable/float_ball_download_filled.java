package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class float_ball_download_filled extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 24;
        }
        if (i16 != 2) {
            return 0;
        }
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16268960);
        paintInstancePaint3.setColor(-16268960);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(12.5791f, 13.6147f);
        pathInstancePath.lineTo(14.3008f, 11.8931f);
        pathInstancePath.lineTo(15.4316f, 13.0239f);
        pathInstancePath.lineTo(12.332f, 16.1235f);
        pathInstancePath.cubicTo(12.0196f, 16.436f, 11.5126f, 16.436f, 11.2002f, 16.1235f);
        pathInstancePath.lineTo(8.10059f, 13.0239f);
        pathInstancePath.lineTo(9.23242f, 11.8931f);
        pathInstancePath.lineTo(10.9795f, 13.6401f);
        pathInstancePath.lineTo(10.9795f, 7.64404f);
        pathInstancePath.lineTo(12.5791f, 7.64404f);
        pathInstancePath.lineTo(12.5791f, 13.6147f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}

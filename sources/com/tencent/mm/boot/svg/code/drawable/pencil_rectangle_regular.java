package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class pencil_rectangle_regular extends c {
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
        paintInstancePaint3.setColor(-16777216);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(4.2f, 4.2f);
        pathInstancePath.lineTo(4.2f, 19.8f);
        pathInstancePath.lineTo(19.8f, 19.8f);
        pathInstancePath.lineTo(19.8f, 10.0f);
        pathInstancePath.lineTo(21.0f, 10.0f);
        pathInstancePath.lineTo(21.0f, 20.0f);
        pathInstancePath.cubicTo(21.0f, 20.5523f, 20.5523f, 21.0f, 20.0f, 21.0f);
        pathInstancePath.lineTo(4.0f, 21.0f);
        pathInstancePath.cubicTo(3.44772f, 21.0f, 3.0f, 20.5523f, 3.0f, 20.0f);
        pathInstancePath.lineTo(3.0f, 4.0f);
        pathInstancePath.cubicTo(3.0f, 3.44772f, 3.44772f, 3.0f, 4.0f, 3.0f);
        pathInstancePath.lineTo(14.0f, 3.0f);
        pathInstancePath.lineTo(14.0f, 4.2f);
        pathInstancePath.lineTo(4.2f, 4.2f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16777216);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(20.0662f, 3.14608f);
        pathInstancePath2.cubicTo(19.8714f, 2.95131f, 19.5557f, 2.95131f, 19.3609f, 3.14608f);
        pathInstancePath2.lineTo(9.85136f, 12.6556f);
        pathInstancePath2.lineTo(8.53941f, 14.9523f);
        pathInstancePath2.cubicTo(8.48735f, 15.0434f, 8.48684f, 15.1552f, 8.53807f, 15.2468f);
        pathInstancePath2.cubicTo(8.61874f, 15.391f, 8.80107f, 15.4425f, 8.94531f, 15.3619f);
        pathInstancePath2.lineTo(11.2619f, 14.0664f);
        pathInstancePath2.lineTo(20.7716f, 4.55675f);
        pathInstancePath2.cubicTo(20.9663f, 4.36198f, 20.9663f, 4.04619f, 20.7716f, 3.85142f);
        pathInstancePath2.lineTo(20.0662f, 3.14608f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}

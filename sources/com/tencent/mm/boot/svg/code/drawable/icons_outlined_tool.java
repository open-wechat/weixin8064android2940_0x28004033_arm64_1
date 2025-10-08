package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_tool extends c {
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
        pathInstancePath.moveTo(19.6f, 12.9957f);
        pathInstancePath.cubicTo(20.1523f, 12.9957f, 20.6f, 13.4434f, 20.6f, 13.9957f);
        pathInstancePath.lineTo(20.6f, 19.9957f);
        pathInstancePath.cubicTo(20.6f, 20.548f, 20.1523f, 20.9957f, 19.6f, 20.9957f);
        pathInstancePath.lineTo(13.6f, 20.9957f);
        pathInstancePath.cubicTo(13.0477f, 20.9957f, 12.6f, 20.548f, 12.6f, 19.9957f);
        pathInstancePath.lineTo(12.6f, 13.9957f);
        pathInstancePath.cubicTo(12.6f, 13.4434f, 13.0477f, 12.9957f, 13.6f, 12.9957f);
        pathInstancePath.lineTo(19.6f, 12.9957f);
        pathInstancePath.close();
        pathInstancePath.moveTo(10.0f, 12.9957f);
        pathInstancePath.cubicTo(10.5523f, 12.9957f, 11.0f, 13.4434f, 11.0f, 13.9957f);
        pathInstancePath.lineTo(11.0f, 19.9957f);
        pathInstancePath.cubicTo(11.0f, 20.548f, 10.5523f, 20.9957f, 10.0f, 20.9957f);
        pathInstancePath.lineTo(4.0f, 20.9957f);
        pathInstancePath.cubicTo(3.44772f, 20.9957f, 3.0f, 20.548f, 3.0f, 19.9957f);
        pathInstancePath.lineTo(3.0f, 13.9957f);
        pathInstancePath.cubicTo(3.0f, 13.4434f, 3.44772f, 12.9957f, 4.0f, 12.9957f);
        pathInstancePath.lineTo(10.0f, 12.9957f);
        pathInstancePath.close();
        pathInstancePath.moveTo(19.4f, 14.1957f);
        pathInstancePath.lineTo(13.8f, 14.1957f);
        pathInstancePath.lineTo(13.8f, 19.7957f);
        pathInstancePath.lineTo(19.4f, 19.7957f);
        pathInstancePath.lineTo(19.4f, 14.1957f);
        pathInstancePath.close();
        pathInstancePath.moveTo(9.8f, 14.1957f);
        pathInstancePath.lineTo(4.2f, 14.1957f);
        pathInstancePath.lineTo(4.2f, 19.7957f);
        pathInstancePath.lineTo(9.8f, 19.7957f);
        pathInstancePath.lineTo(9.8f, 14.1957f);
        pathInstancePath.close();
        pathInstancePath.moveTo(17.4071f, 2.95305f);
        pathInstancePath.lineTo(20.9426f, 6.48858f);
        pathInstancePath.cubicTo(21.3332f, 6.87911f, 21.3332f, 7.51227f, 20.9426f, 7.9028f);
        pathInstancePath.lineTo(17.4071f, 11.4383f);
        pathInstancePath.cubicTo(17.0166f, 11.8289f, 16.3834f, 11.8289f, 15.9929f, 11.4383f);
        pathInstancePath.lineTo(12.4574f, 7.9028f);
        pathInstancePath.cubicTo(12.0668f, 7.51227f, 12.0668f, 6.87911f, 12.4574f, 6.48858f);
        pathInstancePath.lineTo(15.9929f, 2.95305f);
        pathInstancePath.cubicTo(16.3834f, 2.56253f, 17.0166f, 2.56253f, 17.4071f, 2.95305f);
        pathInstancePath.close();
        pathInstancePath.moveTo(10.0f, 3.39569f);
        pathInstancePath.cubicTo(10.5523f, 3.39569f, 11.0f, 3.84341f, 11.0f, 4.39569f);
        pathInstancePath.lineTo(11.0f, 10.3957f);
        pathInstancePath.cubicTo(11.0f, 10.948f, 10.5523f, 11.3957f, 10.0f, 11.3957f);
        pathInstancePath.lineTo(4.0f, 11.3957f);
        pathInstancePath.cubicTo(3.44772f, 11.3957f, 3.0f, 10.948f, 3.0f, 10.3957f);
        pathInstancePath.lineTo(3.0f, 4.39569f);
        pathInstancePath.cubicTo(3.0f, 3.84341f, 3.44772f, 3.39569f, 4.0f, 3.39569f);
        pathInstancePath.lineTo(10.0f, 3.39569f);
        pathInstancePath.close();
        pathInstancePath.moveTo(16.7f, 3.943f);
        pathInstancePath.lineTo(13.4473f, 7.19569f);
        pathInstancePath.lineTo(16.7f, 10.4484f);
        pathInstancePath.lineTo(19.9527f, 7.19569f);
        pathInstancePath.lineTo(16.7f, 3.943f);
        pathInstancePath.close();
        pathInstancePath.moveTo(9.8f, 4.59569f);
        pathInstancePath.lineTo(4.2f, 4.59569f);
        pathInstancePath.lineTo(4.2f, 10.1957f);
        pathInstancePath.lineTo(9.8f, 10.1957f);
        pathInstancePath.lineTo(9.8f, 4.59569f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}

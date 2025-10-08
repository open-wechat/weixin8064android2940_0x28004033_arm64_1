package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class pencil_rectangle_filled extends c {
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
        pathInstancePath.moveTo(8.7405f, 16.0109f);
        pathInstancePath.lineTo(11.1055f, 14.6884f);
        pathInstancePath.lineTo(20.6544f, 5.1395f);
        pathInstancePath.cubicTo(21.0053f, 4.78852f, 21.0053f, 4.21946f, 20.6544f, 3.86848f);
        pathInstancePath.lineTo(19.949f, 3.16314f);
        pathInstancePath.cubicTo(19.598f, 2.81216f, 19.029f, 2.81216f, 18.678f, 3.16314f);
        pathInstancePath.lineTo(9.13057f, 12.7106f);
        pathInstancePath.lineTo(7.79203f, 15.0538f);
        pathInstancePath.cubicTo(7.67038f, 15.2667f, 7.66919f, 15.5278f, 7.7889f, 15.7419f);
        pathInstancePath.cubicTo(7.9774f, 16.079f, 8.40344f, 16.1994f, 8.7405f, 16.0109f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16777216);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(5.0f, 4.99995f);
        pathInstancePath2.lineTo(5.0f, 19.0f);
        pathInstancePath2.lineTo(19.0f, 19.0f);
        pathInstancePath2.lineTo(19.0f, 9.99995f);
        pathInstancePath2.lineTo(21.0f, 9.99995f);
        pathInstancePath2.lineTo(21.0f, 20.0f);
        pathInstancePath2.cubicTo(21.0f, 20.5522f, 20.5523f, 21.0f, 20.0f, 21.0f);
        pathInstancePath2.lineTo(4.0f, 21.0f);
        pathInstancePath2.cubicTo(3.44772f, 21.0f, 3.0f, 20.5522f, 3.0f, 20.0f);
        pathInstancePath2.lineTo(3.0f, 3.99995f);
        pathInstancePath2.cubicTo(3.0f, 3.44767f, 3.44772f, 2.99995f, 4.0f, 2.99995f);
        pathInstancePath2.lineTo(14.0f, 2.99995f);
        pathInstancePath2.lineTo(14.0f, 4.99995f);
        pathInstancePath2.lineTo(5.0f, 4.99995f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}

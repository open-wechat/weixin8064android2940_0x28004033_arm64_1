package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class friendactivity_writeicon extends c {
    private final int width = 90;
    private final int height = 90;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 90;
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
        pathInstancePath.moveTo(40.7971f, 61.875f);
        pathInstancePath.lineTo(71.25f, 61.875f);
        pathInstancePath.cubicTo(73.3211f, 61.875f, 75.0f, 60.1961f, 75.0f, 58.125f);
        pathInstancePath.lineTo(75.0f, 26.25f);
        pathInstancePath.cubicTo(75.0f, 24.1789f, 73.3211f, 22.5f, 71.25f, 22.5f);
        pathInstancePath.lineTo(18.75f, 22.5f);
        pathInstancePath.cubicTo(16.6789f, 22.5f, 15.0f, 24.1789f, 15.0f, 26.25f);
        pathInstancePath.lineTo(15.0f, 58.125f);
        pathInstancePath.cubicTo(15.0f, 60.1961f, 16.6789f, 61.875f, 18.75f, 61.875f);
        pathInstancePath.lineTo(33.75f, 61.875f);
        pathInstancePath.lineTo(33.75f, 68.9132f);
        pathInstancePath.lineTo(40.7971f, 61.875f);
        pathInstancePath.close();
        pathInstancePath.moveTo(18.75f, 67.5f);
        pathInstancePath.cubicTo(13.5723f, 67.5f, 9.375f, 63.3027f, 9.375f, 58.125f);
        pathInstancePath.lineTo(9.375f, 26.25f);
        pathInstancePath.cubicTo(9.375f, 21.0723f, 13.5723f, 16.875f, 18.75f, 16.875f);
        pathInstancePath.lineTo(71.25f, 16.875f);
        pathInstancePath.cubicTo(76.4277f, 16.875f, 80.625f, 21.0723f, 80.625f, 26.25f);
        pathInstancePath.lineTo(80.625f, 58.125f);
        pathInstancePath.cubicTo(80.625f, 63.3027f, 76.4277f, 67.5f, 71.25f, 67.5f);
        pathInstancePath.lineTo(43.125f, 67.5f);
        pathInstancePath.lineTo(34.5266f, 76.0875f);
        pathInstancePath.cubicTo(33.0622f, 77.552f, 30.6878f, 77.552f, 29.2234f, 76.0875f);
        pathInstancePath.cubicTo(28.5201f, 75.3842f, 28.125f, 74.4571f, 28.125f, 73.4625f);
        pathInstancePath.lineTo(28.125f, 67.5f);
        pathInstancePath.lineTo(18.75f, 67.5f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}

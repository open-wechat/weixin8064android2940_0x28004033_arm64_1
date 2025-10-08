package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class bottomsheet_copy extends c {
    private final int width = 144;
    private final int height = 144;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 144;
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
        c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-9276814);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(90.0f, 38.572f);
        pathInstancePath.cubicTo(90.0f, 40.466f, 91.536f, 42.0f, 93.428f, 42.0f);
        pathInstancePath.lineTo(122.0f, 42.0f);
        pathInstancePath.lineTo(90.0f, 10.0f);
        pathInstancePath.lineTo(90.0f, 38.572f);
        pathInstancePath.lineTo(90.0f, 38.572f);
        pathInstancePath.close();
        pathInstancePath.moveTo(84.0f, 10.0f);
        pathInstancePath.lineTo(40.0f, 10.0f);
        pathInstancePath.cubicTo(36.686f, 10.0f, 34.0f, 12.686f, 34.0f, 16.0f);
        pathInstancePath.lineTo(34.0f, 116.0f);
        pathInstancePath.cubicTo(34.0f, 119.314f, 36.686f, 122.0f, 40.0f, 122.0f);
        pathInstancePath.lineTo(116.0f, 122.0f);
        pathInstancePath.cubicTo(119.314f, 122.0f, 122.0f, 119.314f, 122.0f, 116.0f);
        pathInstancePath.lineTo(122.0f, 48.0f);
        pathInstancePath.lineTo(90.0f, 48.0f);
        pathInstancePath.cubicTo(86.686f, 48.002f, 84.0f, 45.316f, 84.0f, 42.0f);
        pathInstancePath.lineTo(84.0f, 10.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(28.0f, 34.0f);
        pathInstancePath.cubicTo(24.686f, 34.0f, 22.0f, 36.686f, 22.0f, 40.0f);
        pathInstancePath.lineTo(22.0f, 128.0f);
        pathInstancePath.cubicTo(22.0f, 131.314f, 24.686f, 134.0f, 28.0f, 134.0f);
        pathInstancePath.lineTo(96.0f, 134.0f);
        pathInstancePath.cubicTo(99.314f, 134.0f, 102.0f, 131.314f, 102.0f, 128.0f);
        pathInstancePath.lineTo(34.0f, 128.0f);
        pathInstancePath.cubicTo(30.686f, 128.0f, 28.0f, 125.314f, 28.0f, 122.0f);
        pathInstancePath.lineTo(28.0f, 34.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}

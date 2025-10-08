package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_network_error extends c {
    private final int width = 15;
    private final int height = 12;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 15;
        }
        if (i16 == 1) {
            return 12;
        }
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
            canvas.save();
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-372399);
            paintInstancePaint3.setColor(-372399);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(1.07021f, 4.07035f);
            pathInstancePath.cubicTo(2.84366f, 2.2969f, 5.29366f, 1.2f, 7.99985f, 1.2f);
            pathInstancePath.cubicTo(9.41081f, 1.2f, 10.7521f, 1.49818f, 11.9642f, 2.03496f);
            pathInstancePath.lineTo(11.948f, 0.729773f);
            pathInstancePath.cubicTo(10.7225f, 0.258377f, 9.39136f, 0.0f, 7.99985f, 0.0f);
            pathInstancePath.cubicTo(4.96229f, 0.0f, 2.21229f, 1.23122f, 0.22168f, 3.22183f);
            pathInstancePath.lineTo(1.07021f, 4.07035f);
            pathInstancePath.close();
            pathInstancePath.moveTo(7.99985f, 3.0f);
            pathInstancePath.cubicTo(9.45272f, 3.0f, 10.8151f, 3.38729f, 11.9895f, 4.06427f);
            pathInstancePath.lineTo(12.0074f, 5.50585f);
            pathInstancePath.cubicTo(10.8836f, 4.68469f, 9.49833f, 4.2f, 7.99985f, 4.2f);
            pathInstancePath.cubicTo(6.12209f, 4.2f, 4.42209f, 4.96112f, 3.19153f, 6.19167f);
            pathInstancePath.lineTo(2.343f, 5.34315f);
            pathInstancePath.cubicTo(3.79072f, 3.89543f, 5.79072f, 3.0f, 7.99985f, 3.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(5.31285f, 8.31299f);
            pathInstancePath.cubicTo(6.00051f, 7.62533f, 6.95051f, 7.2f, 7.99985f, 7.2f);
            pathInstancePath.cubicTo(9.0492f, 7.2f, 9.9992f, 7.62533f, 10.6869f, 8.31299f);
            pathInstancePath.lineTo(11.5354f, 7.46447f);
            pathInstancePath.cubicTo(10.6306f, 6.55964f, 9.38057f, 6.0f, 7.99985f, 6.0f);
            pathInstancePath.cubicTo(6.61914f, 6.0f, 5.36914f, 6.55964f, 4.46432f, 7.46447f);
            pathInstancePath.lineTo(5.31285f, 8.31299f);
            pathInstancePath.close();
            pathInstancePath.moveTo(6.58564f, 9.58579f);
            pathInstancePath.lineTo(7.99985f, 11.0f);
            pathInstancePath.lineTo(9.41407f, 9.58579f);
            pathInstancePath.cubicTo(9.05214f, 9.22386f, 8.55214f, 9.0f, 7.99985f, 9.0f);
            pathInstancePath.cubicTo(7.44757f, 9.0f, 6.94757f, 9.22386f, 6.58564f, 9.58579f);
            pathInstancePath.close();
            pathInstancePath.moveTo(13.1579f, 1.5f);
            pathInstancePath.lineTo(14.3421f, 1.5f);
            pathInstancePath.lineTo(14.2632f, 7.84211f);
            pathInstancePath.lineTo(13.2368f, 7.84211f);
            pathInstancePath.lineTo(13.1579f, 1.5f);
            pathInstancePath.close();
            pathInstancePath.moveTo(13.75f, 11.0592f);
            pathInstancePath.cubicTo(13.3289f, 11.0592f, 13.0f, 10.7303f, 13.0f, 10.3092f);
            pathInstancePath.cubicTo(13.0f, 9.88158f, 13.3289f, 9.55921f, 13.75f, 9.55921f);
            pathInstancePath.cubicTo(14.1776f, 9.55921f, 14.5f, 9.88158f, 14.5f, 10.3092f);
            pathInstancePath.cubicTo(14.5f, 10.7303f, 14.1776f, 11.0592f, 13.75f, 11.0592f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}

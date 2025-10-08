package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_pay_bank_deposit extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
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
            c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
            canvas.save();
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-16777216);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(15.6f, 30.0f);
            pathInstancePath.lineTo(15.6f, 33.599f);
            pathInstancePath.lineTo(15.6f, 33.6f);
            pathInstancePath.lineTo(15.6f, 56.4f);
            pathInstancePath.lineTo(56.4f, 56.4f);
            pathInstancePath.lineTo(56.4f, 30.0f);
            pathInstancePath.lineTo(60.0f, 30.0f);
            pathInstancePath.lineTo(60.0f, 56.4f);
            pathInstancePath.lineTo(63.0f, 56.4f);
            pathInstancePath.lineTo(63.0f, 60.0f);
            pathInstancePath.lineTo(9.0f, 60.0f);
            pathInstancePath.lineTo(9.0f, 56.4f);
            pathInstancePath.lineTo(12.0f, 56.4f);
            pathInstancePath.lineTo(12.0f, 30.0f);
            pathInstancePath.lineTo(15.6f, 30.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(30.857143f, 31.5f);
            pathInstancePath.lineTo(34.97f, 39.405f);
            pathInstancePath.lineTo(37.029f, 39.405f);
            pathInstancePath.lineTo(41.142857f, 31.5f);
            pathInstancePath.lineTo(45.0f, 31.5f);
            pathInstancePath.lineTo(40.886f, 39.405f);
            pathInstancePath.lineTo(45.0f, 39.405914f);
            pathInstancePath.lineTo(45.0f, 42.370617f);
            pathInstancePath.lineTo(37.542f, 42.37f);
            pathInstancePath.lineTo(37.542f, 45.088f);
            pathInstancePath.lineTo(45.0f, 45.088234f);
            pathInstancePath.lineTo(45.0f, 48.05294f);
            pathInstancePath.lineTo(37.542f, 48.052f);
            pathInstancePath.lineTo(37.54292f, 52.5f);
            pathInstancePath.lineTo(34.457207f, 52.5f);
            pathInstancePath.lineTo(34.457f, 48.052f);
            pathInstancePath.lineTo(27.0f, 48.05294f);
            pathInstancePath.lineTo(27.0f, 45.088234f);
            pathInstancePath.lineTo(34.457f, 45.088f);
            pathInstancePath.lineTo(34.457f, 42.37f);
            pathInstancePath.lineTo(27.0f, 42.370617f);
            pathInstancePath.lineTo(27.0f, 39.405914f);
            pathInstancePath.lineTo(31.113f, 39.405f);
            pathInstancePath.lineTo(27.0f, 31.5f);
            pathInstancePath.lineTo(30.857143f, 31.5f);
            pathInstancePath.close();
            pathInstancePath.moveTo(37.218414f, 9.541518f);
            pathInstancePath.lineTo(61.218414f, 20.208185f);
            pathInstancePath.cubicTo(62.3018f, 20.689688f, 63.0f, 21.764053f, 63.0f, 22.94962f);
            pathInstancePath.lineTo(63.0f, 27.0f);
            pathInstancePath.lineTo(9.0f, 27.0f);
            pathInstancePath.lineTo(9.0f, 22.94962f);
            pathInstancePath.cubicTo(9.0f, 21.764053f, 9.6982f, 20.689688f, 10.781585f, 20.208185f);
            pathInstancePath.lineTo(34.781586f, 9.541518f);
            pathInstancePath.cubicTo(35.55728f, 9.196764f, 36.44272f, 9.196764f, 37.218414f, 9.541518f);
            pathInstancePath.close();
            pathInstancePath.moveTo(36.07369f, 12.906794f);
            pathInstancePath.lineTo(12.6f, 23.339542f);
            pathInstancePath.lineTo(12.6f, 23.4f);
            pathInstancePath.lineTo(59.3067f, 23.4f);
            pathInstancePath.lineTo(36.07369f, 12.906794f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}

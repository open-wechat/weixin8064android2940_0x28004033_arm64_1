package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_cards_offers extends c {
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
            Matrix matrixInstanceMatrix = c.instanceMatrix(looper);
            float[] fArrInstanceMatrixArray = c.instanceMatrixArray(looper);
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
            float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 9.0f, 0.0f, 1.0f, 9.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(3.6f, 12.738222f);
            pathInstancePath.lineTo(3.6f, 42.976162f);
            pathInstancePath.lineTo(53.4f, 49.528793f);
            pathInstancePath.lineTo(53.4f, 19.290854f);
            pathInstancePath.lineTo(3.6f, 12.738222f);
            pathInstancePath.close();
            pathInstancePath.moveTo(0.0f, 11.568503f);
            pathInstancePath.cubicTo(0.0f, 10.149958f, 1.1278667f, 8.843351f, 2.5321038f, 8.648319f);
            pathInstancePath.lineTo(51.467896f, 1.8516811f);
            pathInstancePath.cubicTo(52.866337f, 1.657453f, 54.0f, 2.6369855f, 54.0f, 4.0685034f);
            pathInstancePath.lineTo(54.0f, 15.738771f);
            pathInstancePath.lineTo(54.477234f, 15.801565f);
            pathInstancePath.cubicTo(55.870518f, 15.984893f, 57.0f, 17.29693f, 57.0f, 18.711035f);
            pathInstancePath.lineTo(57.0f, 50.628117f);
            pathInstancePath.cubicTo(57.0f, 52.28795f, 55.647224f, 53.455513f, 54.015686f, 53.240837f);
            pathInstancePath.lineTo(2.522766f, 46.46545f);
            pathInstancePath.cubicTo(1.129481f, 46.282124f, 0.0f, 44.970085f, 0.0f, 43.55598f);
            pathInstancePath.lineTo(0.0f, 11.638901f);
            pathInstancePath.cubicTo(0.0f, 11.615377f, 2.7169473E-4f, 11.591954f, 8.120272E-4f, 11.568631f);
            pathInstancePath.close();
            pathInstancePath.moveTo(14.793063f, 10.579965f);
            pathInstancePath.lineTo(50.4f, 15.265087f);
            pathInstancePath.lineTo(50.4f, 5.6345563f);
            pathInstancePath.lineTo(14.793063f, 10.579965f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}

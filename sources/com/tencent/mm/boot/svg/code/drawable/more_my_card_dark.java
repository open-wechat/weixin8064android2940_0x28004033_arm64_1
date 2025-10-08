package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class more_my_card_dark extends c {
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
            canvas.save();
            float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 9.0f, 0.0f, 1.0f, 10.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-16339370);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(54.0f, 3.0685034f);
            pathInstancePath.cubicTo(54.0f, 1.6369854f, 52.866337f, 0.657453f, 51.467896f, 0.85168105f);
            pathInstancePath.lineTo(2.5321038f, 7.648319f);
            pathInstancePath.cubicTo(1.1278667f, 7.843352f, 0.0f, 9.149959f, 0.0f, 10.568503f);
            pathInstancePath.lineTo(3.6f, 11.134557f);
            pathInstancePath.lineTo(50.4f, 4.6345563f);
            pathInstancePath.lineTo(50.4f, 14.487597f);
            pathInstancePath.lineTo(54.0f, 14.961282f);
            pathInstancePath.lineTo(54.0f, 3.0685034f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint4.setColor(-15624449);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(3.6f, 11.738222f);
            pathInstancePath2.lineTo(3.6f, 41.976162f);
            pathInstancePath2.lineTo(53.4f, 48.528793f);
            pathInstancePath2.lineTo(53.4f, 18.290854f);
            pathInstancePath2.lineTo(3.6f, 11.738222f);
            pathInstancePath2.close();
            pathInstancePath2.moveTo(0.0f, 10.638901f);
            pathInstancePath2.cubicTo(0.0f, 8.979069f, 1.3527762f, 7.8115053f, 2.9843135f, 8.026181f);
            pathInstancePath2.lineTo(54.477234f, 14.801565f);
            pathInstancePath2.cubicTo(55.870518f, 14.984893f, 57.0f, 16.29693f, 57.0f, 17.711035f);
            pathInstancePath2.lineTo(57.0f, 49.628117f);
            pathInstancePath2.cubicTo(57.0f, 51.28795f, 55.647224f, 52.455513f, 54.015686f, 52.240837f);
            pathInstancePath2.lineTo(2.522766f, 45.46545f);
            pathInstancePath2.cubicTo(1.129481f, 45.282124f, 0.0f, 43.970085f, 0.0f, 42.55598f);
            pathInstancePath2.lineTo(0.0f, 10.638901f);
            pathInstancePath2.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
            canvas.drawPath(pathInstancePath2, paintInstancePaint4);
            canvas.restore();
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}

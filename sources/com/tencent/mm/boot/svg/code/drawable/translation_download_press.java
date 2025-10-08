package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class translation_download_press extends c {
    private final int width = 131;
    private final int height = 131;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 131;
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
            canvas.saveLayerAlpha(null, 128, 31);
            canvas.save();
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-1);
            float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 34.0f, 0.0f, 1.0f, 28.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 0.0f, 0.0f, -1.0f, 45.69477f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray2);
            canvas.concat(matrixInstanceMatrix);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(34.39553f, 7.9594493f);
            pathInstancePath.lineTo(34.39553f, 45.435207f);
            pathInstancePath.lineTo(29.60442f, 45.435207f);
            pathInstancePath.lineTo(29.60442f, 7.90054f);
            pathInstancePath.lineTo(21.149052f, 16.35591f);
            pathInstancePath.lineTo(17.761225f, 12.968081f);
            pathInstancePath.lineTo(31.33464f, -0.60533595f);
            pathInstancePath.cubicTo(31.769945f, -1.0406404f, 32.47571f, -1.0406404f, 32.91102f, -0.60533595f);
            pathInstancePath.lineTo(35.51066f, 1.994303f);
            pathInstancePath.lineTo(35.417305f, 2.0876534f);
            pathInstancePath.lineTo(46.145424f, 12.815773f);
            pathInstancePath.lineTo(42.69864f, 16.262558f);
            pathInstancePath.lineTo(34.39553f, 7.9594493f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(59.14963f, 19.84413f);
            pathInstancePath2.lineTo(47.97037f, 19.84413f);
            pathInstancePath2.lineTo(47.97037f, 14.96964f);
            pathInstancePath2.lineTo(59.952312f, 14.96964f);
            pathInstancePath2.cubicTo(62.147545f, 14.96964f, 63.940742f, 16.78067f, 63.940742f, 19.014688f);
            pathInstancePath2.lineTo(63.940742f, 71.85572f);
            pathInstancePath2.cubicTo(63.940742f, 74.077225f, 62.16069f, 75.90077f, 59.96488f, 75.90077f);
            pathInstancePath2.lineTo(4.035117f, 75.90077f);
            pathInstancePath2.cubicTo(1.8516147f, 75.90077f, 0.05925926f, 74.089745f, 0.05925926f, 71.85572f);
            pathInstancePath2.lineTo(0.05925926f, 19.014688f);
            pathInstancePath2.cubicTo(0.05925926f, 16.793188f, 1.8449386f, 14.96964f, 4.0476856f, 14.96964f);
            pathInstancePath2.lineTo(16.029629f, 14.96964f);
            pathInstancePath2.lineTo(16.029629f, 19.84413f);
            pathInstancePath2.lineTo(4.8503704f, 19.84413f);
            pathInstancePath2.lineTo(4.8503704f, 71.02628f);
            pathInstancePath2.lineTo(59.14963f, 71.02628f);
            pathInstancePath2.lineTo(59.14963f, 19.84413f);
            pathInstancePath2.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
            canvas.drawPath(pathInstancePath2, paintInstancePaint5);
            canvas.restore();
            canvas.restore();
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}

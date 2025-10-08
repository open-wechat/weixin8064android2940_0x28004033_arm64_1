package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_colorful_handoff extends c {
    private final int width = 96;
    private final int height = 96;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 96;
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
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-15683841);
            float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 6.0f, 0.0f, 1.0f, 9.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(52.60848f, 61.8f);
            pathInstancePath.lineTo(57.329025f, 74.779816f);
            pathInstancePath.cubicTo(57.781998f, 76.0255f, 57.139385f, 77.40253f, 55.893703f, 77.85551f);
            pathInstancePath.cubicTo(55.630817f, 77.951096f, 55.353245f, 78.0f, 55.07352f, 78.0f);
            pathInstancePath.lineTo(25.92648f, 78.0f);
            pathInstancePath.cubicTo(24.600996f, 78.0f, 23.52648f, 76.92548f, 23.52648f, 75.6f);
            pathInstancePath.cubicTo(23.52648f, 75.320274f, 23.57538f, 75.0427f, 23.670977f, 74.779816f);
            pathInstancePath.lineTo(28.38948f, 61.8f);
            pathInstancePath.lineTo(52.60848f, 61.8f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(76.8f, 0.0f);
            pathInstancePath2.cubicTo(79.1196f, 0.0f, 81.0f, 1.880404f, 81.0f, 4.2f);
            pathInstancePath2.lineTo(81.0f, 52.8f);
            pathInstancePath2.cubicTo(81.0f, 55.119595f, 79.1196f, 57.0f, 76.8f, 57.0f);
            pathInstancePath2.lineTo(4.2f, 57.0f);
            pathInstancePath2.cubicTo(1.880404f, 57.0f, 0.0f, 55.119595f, 0.0f, 52.8f);
            pathInstancePath2.lineTo(0.0f, 4.2f);
            pathInstancePath2.cubicTo(0.0f, 1.880404f, 1.880404f, 0.0f, 4.2f, 0.0f);
            pathInstancePath2.lineTo(76.8f, 0.0f);
            pathInstancePath2.close();
            pathInstancePath2.moveTo(41.73377f, 13.646538f);
            pathInstancePath2.cubicTo(41.009914f, 12.965146f, 39.87074f, 12.999569f, 39.189346f, 13.723424f);
            pathInstancePath2.lineTo(39.189346f, 13.723424f);
            pathInstancePath2.lineTo(25.5f, 28.265858f);
            pathInstancePath2.lineTo(29.25f, 32.24955f);
            pathInstancePath2.lineTo(37.851f, 23.114187f);
            pathInstancePath2.lineTo(37.84835f, 43.84281f);
            pathInstancePath2.lineTo(43.15165f, 43.84281f);
            pathInstancePath2.lineTo(43.152f, 23.111187f);
            pathInstancePath2.lineTo(51.75f, 32.24955f);
            pathInstancePath2.lineTo(55.5f, 28.265858f);
            pathInstancePath2.lineTo(44.25f, 16.314783f);
            pathInstancePath2.lineTo(41.810654f, 13.723424f);
            pathInstancePath2.cubicTo(41.785805f, 13.697027f, 41.760166f, 13.671387f, 41.73377f, 13.646538f);
            pathInstancePath2.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
            canvas.drawPath(pathInstancePath2, paintInstancePaint5);
            canvas.restore();
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}

package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class radar_search_green_bg extends c {
    private final int width = 165;
    private final int height = 74;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 165;
        }
        if (i16 == 1) {
            return 74;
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
            paintInstancePaint3.setColor(-7683054);
            float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 12.0f, 0.0f, 1.0f, 4.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(87.71f, 1.02f);
            pathInstancePath.cubicTo(97.18f, 0.98f, 106.65f, 1.01f, 116.11f, 1.0f);
            pathInstancePath.cubicTo(122.86f, 0.94f, 129.37f, 4.23f, 133.81f, 9.23f);
            pathInstancePath.cubicTo(138.87f, 14.77f, 141.51f, 22.18f, 142.0f, 29.61f);
            pathInstancePath.lineTo(142.0f, 36.95f);
            pathInstancePath.cubicTo(141.63f, 45.0f, 138.59f, 53.09f, 132.81f, 58.82f);
            pathInstancePath.cubicTo(128.22f, 63.52f, 121.67f, 66.29f, 115.07f, 66.0f);
            pathInstancePath.cubicTo(76.95f, 65.86f, 38.82f, 66.27f, 0.7f, 65.79f);
            pathInstancePath.cubicTo(14.4f, 65.13f, 27.91f, 61.47f, 40.08f, 55.19f);
            pathInstancePath.cubicTo(62.05f, 44.0f, 79.39f, 24.21f, 87.71f, 1.02f);
            pathInstancePath.lineTo(87.71f, 1.02f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}

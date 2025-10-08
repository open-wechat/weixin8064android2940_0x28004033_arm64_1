package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class fts_arrow_down extends c {
    private final int width = 20;
    private final int height = 10;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 20;
        }
        if (i16 == 1) {
            return 10;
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
            canvas.save();
            Paint paintInstancePaint3 = c.instancePaint(looper);
            paintInstancePaint3.setFlags(385);
            paintInstancePaint3.setStyle(Paint.Style.FILL);
            Paint paintInstancePaint4 = c.instancePaint(looper);
            paintInstancePaint4.setFlags(385);
            paintInstancePaint4.setStyle(Paint.Style.STROKE);
            paintInstancePaint3.setColor(-16777216);
            paintInstancePaint4.setStrokeWidth(1.0f);
            paintInstancePaint4.setStrokeCap(Paint.Cap.BUTT);
            paintInstancePaint4.setStrokeJoin(Paint.Join.MITER);
            paintInstancePaint4.setStrokeMiter(4.0f);
            paintInstancePaint4.setPathEffect(null);
            Path pathInstancePath = c.instancePath(looper);
            c.instancePaint(paintInstancePaint3, looper).setColor(-983041);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(0.0f, 0.0f);
            pathInstancePath2.lineTo(20.0f, 0.0f);
            pathInstancePath2.lineTo(20.0f, 10.0f);
            pathInstancePath2.lineTo(0.0f, 10.0f);
            pathInstancePath2.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray);
            WeChatSVGRenderC2Java.addPath(pathInstancePath, matrixInstanceMatrix, pathInstancePath2, false);
            canvas.clipPath(pathInstancePath);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint5.setColor(-436207616);
            Path pathInstancePath3 = c.instancePath(looper);
            pathInstancePath3.moveTo(16.198f, 1.66667f);
            pathInstancePath3.lineTo(17.0834f, 2.53789f);
            pathInstancePath3.lineTo(10.7015f, 8.81755f);
            pathInstancePath3.cubicTo(10.3123f, 9.20049f, 9.68789f, 9.20049f, 9.29871f, 8.81755f);
            pathInstancePath3.lineTo(2.91675f, 2.53789f);
            pathInstancePath3.lineTo(3.80216f, 1.66667f);
            pathInstancePath3.lineTo(10.0001f, 7.76523f);
            pathInstancePath3.lineTo(16.198f, 1.66667f);
            pathInstancePath3.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
            canvas.drawPath(pathInstancePath3, paintInstancePaint5);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}

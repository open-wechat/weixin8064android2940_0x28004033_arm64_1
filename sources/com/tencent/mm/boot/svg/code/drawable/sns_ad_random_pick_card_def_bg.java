package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class sns_ad_random_pick_card_def_bg extends c {
    private final int width = 103;
    private final int height = 165;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 103;
        }
        if (i16 == 1) {
            return 165;
        }
        if (i16 != 2) {
            return 0;
        }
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint2, looper);
        paintInstancePaint4.setStrokeWidth(3.0f);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, -1.4584E-4f, 1.00022f, 0.0f, 1.0f, 1.78814E-7f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(1.49978f, 12.0f);
        pathInstancePath.cubicTo(1.49978f, 6.2010098f, 6.2007895f, 1.5f, 11.99978f, 1.5f);
        pathInstancePath.lineTo(89.99978f, 1.5f);
        pathInstancePath.cubicTo(95.79877f, 1.5f, 100.49978f, 6.2010098f, 100.49978f, 12.0f);
        pathInstancePath.lineTo(100.49978f, 153.0f);
        pathInstancePath.cubicTo(100.49978f, 158.799f, 95.79877f, 163.5f, 89.99978f, 163.5f);
        pathInstancePath.lineTo(11.99978f, 163.5f);
        pathInstancePath.cubicTo(6.2007895f, 163.5f, 1.49978f, 158.799f, 1.49978f, 153.0f);
        pathInstancePath.lineTo(1.49978f, 12.0f);
        pathInstancePath.close();
        Paint paintInstancePaint5 = c.instancePaint(looper);
        paintInstancePaint5.setFlags(385);
        paintInstancePaint5.setStyle(Paint.Style.FILL);
        Paint paintInstancePaint6 = c.instancePaint(looper);
        paintInstancePaint6.setFlags(385);
        paintInstancePaint6.setStyle(Paint.Style.STROKE);
        paintInstancePaint5.setColor(-16777216);
        paintInstancePaint6.setStrokeWidth(1.0f);
        paintInstancePaint6.setStrokeCap(Paint.Cap.BUTT);
        paintInstancePaint6.setStrokeJoin(Paint.Join.MITER);
        paintInstancePaint6.setStrokeMiter(4.0f);
        paintInstancePaint6.setPathEffect(null);
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        WeChatSVGRenderC2Java.setLinearGradient(paintInstancePaint3, 51.0f, 0.0f, 51.0f, 165.0f, new int[]{-365726, -2215117}, new float[]{0.0f, 1.0f}, matrixInstanceMatrix, 0);
        Paint paintInstancePaint7 = c.instancePaint(looper);
        paintInstancePaint7.setFlags(385);
        paintInstancePaint7.setStyle(Paint.Style.FILL);
        Paint paintInstancePaint8 = c.instancePaint(looper);
        paintInstancePaint8.setFlags(385);
        paintInstancePaint8.setStyle(Paint.Style.STROKE);
        paintInstancePaint7.setColor(-16777216);
        paintInstancePaint8.setStrokeWidth(1.0f);
        paintInstancePaint8.setStrokeCap(Paint.Cap.BUTT);
        paintInstancePaint8.setStrokeJoin(Paint.Join.MITER);
        paintInstancePaint8.setStrokeMiter(4.0f);
        paintInstancePaint8.setPathEffect(null);
        float[] matrixFloatArray3 = c.setMatrixFloatArray(matrixFloatArray2, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray3);
        WeChatSVGRenderC2Java.setLinearGradient(paintInstancePaint4, 51.0f, 0.0f, 51.0f, 165.0f, new int[]{-3433436, -5712, -3433436}, new float[]{0.0f, 0.322917f, 1.0f}, matrixInstanceMatrix, 0);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}

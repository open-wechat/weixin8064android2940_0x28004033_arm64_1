package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class bottomsheet_icon_del extends c {
    private final int width = 96;
    private final int height = 96;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 96;
        if (i16 != 0 && i16 != 1) {
            i17 = 0;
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
                paintInstancePaint3.setColor(-8617851);
                canvas.save();
                float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 16.0f, 0.0f, 1.0f, 8.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(53.00009f, 8.0f);
                pathInstancePath.lineTo(45.00009f, 0.0f);
                pathInstancePath.lineTo(20.00009f, 0.0f);
                pathInstancePath.lineTo(12.000091f, 8.0f);
                pathInstancePath.lineTo(9.0277776E-5f, 8.0f);
                pathInstancePath.lineTo(9.0277776E-5f, 16.0f);
                pathInstancePath.lineTo(65.00009f, 16.0f);
                pathInstancePath.lineTo(65.00009f, 8.0f);
                pathInstancePath.lineTo(53.00009f, 8.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(12.000091f, 67.0f);
                pathInstancePath.lineTo(20.00009f, 67.0f);
                pathInstancePath.lineTo(20.00009f, 31.0f);
                pathInstancePath.lineTo(12.000091f, 31.0f);
                pathInstancePath.lineTo(12.000091f, 67.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(28.00009f, 67.0f);
                pathInstancePath.lineTo(36.00009f, 67.0f);
                pathInstancePath.lineTo(36.00009f, 31.0f);
                pathInstancePath.lineTo(28.00009f, 31.0f);
                pathInstancePath.lineTo(28.00009f, 67.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(45.00009f, 67.0f);
                pathInstancePath.lineTo(53.00009f, 67.0f);
                pathInstancePath.lineTo(53.00009f, 31.0f);
                pathInstancePath.lineTo(45.00009f, 31.0f);
                pathInstancePath.lineTo(45.00009f, 67.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(4.00009f, 68.0f);
                pathInstancePath.cubicTo(4.00009f, 74.53162f, 9.468924f, 80.0f, 16.00009f, 80.0f);
                pathInstancePath.lineTo(49.00009f, 80.0f);
                pathInstancePath.cubicTo(55.531708f, 80.0f, 61.00009f, 74.53162f, 61.00009f, 68.0f);
                pathInstancePath.lineTo(61.00009f, 23.0f);
                pathInstancePath.lineTo(4.00009f, 23.0f);
                pathInstancePath.lineTo(4.00009f, 68.0f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}

package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class sight_list_checkbox_unselected extends c {
    private final int width = 90;
    private final int height = 90;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 90;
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
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint2, looper);
                paintInstancePaint3.setStrokeWidth(1.0f);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                paintInstancePaint4.setStrokeWidth(3.0f);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(45.0f, 11.0f);
                pathInstancePath.cubicTo(63.225395f, 11.0f, 78.0f, 25.774603f, 78.0f, 44.0f);
                pathInstancePath.cubicTo(78.0f, 62.225395f, 63.225395f, 77.0f, 45.0f, 77.0f);
                pathInstancePath.cubicTo(26.774603f, 77.0f, 12.0f, 62.225395f, 12.0f, 44.0f);
                pathInstancePath.cubicTo(12.0f, 25.774603f, 26.774603f, 11.0f, 45.0f, 11.0f);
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
                float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 66.0f, 0.0f, 12.0f, 0.0f, 66.0f, 11.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray);
                WeChatSVGRenderC2Java.setLinearGradient(paintInstancePaint4, 0.5f, 0.0f, 0.5f, 1.0f, new int[]{-11019676, -5439996}, new float[]{0.0f, 1.0f}, matrixInstanceMatrix, 0);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}

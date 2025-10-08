package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class doodle_selected extends c {
    private final int width = 63;
    private final int height = 63;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 63;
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
                paintInstancePaint3.setColor(-14624737);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 0.70710677f, -0.70710677f, 31.39409f, 0.70710677f, 0.70710677f, -12.125177f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray);
                canvas.concat(matrixInstanceMatrix);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(25.405478f, 12.6148405f);
                pathInstancePath.lineTo(25.645857f, 54.121506f);
                pathInstancePath.lineTo(30.480642f, 63.385418f);
                pathInstancePath.lineTo(35.31543f, 54.121506f);
                pathInstancePath.lineTo(35.21498f, 12.6148405f);
                pathInstancePath.lineTo(25.405478f, 12.6148405f);
                pathInstancePath.close();
                pathInstancePath.moveTo(25.389639f, 9.879872f);
                pathInstancePath.lineTo(25.351372f, 3.272119f);
                pathInstancePath.cubicTo(25.341805f, 1.6204139f, 26.683146f, 0.28144225f, 28.343227f, 0.28144225f);
                pathInstancePath.lineTo(32.175957f, 0.28144225f);
                pathInstancePath.cubicTo(33.83788f, 0.28144225f, 35.188385f, 1.6257602f, 35.19237f, 3.272119f);
                pathInstancePath.lineTo(35.208363f, 9.879872f);
                pathInstancePath.lineTo(25.389639f, 9.879872f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}

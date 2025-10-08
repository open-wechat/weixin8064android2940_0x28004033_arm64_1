package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class collapse extends c {
    private final int width = 12;
    private final int height = 12;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 12;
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
                canvas.save();
                float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, -1.0f, 1.2246469E-16f, 12.0f, -1.2246469E-16f, -1.0f, 12.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray);
                canvas.concat(matrixInstanceMatrix);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(0.0f, 0.0f);
                pathInstancePath.lineTo(12.0f, 0.0f);
                pathInstancePath.lineTo(12.0f, 12.0f);
                pathInstancePath.lineTo(0.0f, 12.0f);
                pathInstancePath.lineTo(0.0f, 0.0f);
                pathInstancePath.close();
                canvas.save();
                float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, -1.8369701E-16f, -1.0f, 10.666667f, 1.0f, -1.8369701E-16f, 3.333333f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray2);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-436207616);
                float[] matrixFloatArray3 = c.setMatrixFloatArray(matrixFloatArray2, -1.0f, 1.2246469E-16f, 5.361044f, -1.2246469E-16f, -1.0f, 9.34036f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray3);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(5.058339f, 8.286594f);
                pathInstancePath2.lineTo(4.3512325f, 8.993701f);
                pathInstancePath2.lineTo(0.49863434f, 5.1411033f);
                pathInstancePath2.cubicTo(0.23855081f, 4.8810196f, 0.23624386f, 4.461648f, 0.49863434f, 4.1992574f);
                pathInstancePath2.lineTo(4.3512325f, 0.34665933f);
                pathInstancePath2.lineTo(5.058339f, 1.0537661f);
                pathInstancePath2.lineTo(1.441925f, 4.6701803f);
                pathInstancePath2.lineTo(5.058339f, 8.286594f);
                pathInstancePath2.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
                canvas.drawPath(pathInstancePath2, paintInstancePaint4);
                canvas.restore();
                canvas.restore();
                canvas.restore();
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}

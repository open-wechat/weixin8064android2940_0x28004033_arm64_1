package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class kinda_collect_main_savecode_success_icon extends c {
    private final int width = 56;
    private final int height = 56;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 56;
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
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-16268960);
                float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, -593.0f, 0.0f, 1.0f, -303.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 593.0f, 0.0f, 1.0f, 303.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray2);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(28.0f, 4.6666665f);
                pathInstancePath.cubicTo(40.886642f, 4.6666665f, 51.333332f, 15.113356f, 51.333332f, 28.0f);
                pathInstancePath.cubicTo(51.333332f, 40.886642f, 40.886642f, 51.333332f, 28.0f, 51.333332f);
                pathInstancePath.cubicTo(15.113356f, 51.333332f, 4.6666665f, 40.886642f, 4.6666665f, 28.0f);
                pathInstancePath.cubicTo(4.6666665f, 15.113356f, 15.113356f, 4.6666665f, 28.0f, 4.6666665f);
                pathInstancePath.close();
                pathInstancePath.moveTo(28.0f, 7.4666667f);
                pathInstancePath.cubicTo(16.659754f, 7.4666667f, 7.4666667f, 16.659754f, 7.4666667f, 28.0f);
                pathInstancePath.cubicTo(7.4666667f, 39.34025f, 16.659754f, 48.533333f, 28.0f, 48.533333f);
                pathInstancePath.cubicTo(39.34025f, 48.533333f, 48.533333f, 39.34025f, 48.533333f, 28.0f);
                pathInstancePath.cubicTo(48.533333f, 16.659754f, 39.34025f, 7.4666667f, 28.0f, 7.4666667f);
                pathInstancePath.close();
                pathInstancePath.moveTo(38.81909f, 20.416666f);
                pathInstancePath.lineTo(40.798992f, 22.396566f);
                pathInstancePath.lineTo(26.916246f, 36.27931f);
                pathInstancePath.cubicTo(26.005022f, 37.190533f, 24.527637f, 37.190533f, 23.616415f, 36.27931f);
                pathInstancePath.lineTo(16.333334f, 28.99623f);
                pathInstancePath.lineTo(18.313232f, 27.016329f);
                pathInstancePath.lineTo(25.26633f, 33.96943f);
                pathInstancePath.lineTo(38.81909f, 20.416666f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                canvas.restore();
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}

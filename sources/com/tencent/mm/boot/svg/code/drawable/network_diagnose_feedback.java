package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;
import v51.b;

/* loaded from: classes12.dex */
public class network_diagnose_feedback extends c {
    private final int width = 152;
    private final int height = b.CTRL_INDEX;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 152;
        }
        if (i16 == 1) {
            return b.CTRL_INDEX;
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint2, looper);
        paintInstancePaint3.setStrokeWidth(1.0f);
        canvas.save();
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 1.333333f, 0.0f, 1.0f, 2.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint4.setColor(-16777216);
        paintInstancePaint4.setStrokeWidth(4.0f);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(2.0f, 16.0f);
        pathInstancePath.cubicTo(2.0f, 8.268013f, 8.268013f, 2.0f, 16.0f, 2.0f);
        pathInstancePath.lineTo(133.33333f, 2.0f);
        pathInstancePath.cubicTo(141.0653f, 2.0f, 147.33333f, 8.268013f, 147.33333f, 16.0f);
        pathInstancePath.lineTo(147.33333f, 250.66666f);
        pathInstancePath.cubicTo(147.33333f, 258.39865f, 141.0653f, 264.66666f, 133.33333f, 264.66666f);
        pathInstancePath.lineTo(16.0f, 264.66666f);
        pathInstancePath.cubicTo(8.268013f, 264.66666f, 2.0f, 258.39865f, 2.0f, 250.66666f);
        pathInstancePath.lineTo(2.0f, 16.0f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint5.setColor(-16777216);
        paintInstancePaint5.setStrokeWidth(2.0f);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(11.666667f, 29.0f);
        pathInstancePath2.lineTo(11.666667f, 232.33333f);
        pathInstancePath2.lineTo(137.66667f, 232.33333f);
        pathInstancePath2.lineTo(137.66667f, 29.0f);
        pathInstancePath2.lineTo(11.666667f, 29.0f);
        pathInstancePath2.close();
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint6.setColor(-16777216);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(65.333336f, 13.333333f);
        pathInstancePath3.lineTo(85.333336f, 13.333333f);
        pathInstancePath3.lineTo(85.333336f, 17.333332f);
        pathInstancePath3.lineTo(65.333336f, 17.333332f);
        pathInstancePath3.lineTo(65.333336f, 13.333333f);
        pathInstancePath3.close();
        canvas.drawPath(pathInstancePath3, paintInstancePaint6);
        canvas.restore();
        canvas.restore();
        canvas.save();
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 42.666668f, 0.0f, 1.0f, 91.333336f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint7.setColor(-15028967);
        paintInstancePaint7.setStrokeWidth(3.0f);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(66.666664f, 33.744858f);
        pathInstancePath4.cubicTo(66.666664f, 14.923457f, 51.74321f, 0.0f, 32.92181f, 0.0f);
        pathInstancePath4.cubicTo(14.923457f, 0.0f, 0.0f, 14.923457f, 0.0f, 33.744858f);
        pathInstancePath4.cubicTo(0.0f, 51.74321f, 14.923457f, 66.666664f, 32.92181f, 66.666664f);
        pathInstancePath4.cubicTo(51.74321f, 66.666664f, 66.666664f, 51.74321f, 66.666664f, 33.744858f);
        pathInstancePath4.close();
        canvas.drawPath(pathInstancePath4, paintInstancePaint7);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint8 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint8.setColor(-15028967);
        Path pathInstancePath5 = c.instancePath(looper);
        pathInstancePath5.moveTo(16.874653f, 34.66012f);
        pathInstancePath5.lineTo(18.06757f, 33.036938f);
        pathInstancePath5.lineTo(18.06757f, 33.036938f);
        pathInstancePath5.cubicTo(18.28561f, 32.740253f, 18.702879f, 32.676502f, 18.999563f, 32.894543f);
        pathInstancePath5.cubicTo(19.003172f, 32.897194f, 19.006756f, 32.899883f, 19.010311f, 32.90261f);
        pathInstancePath5.lineTo(27.124714f, 39.121834f);
        pathInstancePath5.lineTo(27.124714f, 39.121834f);
        pathInstancePath5.cubicTo(27.619293f, 39.5009f, 28.310467f, 39.48685f, 28.789234f, 39.088f);
        pathInstancePath5.lineTo(49.794125f, 21.589226f);
        pathInstancePath5.lineTo(49.794125f, 21.589226f);
        pathInstancePath5.cubicTo(50.05779f, 21.369574f, 50.445126f, 21.385962f, 50.689293f, 21.6271f);
        pathInstancePath5.lineTo(51.706726f, 22.631914f);
        pathInstancePath5.lineTo(51.706726f, 22.631914f);
        pathInstancePath5.cubicTo(51.968697f, 22.890633f, 51.97133f, 23.312735f, 51.71261f, 23.574705f);
        pathInstancePath5.cubicTo(51.71039f, 23.576954f, 51.70815f, 23.579187f, 51.7059f, 23.581406f);
        pathInstancePath5.lineTo(28.928864f, 45.99741f);
        pathInstancePath5.lineTo(28.928864f, 45.99741f);
        pathInstancePath5.cubicTo(28.404022f, 46.51393f, 27.559828f, 46.507187f, 27.043306f, 45.982346f);
        pathInstancePath5.cubicTo(27.040442f, 45.979435f, 27.037592f, 45.976513f, 27.034756f, 45.973576f);
        pathInstancePath5.lineTo(16.932417f, 35.518158f);
        pathInstancePath5.lineTo(16.932417f, 35.518158f);
        pathInstancePath5.cubicTo(16.706604f, 35.284454f, 16.682201f, 34.92198f, 16.874653f, 34.66012f);
        pathInstancePath5.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath5, 2);
        canvas.drawPath(pathInstancePath5, paintInstancePaint8);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}

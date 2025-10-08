package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class file_float_ball_icon_key extends c {
    private final int width = 48;
    private final int height = 48;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 48;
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
        c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-14776843);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 0.0f);
        pathInstancePath.lineTo(48.0f, 0.0f);
        pathInstancePath.lineTo(48.0f, 48.0f);
        pathInstancePath.lineTo(0.0f, 48.0f);
        pathInstancePath.lineTo(0.0f, 0.0f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-1);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 14.0f, 0.0f, 1.0f, 15.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint4, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(5.4545455f, 18.595238f);
        pathInstancePath2.cubicTo(5.4545455f, 18.319096f, 5.678403f, 18.095238f, 5.9545455f, 18.095238f);
        pathInstancePath2.lineTo(14.045454f, 18.095238f);
        pathInstancePath2.cubicTo(14.321596f, 18.095238f, 14.545454f, 18.319096f, 14.545454f, 18.595238f);
        pathInstancePath2.lineTo(14.545454f, 18.595238f);
        pathInstancePath2.cubicTo(14.545454f, 18.87138f, 14.321596f, 19.095238f, 14.045454f, 19.095238f);
        pathInstancePath2.lineTo(5.9545455f, 19.095238f);
        pathInstancePath2.cubicTo(5.678403f, 19.095238f, 5.4545455f, 18.87138f, 5.4545455f, 18.595238f);
        pathInstancePath2.lineTo(5.4545455f, 18.595238f);
        pathInstancePath2.close();
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint4, looper);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(0.0f, 9.047619f);
        pathInstancePath3.lineTo(20.0f, 9.047619f);
        pathInstancePath3.lineTo(20.0f, 9.047619f);
        pathInstancePath3.cubicTo(20.0f, 10.046991f, 19.189848f, 10.857142f, 18.190475f, 10.857142f);
        pathInstancePath3.lineTo(1.8095238f, 10.857142f);
        pathInstancePath3.cubicTo(0.8101514f, 10.857142f, 1.2238782E-16f, 10.046991f, 0.0f, 9.047619f);
        pathInstancePath3.lineTo(0.0f, 9.047619f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
        canvas.drawPath(pathInstancePath3, paintInstancePaint6);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint4, looper);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(9.545455f, 10.0f);
        pathInstancePath4.cubicTo(9.545455f, 9.723858f, 9.769313f, 9.5f, 10.045455f, 9.5f);
        pathInstancePath4.lineTo(10.045455f, 9.5f);
        pathInstancePath4.cubicTo(10.321597f, 9.5f, 10.545455f, 9.723858f, 10.545455f, 10.0f);
        pathInstancePath4.lineTo(10.545455f, 18.047619f);
        pathInstancePath4.cubicTo(10.545455f, 18.323761f, 10.321597f, 18.547619f, 10.045455f, 18.547619f);
        pathInstancePath4.lineTo(10.045455f, 18.547619f);
        pathInstancePath4.cubicTo(9.769313f, 18.547619f, 9.545455f, 18.323761f, 9.545455f, 18.047619f);
        pathInstancePath4.lineTo(9.545455f, 10.0f);
        pathInstancePath4.close();
        canvas.drawPath(pathInstancePath4, paintInstancePaint7);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint8 = c.instancePaint(paintInstancePaint4, looper);
        Path pathInstancePath5 = c.instancePath(looper);
        pathInstancePath5.moveTo(3.2852273f, 0.0f);
        pathInstancePath5.lineTo(16.449621f, 4.440892E-16f);
        pathInstancePath5.cubicTo(16.883898f, -4.071179E-16f, 17.257532f, 0.3071576f, 17.341541f, 0.733232f);
        pathInstancePath5.lineTo(18.825758f, 8.26087f);
        pathInstancePath5.lineTo(0.90909094f, 8.26087f);
        pathInstancePath5.lineTo(2.3933082f, 0.733232f);
        pathInstancePath5.cubicTo(2.4773169f, 0.3071576f, 2.85095f, -5.8635835E-16f, 3.2852273f, -6.661338E-16f);
        pathInstancePath5.close();
        pathInstancePath5.moveTo(6.2489114f, 6.2734194f);
        pathInstancePath5.lineTo(8.430138f, 4.238125f);
        pathInstancePath5.lineTo(10.4210825f, 5.569347f);
        pathInstancePath5.cubicTo(10.5746155f, 5.6686063f, 10.7769165f, 5.6490107f, 10.903219f, 5.5225234f);
        pathInstancePath5.lineTo(13.67641f, 2.520652f);
        pathInstancePath5.lineTo(13.129231f, 1.9894394f);
        pathInstancePath5.lineTo(10.571503f, 4.773793f);
        pathInstancePath5.lineTo(8.613288f, 3.4425108f);
        pathInstancePath5.cubicTo(8.47233f, 3.3432245f, 8.279788f, 3.3628607f, 8.151994f, 3.4894264f);
        pathInstancePath5.lineTo(5.749195f, 5.7423906f);
        pathInstancePath5.lineTo(6.2489114f, 6.2734194f);
        pathInstancePath5.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath5, 2);
        canvas.drawPath(pathInstancePath5, paintInstancePaint8);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}

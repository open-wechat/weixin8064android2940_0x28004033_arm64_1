package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class location_cross_hair extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 24;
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
        paintInstancePaint3.setColor(-16777216);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 2.0f, 0.0f, 1.0f, 2.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(20.0f, 9.285714f);
        pathInstancePath.lineTo(18.535715f, 9.285714f);
        pathInstancePath.cubicTo(18.196428f, 5.125f, 14.875f, 1.8035715f, 10.714286f, 1.4642857f);
        pathInstancePath.lineTo(10.714286f, 0.0f);
        pathInstancePath.lineTo(9.285714f, 0.0f);
        pathInstancePath.lineTo(9.285714f, 1.4642857f);
        pathInstancePath.cubicTo(5.125f, 1.8035715f, 1.8035715f, 5.125f, 1.4642857f, 9.285714f);
        pathInstancePath.lineTo(0.0f, 9.285714f);
        pathInstancePath.lineTo(0.0f, 10.714286f);
        pathInstancePath.lineTo(1.4642857f, 10.714286f);
        pathInstancePath.cubicTo(1.8035715f, 14.875f, 5.125f, 18.196428f, 9.285714f, 18.535715f);
        pathInstancePath.lineTo(9.285714f, 20.0f);
        pathInstancePath.lineTo(10.714286f, 20.0f);
        pathInstancePath.lineTo(10.714286f, 18.535715f);
        pathInstancePath.cubicTo(14.875f, 18.196428f, 18.196428f, 14.875f, 18.535715f, 10.714286f);
        pathInstancePath.lineTo(20.0f, 10.714286f);
        pathInstancePath.lineTo(20.0f, 9.285714f);
        pathInstancePath.close();
        pathInstancePath.moveTo(10.0f, 17.142857f);
        pathInstancePath.cubicTo(6.053571f, 17.142857f, 2.857143f, 13.946428f, 2.857143f, 10.0f);
        pathInstancePath.cubicTo(2.857143f, 6.053571f, 6.053571f, 2.857143f, 10.0f, 2.857143f);
        pathInstancePath.cubicTo(13.946428f, 2.857143f, 17.142857f, 6.053571f, 17.142857f, 10.0f);
        pathInstancePath.cubicTo(17.142857f, 13.946428f, 13.946428f, 17.142857f, 10.0f, 17.142857f);
        pathInstancePath.close();
        pathInstancePath.moveTo(12.857142f, 10.0f);
        pathInstancePath.cubicTo(12.857142f, 11.571428f, 11.571428f, 12.857142f, 10.0f, 12.857142f);
        pathInstancePath.cubicTo(8.428572f, 12.857142f, 7.142857f, 11.571428f, 7.142857f, 10.0f);
        pathInstancePath.cubicTo(7.142857f, 8.428572f, 8.428572f, 7.142857f, 10.0f, 7.142857f);
        pathInstancePath.cubicTo(11.571428f, 7.142857f, 12.857142f, 8.428572f, 12.857142f, 10.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.restore();
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(0.0f, 0.0f);
        pathInstancePath2.lineTo(24.0f, 0.0f);
        pathInstancePath2.lineTo(24.0f, 24.0f);
        pathInstancePath2.lineTo(0.0f, 24.0f);
        pathInstancePath2.lineTo(0.0f, 0.0f);
        pathInstancePath2.close();
        c.done(looper);
        return 0;
    }
}

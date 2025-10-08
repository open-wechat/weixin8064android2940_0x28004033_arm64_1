package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class download_loading_dark extends c {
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
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, -300.0f, 0.0f, 1.0f, -145.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 80.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray3 = c.setMatrixFloatArray(matrixFloatArray2, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 40.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray3);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray4 = c.setMatrixFloatArray(matrixFloatArray3, -1.0f, -1.2246469E-16f, 336.0f, 1.2246469E-16f, -1.0f, 61.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray4);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray5 = c.setMatrixFloatArray(matrixFloatArray4, 1.0f, 0.0f, 12.0f, 0.0f, -1.0f, 36.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray5);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(436207615);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(12.0f, 0.0f);
        pathInstancePath.cubicTo(18.627417f, 0.0f, 24.0f, 5.372583f, 24.0f, 12.0f);
        pathInstancePath.cubicTo(24.0f, 18.627417f, 18.627417f, 24.0f, 12.0f, 24.0f);
        pathInstancePath.cubicTo(5.372583f, 24.0f, 0.0f, 18.627417f, 0.0f, 12.0f);
        pathInstancePath.cubicTo(0.0f, 5.372583f, 5.372583f, 0.0f, 12.0f, 0.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(12.0f, 2.0f);
        pathInstancePath.cubicTo(6.4771523f, 2.0f, 2.0f, 6.4771523f, 2.0f, 12.0f);
        pathInstancePath.cubicTo(2.0f, 17.522848f, 6.4771523f, 22.0f, 12.0f, 22.0f);
        pathInstancePath.cubicTo(17.522848f, 22.0f, 22.0f, 17.522848f, 22.0f, 12.0f);
        pathInstancePath.cubicTo(22.0f, 6.4771523f, 17.522848f, 2.0f, 12.0f, 2.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16268960);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(23.0f, 11.0f);
        pathInstancePath2.cubicTo(23.552284f, 11.0f, 24.0f, 11.447716f, 24.0f, 12.0f);
        pathInstancePath2.lineTo(24.0f, 12.0f);
        pathInstancePath2.lineTo(24.0f, 12.0f);
        pathInstancePath2.cubicTo(24.0f, 18.601927f, 18.668665f, 23.958654f, 12.076414f, 23.999762f);
        pathInstancePath2.lineTo(12.017f, 23.999f);
        pathInstancePath2.lineTo(12.0f, 24.0f);
        pathInstancePath2.cubicTo(11.4871645f, 24.0f, 11.064493f, 23.61396f, 11.006728f, 23.116621f);
        pathInstancePath2.lineTo(11.0f, 23.0f);
        pathInstancePath2.cubicTo(11.0f, 22.447716f, 11.447716f, 22.0f, 12.0f, 22.0f);
        pathInstancePath2.lineTo(12.0f, 22.0f);
        pathInstancePath2.cubicTo(17.522848f, 22.0f, 22.0f, 17.522848f, 22.0f, 12.0f);
        pathInstancePath2.lineTo(22.0f, 11.999f);
        pathInstancePath2.lineTo(22.006727f, 11.883379f);
        pathInstancePath2.cubicTo(22.06005f, 11.424297f, 22.424297f, 11.060049f, 22.883379f, 11.006728f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.restore();
        canvas.restore();
        canvas.restore();
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}

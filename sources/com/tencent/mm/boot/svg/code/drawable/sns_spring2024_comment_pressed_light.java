package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class sns_spring2024_comment_pressed_light extends c {
    private final int width = 32;
    private final int height = 20;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 32;
        }
        if (i16 == 1) {
            return 20;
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
        Paint paintInstancePaint3 = c.instancePaint(looper);
        paintInstancePaint3.setFlags(385);
        paintInstancePaint3.setStyle(Paint.Style.FILL);
        Paint paintInstancePaint4 = c.instancePaint(looper);
        paintInstancePaint4.setFlags(385);
        paintInstancePaint4.setStyle(Paint.Style.STROKE);
        paintInstancePaint3.setColor(-16777216);
        paintInstancePaint4.setStrokeWidth(1.0f);
        paintInstancePaint4.setStrokeCap(Paint.Cap.BUTT);
        paintInstancePaint4.setStrokeJoin(Paint.Join.MITER);
        paintInstancePaint4.setStrokeMiter(4.0f);
        paintInstancePaint4.setPathEffect(null);
        Path pathInstancePath = c.instancePath(looper);
        c.instancePaint(paintInstancePaint3, looper).setColor(-1);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(0.0f, 0.0f);
        pathInstancePath2.lineTo(32.0f, 0.0f);
        pathInstancePath2.lineTo(32.0f, 20.0f);
        pathInstancePath2.lineTo(0.0f, 20.0f);
        pathInstancePath2.lineTo(0.0f, 0.0f);
        pathInstancePath2.close();
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        WeChatSVGRenderC2Java.addPath(pathInstancePath, matrixInstanceMatrix, pathInstancePath2, true);
        canvas.clipPath(pathInstancePath);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(0.0f, 4.0f);
        pathInstancePath3.cubicTo(0.0f, 1.7908609f, 1.7908609f, 0.0f, 4.0f, 0.0f);
        pathInstancePath3.lineTo(28.0f, 0.0f);
        pathInstancePath3.cubicTo(30.209139f, 0.0f, 32.0f, 1.7908609f, 32.0f, 4.0f);
        pathInstancePath3.lineTo(32.0f, 16.0f);
        pathInstancePath3.cubicTo(32.0f, 18.209139f, 30.209139f, 20.0f, 28.0f, 20.0f);
        pathInstancePath3.lineTo(4.0f, 20.0f);
        pathInstancePath3.cubicTo(1.7908609f, 20.0f, 0.0f, 18.209139f, 0.0f, 16.0f);
        pathInstancePath3.lineTo(0.0f, 4.0f);
        pathInstancePath3.close();
        Paint paintInstancePaint6 = c.instancePaint(looper);
        paintInstancePaint6.setFlags(385);
        paintInstancePaint6.setStyle(Paint.Style.FILL);
        Paint paintInstancePaint7 = c.instancePaint(looper);
        paintInstancePaint7.setFlags(385);
        paintInstancePaint7.setStyle(Paint.Style.STROKE);
        paintInstancePaint6.setColor(-16777216);
        paintInstancePaint7.setStrokeWidth(1.0f);
        paintInstancePaint7.setStrokeCap(Paint.Cap.BUTT);
        paintInstancePaint7.setStrokeJoin(Paint.Join.MITER);
        paintInstancePaint7.setStrokeMiter(4.0f);
        paintInstancePaint7.setPathEffect(null);
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        WeChatSVGRenderC2Java.setLinearGradient(paintInstancePaint5, 16.0f, 0.0f, 16.0f, 20.0f, new int[]{-329744, -330522}, new float[]{0.0f, 1.0f}, matrixInstanceMatrix, 0);
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint8 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint8.setColor(-4220842);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(12.0f, 12.0f);
        pathInstancePath4.cubicTo(13.1046f, 12.0f, 14.0f, 11.1046f, 14.0f, 10.0f);
        pathInstancePath4.cubicTo(14.0f, 8.89543f, 13.1046f, 8.0f, 12.0f, 8.0f);
        pathInstancePath4.cubicTo(10.8954f, 8.0f, 10.0f, 8.89543f, 10.0f, 10.0f);
        pathInstancePath4.cubicTo(10.0f, 11.1046f, 10.8954f, 12.0f, 12.0f, 12.0f);
        pathInstancePath4.close();
        pathInstancePath4.moveTo(20.0f, 12.0f);
        pathInstancePath4.cubicTo(21.1046f, 12.0f, 22.0f, 11.1046f, 22.0f, 10.0f);
        pathInstancePath4.cubicTo(22.0f, 8.89543f, 21.1046f, 8.0f, 20.0f, 8.0f);
        pathInstancePath4.cubicTo(18.8954f, 8.0f, 18.0f, 8.89543f, 18.0f, 10.0f);
        pathInstancePath4.cubicTo(18.0f, 11.1046f, 18.8954f, 12.0f, 20.0f, 12.0f);
        pathInstancePath4.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath4, 2);
        canvas.drawPath(pathInstancePath4, paintInstancePaint8);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint9 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint9.setColor(419430400);
        Path pathInstancePath5 = c.instancePath(looper);
        pathInstancePath5.moveTo(0.0f, 4.0f);
        pathInstancePath5.cubicTo(0.0f, 1.7908609f, 1.7908609f, 0.0f, 4.0f, 0.0f);
        pathInstancePath5.lineTo(28.0f, 0.0f);
        pathInstancePath5.cubicTo(30.209139f, 0.0f, 32.0f, 1.7908609f, 32.0f, 4.0f);
        pathInstancePath5.lineTo(32.0f, 16.0f);
        pathInstancePath5.cubicTo(32.0f, 18.209139f, 30.209139f, 20.0f, 28.0f, 20.0f);
        pathInstancePath5.lineTo(4.0f, 20.0f);
        pathInstancePath5.cubicTo(1.7908609f, 20.0f, 0.0f, 18.209139f, 0.0f, 16.0f);
        pathInstancePath5.lineTo(0.0f, 4.0f);
        pathInstancePath5.close();
        canvas.drawPath(pathInstancePath5, paintInstancePaint9);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}

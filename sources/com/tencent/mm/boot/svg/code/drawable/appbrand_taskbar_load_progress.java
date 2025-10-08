package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class appbrand_taskbar_load_progress extends c {
    private final int width = 16;
    private final int height = 16;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 16;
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
        pathInstancePath2.lineTo(12.0f, 0.0f);
        pathInstancePath2.lineTo(12.0f, 12.0f);
        pathInstancePath2.lineTo(0.0f, 12.0f);
        pathInstancePath2.lineTo(0.0f, 0.0f);
        pathInstancePath2.close();
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 2.0f, 0.0f, 1.0f, 2.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        WeChatSVGRenderC2Java.addPath(pathInstancePath, matrixInstanceMatrix, pathInstancePath2, true);
        canvas.clipPath(pathInstancePath);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(14.0f, 8.0f);
        pathInstancePath3.cubicTo(14.0f, 11.3137f, 11.3137f, 14.0f, 8.0f, 14.0f);
        pathInstancePath3.lineTo(8.0f, 12.95f);
        pathInstancePath3.cubicTo(10.7338f, 12.95f, 12.95f, 10.7338f, 12.95f, 8.0f);
        pathInstancePath3.cubicTo(12.95f, 5.26619f, 10.7338f, 3.05f, 8.0f, 3.05f);
        pathInstancePath3.lineTo(8.0f, 2.0f);
        pathInstancePath3.cubicTo(11.3137f, 2.0f, 14.0f, 4.68629f, 14.0f, 8.0f);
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
        WeChatSVGRenderC2Java.setLinearGradient(paintInstancePaint5, 8.0f, 3.05f, 8.0f, 12.875f, new int[]{6316128, 1281384544}, new float[]{0.0f, 1.0f}, matrixInstanceMatrix, 0);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 1);
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint8 = c.instancePaint(paintInstancePaint, looper);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(8.0f, 12.95f);
        pathInstancePath4.lineTo(8.0f, 14.0f);
        pathInstancePath4.cubicTo(4.68629f, 14.0f, 2.0f, 11.3137f, 2.0f, 8.0f);
        pathInstancePath4.cubicTo(2.0f, 4.68629f, 4.68629f, 2.0f, 8.0f, 2.0f);
        pathInstancePath4.cubicTo(8.28995f, 2.0f, 8.525f, 2.23505f, 8.525f, 2.525f);
        pathInstancePath4.cubicTo(8.525f, 2.81495f, 8.28995f, 3.05f, 8.0f, 3.05f);
        pathInstancePath4.cubicTo(5.26619f, 3.05f, 3.05f, 5.26619f, 3.05f, 8.0f);
        pathInstancePath4.cubicTo(3.05f, 10.7338f, 5.26619f, 12.95f, 8.0f, 12.95f);
        pathInstancePath4.close();
        Paint paintInstancePaint9 = c.instancePaint(looper);
        paintInstancePaint9.setFlags(385);
        paintInstancePaint9.setStyle(Paint.Style.FILL);
        Paint paintInstancePaint10 = c.instancePaint(looper);
        paintInstancePaint10.setFlags(385);
        paintInstancePaint10.setStyle(Paint.Style.STROKE);
        paintInstancePaint9.setColor(-16777216);
        paintInstancePaint10.setStrokeWidth(1.0f);
        paintInstancePaint10.setStrokeCap(Paint.Cap.BUTT);
        paintInstancePaint10.setStrokeJoin(Paint.Join.MITER);
        paintInstancePaint10.setStrokeMiter(4.0f);
        paintInstancePaint10.setPathEffect(null);
        float[] matrixFloatArray3 = c.setMatrixFloatArray(matrixFloatArray2, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray3);
        WeChatSVGRenderC2Java.setLinearGradient(paintInstancePaint8, 8.0f, 3.05f, 8.0f, 12.95f, new int[]{-10461088, 1281384544}, new float[]{0.0f, 1.0f}, matrixInstanceMatrix, 0);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath4, 1);
        canvas.drawPath(pathInstancePath4, paintInstancePaint8);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}

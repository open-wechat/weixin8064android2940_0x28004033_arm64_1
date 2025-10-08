package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_pay_transfer extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
        }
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
            paintInstancePaint3.setColor(-16777216);
            float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 12.0f, 0.0f, 1.0f, 15.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(46.5f, 25.5f);
            pathInstancePath.cubicTo(47.328426f, 25.5f, 48.0f, 26.171574f, 48.0f, 27.0f);
            pathInstancePath.cubicTo(48.0f, 27.43211f, 47.813652f, 27.84323f, 47.488693f, 28.128046f);
            pathInstancePath.lineTo(32.69047f, 41.098175f);
            pathInstancePath.cubicTo(32.19207f, 41.535007f, 31.433912f, 41.485096f, 30.99708f, 40.986694f);
            pathInstancePath.cubicTo(30.636261f, 40.57502f, 30.599783f, 39.971336f, 30.908403f, 39.51921f);
            pathInstancePath.lineTo(37.406178f, 30.0f);
            pathInstancePath.lineTo(-0.003277817f, 30.0f);
            pathInstancePath.lineTo(-0.003277817f, 25.5f);
            pathInstancePath.lineTo(46.5f, 25.5f);
            pathInstancePath.close();
            pathInstancePath.moveTo(16.999641f, 1.0133055f);
            pathInstancePath.cubicTo(17.36046f, 1.4249806f, 17.39694f, 2.028662f, 17.08832f, 2.4807901f);
            pathInstancePath.lineTo(10.590546f, 12.0f);
            pathInstancePath.lineTo(48.0f, 12.0f);
            pathInstancePath.lineTo(48.0f, 16.5f);
            pathInstancePath.lineTo(1.4967222f, 16.5f);
            pathInstancePath.cubicTo(0.6682951f, 16.5f, -0.003277817f, 15.828427f, -0.003277817f, 15.0f);
            pathInstancePath.cubicTo(-0.003277817f, 14.56789f, 0.18306966f, 14.156771f, 0.5080293f, 13.871955f);
            pathInstancePath.lineTo(15.306251f, 0.9018236f);
            pathInstancePath.cubicTo(15.804652f, 0.4649916f, 16.562809f, 0.5149038f, 16.999641f, 1.0133055f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}

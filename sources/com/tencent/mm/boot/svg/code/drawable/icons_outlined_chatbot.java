package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_chatbot extends c {
    private final int width = 32;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 32;
        }
        if (i16 == 1) {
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
        pathInstancePath2.lineTo(32.0f, 24.0f);
        pathInstancePath2.lineTo(0.0f, 24.0f);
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
        paintInstancePaint5.setColor(855638016);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(0.0f, 5.0f);
        pathInstancePath3.cubicTo(0.0f, 2.2385762f, 2.2385762f, 0.0f, 5.0f, 0.0f);
        pathInstancePath3.lineTo(27.0f, 0.0f);
        pathInstancePath3.cubicTo(29.761423f, 0.0f, 32.0f, 2.2385762f, 32.0f, 5.0f);
        pathInstancePath3.lineTo(32.0f, 19.0f);
        pathInstancePath3.cubicTo(32.0f, 21.761423f, 29.761423f, 24.0f, 27.0f, 24.0f);
        pathInstancePath3.lineTo(5.0f, 24.0f);
        pathInstancePath3.cubicTo(2.2385762f, 24.0f, 0.0f, 21.761423f, 0.0f, 19.0f);
        pathInstancePath3.lineTo(0.0f, 5.0f);
        pathInstancePath3.close();
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint6.setColor(-1);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(23.601f, 5.59999f);
        pathInstancePath4.lineTo(21.5645f, 5.59999f);
        pathInstancePath4.lineTo(21.5645f, 19.064f);
        pathInstancePath4.lineTo(23.601f, 19.064f);
        pathInstancePath4.lineTo(23.601f, 5.59999f);
        pathInstancePath4.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath4, 1);
        canvas.drawPath(pathInstancePath4, paintInstancePaint6);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint7.setColor(-1);
        Path pathInstancePath5 = c.instancePath(looper);
        pathInstancePath5.moveTo(13.8238f, 5.60001f);
        pathInstancePath5.lineTo(11.4855f, 5.60001f);
        pathInstancePath5.lineTo(6.2998f, 19.064f);
        pathInstancePath5.lineTo(8.48723f, 19.064f);
        pathInstancePath5.lineTo(9.75066f, 15.5943f);
        pathInstancePath5.lineTo(15.5398f, 15.5943f);
        pathInstancePath5.lineTo(16.8032f, 19.064f);
        pathInstancePath5.lineTo(19.0095f, 19.064f);
        pathInstancePath5.lineTo(13.8238f, 5.60001f);
        pathInstancePath5.close();
        pathInstancePath5.moveTo(14.9175f, 13.8971f);
        pathInstancePath5.lineTo(10.3729f, 13.8971f);
        pathInstancePath5.lineTo(12.6169f, 7.80629f);
        pathInstancePath5.lineTo(12.6924f, 7.80629f);
        pathInstancePath5.lineTo(14.9175f, 13.8971f);
        pathInstancePath5.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath5, 2);
        canvas.drawPath(pathInstancePath5, paintInstancePaint7);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}

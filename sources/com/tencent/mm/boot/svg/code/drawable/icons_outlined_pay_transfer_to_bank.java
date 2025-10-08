package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_pay_transfer_to_bank extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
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
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 6.0f, 0.0f, 1.0f, 12.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16777216);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(58.5f, 34.5f);
        pathInstancePath.cubicTo(59.328426f, 34.5f, 60.0f, 35.171574f, 60.0f, 36.0f);
        pathInstancePath.cubicTo(60.0f, 36.43211f, 59.813652f, 36.84323f, 59.488693f, 37.128044f);
        pathInstancePath.lineTo(44.69047f, 50.098175f);
        pathInstancePath.cubicTo(44.19207f, 50.535007f, 43.433914f, 50.485096f, 42.99708f, 49.986694f);
        pathInstancePath.cubicTo(42.63626f, 49.57502f, 42.59978f, 48.971336f, 42.9084f, 48.51921f);
        pathInstancePath.lineTo(50.31f, 38.1f);
        pathInstancePath.lineTo(23.996721f, 38.1f);
        pathInstancePath.lineTo(23.996721f, 34.5f);
        pathInstancePath.lineTo(58.5f, 34.5f);
        pathInstancePath.close();
        pathInstancePath.moveTo(57.02459f, 0.0f);
        pathInstancePath.cubicTo(58.667866f, 0.0f, 60.0f, 1.3338926f, 60.0f, 3.002615f);
        pathInstancePath.lineTo(60.0f, 18.0f);
        pathInstancePath.lineTo(56.399f, 18.0f);
        pathInstancePath.lineTo(56.4f, 3.6f);
        pathInstancePath.lineTo(3.6f, 3.6f);
        pathInstancePath.lineTo(3.6f, 44.4f);
        pathInstancePath.lineTo(36.0f, 44.4f);
        pathInstancePath.lineTo(36.0f, 48.0f);
        pathInstancePath.lineTo(2.9754093f, 48.0f);
        pathInstancePath.cubicTo(1.3321362f, 48.0f, 0.0f, 46.666107f, 0.0f, 44.997383f);
        pathInstancePath.lineTo(0.0f, 3.002615f);
        pathInstancePath.cubicTo(0.0f, 1.3443165f, 1.3659167f, 0.0f, 2.9754093f, 0.0f);
        pathInstancePath.lineTo(57.02459f, 0.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(40.99964f, 13.013306f);
        pathInstancePath.cubicTo(41.360462f, 13.42498f, 41.39694f, 14.028662f, 41.088318f, 14.48079f);
        pathInstancePath.lineTo(33.69f, 24.9f);
        pathInstancePath.lineTo(60.0f, 24.9f);
        pathInstancePath.lineTo(60.0f, 28.5f);
        pathInstancePath.lineTo(25.496721f, 28.5f);
        pathInstancePath.cubicTo(24.668295f, 28.5f, 23.996721f, 27.828426f, 23.996721f, 27.0f);
        pathInstancePath.cubicTo(23.996721f, 26.56789f, 24.18307f, 26.15677f, 24.50803f, 25.871954f);
        pathInstancePath.lineTo(39.30625f, 12.901824f);
        pathInstancePath.cubicTo(39.804653f, 12.464992f, 40.56281f, 12.514904f, 40.99964f, 13.013306f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}

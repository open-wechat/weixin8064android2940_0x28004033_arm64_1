package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class app_brand_menu_copy_path extends c {
    private final int width = 32;
    private final int height = 32;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 32;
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
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, -77.0f, 0.0f, 1.0f, -93.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 77.0f, 0.0f, 1.0f, 93.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(13.866667f, 4.0f);
        pathInstancePath.lineTo(5.866667f, 26.666666f);
        pathInstancePath.lineTo(4.0f, 26.666666f);
        pathInstancePath.lineTo(12.0f, 4.0f);
        pathInstancePath.lineTo(13.866667f, 4.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(12.8f, 24.0f);
        pathInstancePath.cubicTo(13.53638f, 24.0f, 14.133333f, 24.596954f, 14.133333f, 25.333334f);
        pathInstancePath.cubicTo(14.133333f, 26.069714f, 13.53638f, 26.666666f, 12.8f, 26.666666f);
        pathInstancePath.cubicTo(12.063621f, 26.666666f, 11.466667f, 26.069714f, 11.466667f, 25.333334f);
        pathInstancePath.cubicTo(11.466667f, 24.596954f, 12.063621f, 24.0f, 12.8f, 24.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(19.733334f, 24.0f);
        pathInstancePath.cubicTo(20.469713f, 24.0f, 21.066668f, 24.596954f, 21.066668f, 25.333334f);
        pathInstancePath.cubicTo(21.066668f, 26.069714f, 20.469713f, 26.666666f, 19.733334f, 26.666666f);
        pathInstancePath.cubicTo(18.996954f, 26.666666f, 18.4f, 26.069714f, 18.4f, 25.333334f);
        pathInstancePath.cubicTo(18.4f, 24.596954f, 18.996954f, 24.0f, 19.733334f, 24.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(26.666666f, 24.0f);
        pathInstancePath.cubicTo(27.403046f, 24.0f, 28.0f, 24.596954f, 28.0f, 25.333334f);
        pathInstancePath.cubicTo(28.0f, 26.069714f, 27.403046f, 26.666666f, 26.666666f, 26.666666f);
        pathInstancePath.cubicTo(25.930286f, 26.666666f, 25.333334f, 26.069714f, 25.333334f, 25.333334f);
        pathInstancePath.cubicTo(25.333334f, 24.596954f, 25.930286f, 24.0f, 26.666666f, 24.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}

package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_music_follow_topic_pause_icon extends c {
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint2, looper);
        paintInstancePaint3.setStrokeWidth(1.0f);
        canvas.save();
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, -580.0f, 0.0f, 1.0f, -160.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 66.0f, 0.0f, 1.0f, 70.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray3 = c.setMatrixFloatArray(matrixFloatArray2, 1.0f, 0.0f, 514.0f, 0.0f, 1.0f, 90.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray3);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint4.setColor(-16777216);
        paintInstancePaint4.setStrokeWidth(0.8f);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(12.0f, 0.39999962f);
        pathInstancePath.cubicTo(18.406504f, 0.39999962f, 23.6f, 5.5934963f, 23.6f, 12.0f);
        pathInstancePath.cubicTo(23.6f, 18.406504f, 18.406504f, 23.6f, 12.0f, 23.6f);
        pathInstancePath.cubicTo(5.5934963f, 23.6f, 0.39999962f, 18.406504f, 0.39999962f, 12.0f);
        pathInstancePath.cubicTo(0.39999962f, 5.5934963f, 5.5934963f, 0.39999962f, 12.0f, 0.39999962f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-436207616);
        float[] matrixFloatArray4 = c.setMatrixFloatArray(matrixFloatArray3, 1.0f, 0.0f, 5.5f, 0.0f, 1.0f, 5.5f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray4);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint5, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(3.5208333f, 2.4375f);
        pathInstancePath2.lineTo(4.6041665f, 2.4375f);
        pathInstancePath2.cubicTo(4.903321f, 2.4375f, 5.1458335f, 2.6800125f, 5.1458335f, 2.9791667f);
        pathInstancePath2.lineTo(5.1458335f, 10.020833f);
        pathInstancePath2.cubicTo(5.1458335f, 10.319987f, 4.903321f, 10.5625f, 4.6041665f, 10.5625f);
        pathInstancePath2.lineTo(3.5208333f, 10.5625f);
        pathInstancePath2.cubicTo(3.221679f, 10.5625f, 2.9791667f, 10.319987f, 2.9791667f, 10.020833f);
        pathInstancePath2.lineTo(2.9791667f, 2.9791667f);
        pathInstancePath2.cubicTo(2.9791667f, 2.6800125f, 3.221679f, 2.4375f, 3.5208333f, 2.4375f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(8.395833f, 2.4375f);
        pathInstancePath2.lineTo(9.479167f, 2.4375f);
        pathInstancePath2.cubicTo(9.778321f, 2.4375f, 10.020833f, 2.6800125f, 10.020833f, 2.9791667f);
        pathInstancePath2.lineTo(10.020833f, 10.020833f);
        pathInstancePath2.cubicTo(10.020833f, 10.319987f, 9.778321f, 10.5625f, 9.479167f, 10.5625f);
        pathInstancePath2.lineTo(8.395833f, 10.5625f);
        pathInstancePath2.cubicTo(8.096679f, 10.5625f, 7.8541665f, 10.319987f, 7.8541665f, 10.020833f);
        pathInstancePath2.lineTo(7.8541665f, 2.9791667f);
        pathInstancePath2.cubicTo(7.8541665f, 2.6800125f, 8.096679f, 2.4375f, 8.395833f, 2.4375f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint6);
        canvas.restore();
        canvas.restore();
        canvas.restore();
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}

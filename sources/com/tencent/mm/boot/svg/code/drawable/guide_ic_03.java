package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class guide_ic_03 extends c {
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
        canvas.saveLayerAlpha(null, 38, 31);
        canvas.save();
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, -287.0f, 0.0f, 1.0f, -610.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 287.0f, 0.0f, 1.0f, 610.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 0.0f);
        pathInstancePath.lineTo(48.0f, 0.0f);
        pathInstancePath.lineTo(48.0f, 48.0f);
        pathInstancePath.lineTo(0.0f, 48.0f);
        pathInstancePath.lineTo(0.0f, 0.0f);
        pathInstancePath.close();
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-436207616);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(24.0f, 4.0f);
        pathInstancePath2.cubicTo(35.045696f, 4.0f, 44.0f, 12.954305f, 44.0f, 24.0f);
        pathInstancePath2.cubicTo(44.0f, 35.045696f, 35.045696f, 44.0f, 24.0f, 44.0f);
        pathInstancePath2.cubicTo(12.954305f, 44.0f, 4.0f, 35.045696f, 4.0f, 24.0f);
        pathInstancePath2.cubicTo(4.0f, 12.954305f, 12.954305f, 4.0f, 24.0f, 4.0f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(24.0f, 6.4f);
        pathInstancePath2.cubicTo(14.279788f, 6.4f, 6.4f, 14.279788f, 6.4f, 24.0f);
        pathInstancePath2.cubicTo(6.4f, 33.72021f, 14.279788f, 41.6f, 24.0f, 41.6f);
        pathInstancePath2.cubicTo(33.72021f, 41.6f, 41.6f, 33.72021f, 41.6f, 24.0f);
        pathInstancePath2.cubicTo(41.6f, 14.279788f, 33.72021f, 6.4f, 24.0f, 6.4f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(24.433197f, 22.980652f);
        pathInstancePath2.cubicTo(26.967815f, 22.980652f, 29.414766f, 23.60272f, 31.600103f, 24.773226f);
        pathInstancePath2.lineTo(31.817759f, 24.892101f);
        pathInstancePath2.lineTo(30.650215f, 26.988966f);
        pathInstancePath2.cubicTo(28.765032f, 25.939287f, 26.64102f, 25.380651f, 24.433197f, 25.380651f);
        pathInstancePath2.cubicTo(22.158596f, 25.380651f, 19.973698f, 25.973795f, 18.049559f, 27.083376f);
        pathInstancePath2.lineTo(17.851448f, 27.2f);
        pathInstancePath2.lineTo(16.615438f, 25.14275f);
        pathInstancePath2.cubicTo(18.957834f, 23.735424f, 21.64163f, 22.980652f, 24.433197f, 22.980652f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(17.0f, 11.8f);
        pathInstancePath2.cubicTo(18.656855f, 11.8f, 20.0f, 13.143146f, 20.0f, 14.8f);
        pathInstancePath2.cubicTo(20.0f, 16.456854f, 18.656855f, 17.8f, 17.0f, 17.8f);
        pathInstancePath2.cubicTo(15.343145f, 17.8f, 14.0f, 16.456854f, 14.0f, 14.8f);
        pathInstancePath2.cubicTo(14.0f, 13.143146f, 15.343145f, 11.8f, 17.0f, 11.8f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(31.0f, 11.8f);
        pathInstancePath2.cubicTo(32.656853f, 11.8f, 34.0f, 13.143146f, 34.0f, 14.8f);
        pathInstancePath2.cubicTo(34.0f, 16.456854f, 32.656853f, 17.8f, 31.0f, 17.8f);
        pathInstancePath2.cubicTo(29.343145f, 17.8f, 28.0f, 16.456854f, 28.0f, 14.8f);
        pathInstancePath2.cubicTo(28.0f, 13.143146f, 29.343145f, 11.8f, 31.0f, 11.8f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint3);
        canvas.restore();
        canvas.restore();
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}

package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class status_accountkey extends c {
    private final int width = 46;
    private final int height = 46;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 46;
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-12206054);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(21.72f, 0.0f);
        pathInstancePath.lineTo(24.06f, 0.0f);
        pathInstancePath.cubicTo(35.45f, 0.38f, 45.34f, 10.09f, 46.0f, 21.46f);
        pathInstancePath.lineTo(46.0f, 24.3f);
        pathInstancePath.cubicTo(45.5f, 35.7f, 35.65f, 45.5f, 24.26f, 46.0f);
        pathInstancePath.lineTo(21.93f, 46.0f);
        pathInstancePath.cubicTo(10.47f, 45.63f, 0.54f, 35.78f, 0.0f, 24.34f);
        pathInstancePath.lineTo(0.0f, 21.82f);
        pathInstancePath.cubicTo(0.44f, 10.39f, 10.3f, 0.51f, 21.72f, 0.0f);
        pathInstancePath.lineTo(21.72f, 0.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(17.58f, 13.59f);
        pathInstancePath.cubicTo(15.96f, 15.34f, 16.17f, 17.82f, 15.82f, 20.0f);
        pathInstancePath.lineTo(12.99f, 20.0f);
        pathInstancePath.cubicTo(13.0f, 24.34f, 13.0f, 28.67f, 13.0f, 33.0f);
        pathInstancePath.lineTo(33.0f, 33.0f);
        pathInstancePath.cubicTo(33.0f, 28.67f, 33.0f, 24.34f, 33.01f, 20.0f);
        pathInstancePath.lineTo(30.18f, 20.0f);
        pathInstancePath.cubicTo(29.83f, 17.83f, 30.07f, 15.34f, 28.43f, 13.6f);
        pathInstancePath.cubicTo(25.84f, 10.18f, 20.17f, 10.17f, 17.58f, 13.59f);
        pathInstancePath.lineTo(17.58f, 13.59f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(18.82f, 20.0f);
        pathInstancePath2.cubicTo(18.8f, 17.38f, 19.71f, 13.9f, 22.99f, 14.0f);
        pathInstancePath2.cubicTo(26.26f, 13.87f, 27.22f, 17.37f, 27.18f, 20.0f);
        pathInstancePath2.lineTo(18.82f, 20.0f);
        pathInstancePath2.lineTo(18.82f, 20.0f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint6.setColor(-1);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 12.0f, 0.0f, 1.0f, 11.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint6, looper);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(5.58f, 2.59f);
        pathInstancePath3.cubicTo(8.17f, -0.83f, 13.84f, -0.82f, 16.43f, 2.6f);
        pathInstancePath3.cubicTo(18.07f, 4.34f, 17.83f, 6.83f, 18.18f, 9.0f);
        pathInstancePath3.lineTo(21.01f, 9.0f);
        pathInstancePath3.cubicTo(21.0f, 13.34f, 21.0f, 17.67f, 21.0f, 22.0f);
        pathInstancePath3.lineTo(1.0f, 22.0f);
        pathInstancePath3.cubicTo(1.0f, 17.67f, 1.0f, 13.34f, 0.99f, 9.0f);
        pathInstancePath3.lineTo(3.82f, 9.0f);
        pathInstancePath3.cubicTo(4.17f, 6.82f, 3.96f, 4.34f, 5.58f, 2.59f);
        pathInstancePath3.lineTo(5.58f, 2.59f);
        pathInstancePath3.close();
        pathInstancePath3.moveTo(6.82f, 9.0f);
        pathInstancePath3.lineTo(15.18f, 9.0f);
        pathInstancePath3.cubicTo(15.22f, 6.37f, 14.26f, 2.87f, 10.99f, 3.0f);
        pathInstancePath3.cubicTo(7.71f, 2.9f, 6.8f, 6.38f, 6.82f, 9.0f);
        pathInstancePath3.lineTo(6.82f, 9.0f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
        canvas.drawPath(pathInstancePath3, paintInstancePaint7);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}

package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class lucky_money_exchange_emoji extends c {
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint2, looper);
        paintInstancePaint3.setStrokeWidth(1.0f);
        canvas.save();
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, -136.0f, 0.0f, 1.0f, -533.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 104.0f, 0.0f, 1.0f, 501.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray3 = c.setMatrixFloatArray(matrixFloatArray2, 1.0f, 0.0f, 32.0f, 0.0f, 1.0f, 32.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray3);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-526345);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 24.0f);
        pathInstancePath.cubicTo(0.0f, 10.745165f, 10.745165f, 0.0f, 24.0f, 0.0f);
        pathInstancePath.lineTo(24.0f, 0.0f);
        pathInstancePath.cubicTo(37.254837f, 0.0f, 48.0f, 10.745165f, 48.0f, 24.0f);
        pathInstancePath.lineTo(48.0f, 24.0f);
        pathInstancePath.cubicTo(48.0f, 37.254837f, 37.254837f, 48.0f, 24.0f, 48.0f);
        pathInstancePath.lineTo(24.0f, 48.0f);
        pathInstancePath.cubicTo(10.745165f, 48.0f, 0.0f, 37.254837f, 0.0f, 24.0f);
        pathInstancePath.lineTo(0.0f, 24.0f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint5.setColor(-2511000);
        paintInstancePaint6.setColor(-2511000);
        paintInstancePaint6.setStrokeWidth(0.9f);
        float[] matrixFloatArray4 = c.setMatrixFloatArray(matrixFloatArray3, 1.0f, 0.0f, 11.428571f, 0.0f, 1.0f, 11.428571f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray4);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint5, looper);
        Paint paintInstancePaint8 = c.instancePaint(paintInstancePaint6, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(11.428572f, 2.2857144f);
        pathInstancePath2.cubicTo(15.973414f, 2.2857144f, 19.89864f, 4.938619f, 21.740171f, 8.780357f);
        pathInstancePath2.lineTo(19.67799f, 9.76743f);
        pathInstancePath2.cubicTo(18.20482f, 6.693885f, 15.064559f, 4.571429f, 11.428572f, 4.571429f);
        pathInstancePath2.cubicTo(6.379111f, 4.571429f, 2.2857144f, 8.664825f, 2.2857144f, 13.714286f);
        pathInstancePath2.cubicTo(2.2857144f, 18.763746f, 6.379111f, 22.857143f, 11.428572f, 22.857143f);
        pathInstancePath2.cubicTo(14.671368f, 22.857143f, 17.519855f, 21.168907f, 19.143066f, 18.623404f);
        pathInstancePath2.lineTo(21.07189f, 19.850368f);
        pathInstancePath2.cubicTo(19.04291f, 23.032423f, 15.4822f, 25.142857f, 11.428572f, 25.142857f);
        pathInstancePath2.cubicTo(5.116746f, 25.142857f, 0.0f, 20.026112f, 0.0f, 13.714286f);
        pathInstancePath2.cubicTo(0.0f, 7.40246f, 5.116746f, 2.2857144f, 11.428572f, 2.2857144f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint7);
        canvas.drawPath(pathInstancePath2, paintInstancePaint8);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint9 = c.instancePaint(paintInstancePaint5, looper);
        Paint paintInstancePaint10 = c.instancePaint(paintInstancePaint6, looper);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(21.881815f, 0.63178533f);
        pathInstancePath3.cubicTo(21.990536f, 0.5230645f, 22.088455f, 0.56256765f, 22.088455f, 0.7320877f);
        pathInstancePath3.lineTo(22.088455f, 0.7320877f);
        pathInstancePath3.lineTo(22.088455f, 10.011749f);
        pathInstancePath3.cubicTo(22.088455f, 10.178834f, 21.951033f, 10.318692f, 21.781511f, 10.318692f);
        pathInstancePath3.lineTo(21.781511f, 10.318692f);
        pathInstancePath3.lineTo(12.50185f, 10.318692f);
        pathInstancePath3.cubicTo(12.334765f, 10.318692f, 12.287424f, 10.226176f, 12.401548f, 10.112052f);
        pathInstancePath3.lineTo(12.401548f, 10.112052f);
        pathInstancePath3.lineTo(14.46407f, 8.0490465f);
        pathInstancePath3.lineTo(19.80274f, 8.049799f);
        pathInstancePath3.lineTo(19.80207f, 2.710046f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
        canvas.drawPath(pathInstancePath3, paintInstancePaint9);
        canvas.drawPath(pathInstancePath3, paintInstancePaint10);
        canvas.restore();
        canvas.restore();
        canvas.restore();
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}

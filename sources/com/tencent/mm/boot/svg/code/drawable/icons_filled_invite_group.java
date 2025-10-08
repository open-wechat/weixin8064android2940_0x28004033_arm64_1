package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_invite_group extends c {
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
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 0.0f);
        pathInstancePath.lineTo(72.0f, 0.0f);
        pathInstancePath.lineTo(72.0f, 72.0f);
        pathInstancePath.lineTo(0.0f, 72.0f);
        pathInstancePath.lineTo(0.0f, 0.0f);
        pathInstancePath.close();
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-436207616);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 0.75f, 0.0f, 1.0f, 6.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(42.33321f, 3.00534f);
        pathInstancePath2.cubicTo(47.759956f, 3.1795206f, 52.105263f, 7.5926943f, 52.105263f, 13.000519f);
        pathInstancePath2.lineTo(52.105263f, 17.275465f);
        pathInstancePath2.cubicTo(52.105263f, 20.12324f, 50.591827f, 24.207151f, 48.74043f, 26.378933f);
        pathInstancePath2.lineTo(47.827084f, 27.450333f);
        pathInstancePath2.cubicTo(46.590694f, 28.90068f, 46.701355f, 30.679476f, 47.96614f, 31.816988f);
        pathInstancePath2.cubicTo(46.732338f, 32.450726f, 45.588238f, 33.236454f, 44.559002f, 34.14886f);
        pathInstancePath2.lineTo(39.38079f, 31.62376f);
        pathInstancePath2.lineTo(39.94383f, 30.956335f);
        pathInstancePath2.cubicTo(42.82947f, 27.5357f, 45.0f, 21.606369f, 45.0f, 17.130558f);
        pathInstancePath2.lineTo(45.0f, 12.000623f);
        pathInstancePath2.cubicTo(45.0f, 8.683062f, 44.019802f, 5.593231f, 42.33321f, 3.00534f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(28.5f, 0.0f);
        pathInstancePath3.cubicTo(35.12742f, 0.0f, 40.5f, 5.3789406f, 40.5f, 12.000623f);
        pathInstancePath3.lineTo(40.5f, 17.130558f);
        pathInstancePath3.cubicTo(40.5f, 20.547888f, 38.702797f, 25.448582f, 36.50426f, 28.05472f);
        pathInstancePath3.lineTo(35.419662f, 29.340399f);
        pathInstancePath3.cubicTo(33.651096f, 31.436852f, 34.203564f, 34.105194f, 36.676647f, 35.31153f);
        pathInstancePath3.lineTo(41.54784f, 37.687656f);
        pathInstancePath3.cubicTo(39.934147f, 40.23719f, 39.0f, 43.259502f, 39.0f, 46.5f);
        pathInstancePath3.cubicTo(39.0f, 49.201084f, 39.649036f, 51.75058f, 40.79966f, 54.001038f);
        pathInstancePath3.lineTo(3.004289f, 54.0f);
        pathInstancePath3.cubicTo(1.345066f, 54.0f, 0.0f, 52.667267f, 0.0f, 51.004684f);
        pathInstancePath3.lineTo(0.0f, 48.94639f);
        pathInstancePath3.cubicTo(0.0f, 46.891125f, 1.4944527f, 44.495724f, 3.3422928f, 43.593998f);
        pathInstancePath3.lineTo(20.323353f, 35.30743f);
        pathInstancePath3.cubicTo(22.78613f, 34.10562f, 23.358778f, 31.443787f, 21.580336f, 29.335917f);
        pathInstancePath3.lineTo(20.495739f, 28.050413f);
        pathInstancePath3.cubicTo(18.288954f, 25.434856f, 16.5f, 20.548489f, 16.5f, 17.127872f);
        pathInstancePath3.lineTo(16.5f, 11.998741f);
        pathInstancePath3.cubicTo(16.5f, 5.3720193f, 21.886068f, 0.0f, 28.5f, 0.0f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 40.5f, 0.0f, 1.0f, 31.5f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(15.0f, 2.5f);
        pathInstancePath4.cubicTo(21.903559f, 2.5f, 27.5f, 8.09644f, 27.5f, 15.0f);
        pathInstancePath4.cubicTo(27.5f, 21.903559f, 21.903559f, 27.5f, 15.0f, 27.5f);
        pathInstancePath4.cubicTo(8.09644f, 27.5f, 2.5f, 21.903559f, 2.5f, 15.0f);
        pathInstancePath4.cubicTo(2.5f, 8.09644f, 8.09644f, 2.5f, 15.0f, 2.5f);
        pathInstancePath4.close();
        pathInstancePath4.moveTo(15.9375f, 8.75f);
        pathInstancePath4.lineTo(14.0625f, 8.75f);
        pathInstancePath4.lineTo(14.062f, 14.062f);
        pathInstancePath4.lineTo(8.75f, 14.0625f);
        pathInstancePath4.lineTo(8.75f, 15.9375f);
        pathInstancePath4.lineTo(14.062f, 15.937f);
        pathInstancePath4.lineTo(14.0625f, 21.25f);
        pathInstancePath4.lineTo(15.9375f, 21.25f);
        pathInstancePath4.lineTo(15.937f, 15.937f);
        pathInstancePath4.lineTo(21.25f, 15.9375f);
        pathInstancePath4.lineTo(21.25f, 14.0625f);
        pathInstancePath4.lineTo(15.937f, 14.062f);
        pathInstancePath4.lineTo(15.9375f, 8.75f);
        pathInstancePath4.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath4, 2);
        canvas.drawPath(pathInstancePath4, paintInstancePaint6);
        canvas.restore();
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}

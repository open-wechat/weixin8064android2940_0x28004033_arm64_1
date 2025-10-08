package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class default_downloaderapp extends c {
    private final int width = 192;
    private final int height = 192;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 192;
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
        paintInstancePaint3.setColor(-13786557);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 0.0f);
        pathInstancePath.lineTo(192.0f, 0.0f);
        pathInstancePath.lineTo(192.0f, 192.0f);
        pathInstancePath.lineTo(0.0f, 192.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 42.666668f, 0.0f, 1.0f, 48.375f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-1);
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, -1.0f, 0.0f, 106.5f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(88.101395f, 78.85144f);
        pathInstancePath2.cubicTo(99.326584f, 70.61707f, 106.5f, 58.437584f, 106.5f, 44.908268f);
        pathInstancePath2.cubicTo(106.5f, 20.105265f, 82.65881f, 0.0f, 53.25f, 0.0f);
        pathInstancePath2.cubicTo(23.841188f, 0.0f, 0.0f, 20.105265f, 0.0f, 44.908268f);
        pathInstancePath2.cubicTo(0.0f, 69.70905f, 23.841188f, 89.816536f, 53.25f, 89.816536f);
        pathInstancePath2.cubicTo(59.326565f, 89.816536f, 65.19253f, 88.93738f, 70.63073f, 87.35222f);
        pathInstancePath2.cubicTo(71.1265f, 87.201256f, 71.65299f, 87.11689f, 72.19703f, 87.11689f);
        pathInstancePath2.cubicTo(73.2193f, 87.11689f, 74.14943f, 87.432144f, 75.02472f, 87.94499f);
        pathInstancePath2.lineTo(86.67987f, 94.75627f);
        pathInstancePath2.cubicTo(87.00674f, 94.94498f, 87.32263f, 95.08929f, 87.708725f, 95.08929f);
        pathInstancePath2.cubicTo(88.68931f, 95.08929f, 89.48123f, 94.28561f, 89.48123f, 93.29544f);
        pathInstancePath2.cubicTo(89.48123f, 92.8492f, 89.30793f, 92.40518f, 89.19605f, 91.98114f);
        pathInstancePath2.cubicTo(89.12805f, 91.72805f, 87.69337f, 86.30656f, 86.79614f, 82.92311f);
        pathInstancePath2.cubicTo(86.69523f, 82.54126f, 86.60967f, 82.17494f, 86.60967f, 81.77754f);
        pathInstancePath2.cubicTo(86.60967f, 80.57202f, 87.19978f, 79.50193f, 88.101395f, 78.85144f);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-13786557);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(49.501553f, 52.715603f);
        pathInstancePath3.lineTo(49.501553f, 27.0f);
        pathInstancePath3.lineTo(57.24297f, 27.0f);
        pathInstancePath3.lineTo(57.24297f, 52.62429f);
        pathInstancePath3.lineTo(69.24226f, 40.625f);
        pathInstancePath3.lineTo(74.403206f, 45.785946f);
        pathInstancePath3.lineTo(53.348446f, 66.840706f);
        pathInstancePath3.lineTo(53.326603f, 66.81886f);
        pathInstancePath3.lineTo(53.30476f, 66.840706f);
        pathInstancePath3.lineTo(32.25f, 45.785946f);
        pathInstancePath3.lineTo(37.410946f, 40.625f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 1);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 1);
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}

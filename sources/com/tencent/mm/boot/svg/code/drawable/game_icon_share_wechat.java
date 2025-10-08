package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class game_icon_share_wechat extends c {
    private final int width = 96;
    private final int height = 96;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 96;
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
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 16.0f, 0.0f, 1.0f, 16.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-15616);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(18.599894f, 29.96312f);
        pathInstancePath.cubicTo(19.577887f, 24.167274f, 24.16104f, 19.597342f, 29.96312f, 18.638449f);
        pathInstancePath.lineTo(29.96312f, 1.8441076f);
        pathInstancePath.cubicTo(29.96312f, 0.82551914f, 29.137592f, 3.5527137E-14f, 28.119265f, 3.5527137E-14f);
        pathInstancePath.lineTo(27.684988f, 3.5527137E-14f);
        pathInstancePath.cubicTo(27.196127f, 3.5527137E-14f, 26.727163f, 0.1944138f, 26.381355f, 0.5402176f);
        pathInstancePath.lineTo(0.53995353f, 26.381388f);
        pathInstancePath.cubicTo(0.19414665f, 26.726923f, -4.1922021E-13f, 27.196152f, -4.1922021E-13f, 27.685009f);
        pathInstancePath.lineTo(-4.1922021E-13f, 28.11928f);
        pathInstancePath.cubicTo(-4.1922021E-13f, 29.1376f, 0.8255266f, 29.96312f, 1.8438553f, 29.96312f);
        pathInstancePath.lineTo(18.599894f, 29.96312f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-15683841);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(33.958202f, 18.649372f);
        pathInstancePath2.cubicTo(39.728767f, 19.632206f, 44.28042f, 24.189543f, 45.25464f, 29.96312f);
        pathInstancePath2.lineTo(61.7704f, 29.96312f);
        pathInstancePath2.cubicTo(62.958126f, 29.96312f, 63.92132f, 29.000185f, 63.92132f, 27.81218f);
        pathInstancePath2.lineTo(63.92132f, 27.768618f);
        pathInstancePath2.cubicTo(63.92132f, 27.198277f, 63.694637f, 26.651064f, 63.29129f, 26.247711f);
        pathInstancePath2.lineTo(37.673576f, 0.63003546f);
        pathInstancePath2.cubicTo(37.27023f, 0.22641478f, 36.72302f, 3.5527137E-14f, 36.152683f, 3.5527137E-14f);
        pathInstancePath2.lineTo(36.109123f, 3.5527137E-14f);
        pathInstancePath2.cubicTo(34.921127f, 3.5527137E-14f, 33.958202f, 0.9629351f, 33.958202f, 2.1509404f);
        pathInstancePath2.lineTo(33.958202f, 18.649372f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-372399);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(29.96312f, 45.30842f);
        pathInstancePath3.cubicTo(24.152487f, 44.34818f, 19.564535f, 39.766148f, 18.595694f, 33.958202f);
        pathInstancePath3.lineTo(2.150921f, 33.958202f);
        pathInstancePath3.cubicTo(0.9631953f, 33.958202f, -4.1922021E-13f, 34.921127f, -4.1922021E-13f, 36.109123f);
        pathInstancePath3.lineTo(-4.1922021E-13f, 36.128216f);
        pathInstancePath3.cubicTo(-4.1922021E-13f, 36.698547f, 0.22668165f, 37.245758f, 0.6300298f, 37.649105f);
        pathInstancePath3.lineTo(26.272215f, 63.29129f);
        pathInstancePath3.cubicTo(26.675564f, 63.694637f, 27.222773f, 63.92132f, 27.793106f, 63.92132f);
        pathInstancePath3.lineTo(27.812199f, 63.92132f);
        pathInstancePath3.cubicTo(29.000193f, 63.92132f, 29.96312f, 62.958126f, 29.96312f, 61.7704f);
        pathInstancePath3.lineTo(29.96312f, 45.30842f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint6.setColor(-16268960);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(45.25894f, 33.958202f);
        pathInstancePath4.cubicTo(44.293594f, 39.743828f, 39.737373f, 44.312954f, 33.958202f, 45.297394f);
        pathInstancePath4.lineTo(33.958202f, 61.7704f);
        pathInstancePath4.cubicTo(33.958202f, 62.958126f, 34.921127f, 63.92132f, 36.109123f, 63.92132f);
        pathInstancePath4.lineTo(36.171776f, 63.92132f);
        pathInstancePath4.cubicTo(36.74211f, 63.92132f, 37.289318f, 63.694637f, 37.69267f, 63.29129f);
        pathInstancePath4.lineTo(63.29129f, 37.69267f);
        pathInstancePath4.cubicTo(63.694637f, 37.289318f, 63.92132f, 36.74211f, 63.92132f, 36.171776f);
        pathInstancePath4.lineTo(63.92132f, 36.109123f);
        pathInstancePath4.cubicTo(63.92132f, 34.921127f, 62.958126f, 33.958202f, 61.7704f, 33.958202f);
        pathInstancePath4.lineTo(45.25894f, 33.958202f);
        pathInstancePath4.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath4, 2);
        canvas.drawPath(pathInstancePath4, paintInstancePaint6);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}

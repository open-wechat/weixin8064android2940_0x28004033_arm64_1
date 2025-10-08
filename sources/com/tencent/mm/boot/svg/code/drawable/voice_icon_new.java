package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class voice_icon_new extends c {
    private final int width = 64;
    private final int height = 64;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 64;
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
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, -175.0f, 0.0f, 1.0f, -135.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 175.0f, 0.0f, 1.0f, 135.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 0.0f);
        pathInstancePath.lineTo(64.0f, 0.0f);
        pathInstancePath.lineTo(64.0f, 64.0f);
        pathInstancePath.lineTo(0.0f, 64.0f);
        pathInstancePath.lineTo(0.0f, 0.0f);
        pathInstancePath.close();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint4.setColor(-16268960);
        paintInstancePaint4.setStrokeWidth(1.8f);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(26.700413f, 3.093279f);
        pathInstancePath2.cubicTo(28.064548f, 4.255864f, 28.746616f, 5.761179f, 28.746616f, 7.609224f);
        pathInstancePath2.cubicTo(28.746616f, 9.457269f, 28.872177f, 12.242247f, 29.123295f, 15.964156f);
        pathInstancePath2.cubicTo(29.465658f, 19.42503f, 30.267292f, 21.823332f, 31.528196f, 23.159063f);
        pathInstancePath2.cubicTo(33.41955f, 25.162659f, 37.74745f, 27.630077f, 36.95324f, 29.369883f);
        pathInstancePath2.cubicTo(36.159027f, 31.109686f, 35.577835f, 31.529346f, 34.16275f, 31.529346f);
        pathInstancePath2.cubicTo(32.74767f, 31.529346f, 32.21389f, 31.529346f, 31.5f, 31.529346f);
        pathInstancePath2.cubicTo(30.78611f, 31.529346f, 30.393202f, 33.559628f, 31.058168f, 34.209072f);
        pathInstancePath2.cubicTo(31.723135f, 34.85852f, 32.794903f, 35.911564f, 32.794903f, 36.54873f);
        pathInstancePath2.cubicTo(32.794903f, 37.185894f, 30.783512f, 39.04614f, 29.606718f, 39.480206f);
        pathInstancePath2.cubicTo(28.82219f, 39.76958f, 28.82219f, 40.02983f, 29.606718f, 40.260956f);
        pathInstancePath2.cubicTo(30.73126f, 40.59107f, 31.293531f, 41.09683f, 31.293531f, 41.778236f);
        pathInstancePath2.cubicTo(31.293531f, 42.800343f, 29.123295f, 43.23497f, 29.123295f, 43.632874f);
        pathInstancePath2.cubicTo(29.123295f, 44.03078f, 30.46682f, 46.61914f, 29.606718f, 48.448452f);
        pathInstancePath2.cubicTo(28.746616f, 50.27776f, 28.264374f, 51.93774f, 24.89458f, 52.441f);
        pathInstancePath2.cubicTo(21.524788f, 52.944263f, 16.85091f, 51.918377f, 16.33844f, 51.918377f);
        pathInstancePath2.cubicTo(15.825968f, 51.918377f, 15.04994f, 52.186184f, 14.557779f, 52.980396f);
        pathInstancePath2.cubicTo(14.065618f, 53.77461f, 13.413575f, 54.587006f, 12.610861f, 55.8167f);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint5.setColor(-16268960);
        paintInstancePaint5.setStrokeWidth(1.8f);
        paintInstancePaint5.setStrokeCap(Paint.Cap.ROUND);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(43.92474f, 26.987627f);
        pathInstancePath3.cubicTo(45.33654f, 28.716976f, 46.042442f, 30.578243f, 46.042442f, 32.57143f);
        pathInstancePath3.cubicTo(46.042442f, 34.564613f, 45.33654f, 36.303696f, 43.92474f, 37.78867f);
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint6.setColor(-16268960);
        paintInstancePaint6.setStrokeWidth(1.8f);
        paintInstancePaint6.setStrokeCap(Paint.Cap.ROUND);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(50.042442f, 21.78867f);
        pathInstancePath4.cubicTo(52.042442f, 25.15097f, 53.042442f, 28.76975f, 53.042442f, 32.64501f);
        pathInstancePath4.cubicTo(53.042442f, 36.520275f, 52.042442f, 39.901493f, 50.042442f, 42.78867f);
        canvas.drawPath(pathInstancePath4, paintInstancePaint6);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint7.setColor(-16268960);
        Path pathInstancePath5 = c.instancePath(looper);
        pathInstancePath5.moveTo(31.5f, 2.0f);
        pathInstancePath5.cubicTo(40.92126f, 2.0f, 49.344826f, 6.271633f, 54.939583f, 12.98378f);
        pathInstancePath5.lineTo(53.373825f, 13.918858f);
        pathInstancePath5.cubicTo(48.109505f, 7.7277417f, 40.26344f, 3.8f, 31.5f, 3.8f);
        pathInstancePath5.cubicTo(15.649427f, 3.8f, 2.8f, 16.649427f, 2.8f, 32.5f);
        pathInstancePath5.cubicTo(2.8f, 48.35057f, 15.649427f, 61.2f, 31.5f, 61.2f);
        pathInstancePath5.cubicTo(41.44958f, 61.2f, 50.21665f, 56.13705f, 55.365406f, 48.446945f);
        pathInstancePath5.lineTo(56.925854f, 49.35163f);
        pathInstancePath5.cubicTo(51.46296f, 57.577583f, 42.114716f, 63.0f, 31.5f, 63.0f);
        pathInstancePath5.cubicTo(14.655315f, 63.0f, 1.0f, 49.344685f, 1.0f, 32.5f);
        pathInstancePath5.cubicTo(1.0f, 15.655315f, 14.655315f, 2.0f, 31.5f, 2.0f);
        pathInstancePath5.close();
        pathInstancePath5.moveTo(62.0f, 32.5f);
        pathInstancePath5.cubicTo(62.0f, 37.748707f, 60.674194f, 42.68775f, 58.339203f, 47.000515f);
        pathInstancePath5.lineTo(56.909565f, 45.85579f);
        pathInstancePath5.cubicTo(59.010757f, 41.866486f, 60.2f, 37.322124f, 60.2f, 32.5f);
        pathInstancePath5.cubicTo(60.2f, 26.564457f, 58.398167f, 21.049755f, 55.311638f, 16.473034f);
        pathInstancePath5.lineTo(56.765415f, 15.409236f);
        pathInstancePath5.cubicTo(60.06973f, 20.2845f, 62.0f, 26.16683f, 62.0f, 32.5f);
        pathInstancePath5.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath5, 1);
        canvas.drawPath(pathInstancePath5, paintInstancePaint7);
        canvas.restore();
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}

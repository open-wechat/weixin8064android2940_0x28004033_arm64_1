package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_outlined_activity extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 24;
        if (i16 != 0 && i16 != 1) {
            i17 = 0;
            if (i16 == 2) {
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
                paintInstancePaint3.setColor(-12233353);
                float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 0.89879405f, -0.43837115f, 6.8195014f, 0.43837115f, 0.89879405f, -3.3227634f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray);
                canvas.concat(matrixInstanceMatrix);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(9.847616f, 21.693064f);
                pathInstancePath.lineTo(2.6535494f, 6.839658f);
                pathInstancePath.cubicTo(2.5393233f, 6.593353f, 2.6374383f, 6.3007674f, 2.8771076f, 6.172993f);
                pathInstancePath.cubicTo(2.9003537f, 6.1420093f, 2.9298322f, 6.116231f, 2.9636464f, 6.0973177f);
                pathInstancePath.cubicTo(3.677708f, 5.588064f, 4.4673834f, 5.194074f, 5.303797f, 4.929754f);
                pathInstancePath.cubicTo(6.1527753f, 4.6601005f, 7.0348554f, 4.508528f, 7.925198f, 4.4793043f);
                pathInstancePath.lineTo(8.285776f, 4.4793043f);
                pathInstancePath.cubicTo(9.293041f, 4.4812894f, 10.2944f, 4.6331024f, 11.256938f, 4.929754f);
                pathInstancePath.cubicTo(12.380329f, 5.3256207f, 13.554348f, 5.559797f, 14.743726f, 5.625247f);
                pathInstancePath.cubicTo(15.933633f, 5.625247f, 16.45647f, 5.171194f, 17.116327f, 4.5946193f);
                pathInstancePath.lineTo(17.274982f, 4.457683f);
                pathInstancePath.cubicTo(17.44026f, 4.3021975f, 17.657421f, 4.2135873f, 17.88436f, 4.209035f);
                pathInstancePath.cubicTo(18.011015f, 4.2092595f, 18.13538f, 4.2428174f, 18.244938f, 4.306332f);
                pathInstancePath.cubicTo(18.637966f, 4.5405655f, 18.62715f, 5.0270505f, 18.587486f, 5.3549776f);
                pathInstancePath.cubicTo(18.523653f, 5.76955f, 18.413591f, 6.17568f, 18.25936f, 6.565785f);
                pathInstancePath.cubicTo(17.820438f, 7.7411838f, 17.13995f, 8.811627f, 16.261759f, 9.7081175f);
                pathInstancePath.cubicTo(15.7698345f, 10.205906f, 15.190481f, 10.609009f, 14.55262f, 10.897304f);
                pathInstancePath.lineTo(14.430023f, 10.947754f);
                pathInstancePath.cubicTo(13.888576f, 11.1687355f, 13.309346f, 11.282553f, 12.724489f, 11.282888f);
                pathInstancePath.lineTo(12.345882f, 11.282888f);
                pathInstancePath.cubicTo(11.963671f, 11.250456f, 11.599486f, 11.236041f, 11.26415f, 11.236041f);
                pathInstancePath.cubicTo(8.379526f, 11.236041f, 7.716063f, 12.389192f, 7.1319265f, 13.398197f);
                pathInstancePath.lineTo(7.1030803f, 13.452251f);
                pathInstancePath.lineTo(10.889687f, 21.26784f);
                pathInstancePath.cubicTo(10.944483f, 21.393044f, 10.944483f, 21.535427f, 10.889687f, 21.660631f);
                pathInstancePath.cubicTo(10.833244f, 21.802078f, 10.721123f, 21.914133f, 10.579589f, 21.970541f);
                pathInstancePath.cubicTo(10.512505f, 21.994614f, 10.441732f, 22.006666f, 10.370454f, 22.006666f);
                pathInstancePath.cubicTo(10.150869f, 22.009314f, 9.948534f, 21.887985f, 9.847616f, 21.693064f);
                pathInstancePath.close();
                pathInstancePath.moveTo(6.52255f, 12.237841f);
                pathInstancePath.cubicTo(6.8715715f, 11.704303f, 7.3361535f, 11.256013f, 7.8819284f, 10.926132f);
                pathInstancePath.cubicTo(8.747315f, 10.410819f, 9.861502f, 10.16217f, 11.292995f, 10.16217f);
                pathInstancePath.cubicTo(11.653573f, 10.16217f, 12.046603f, 10.16217f, 12.45045f, 10.212621f);
                pathInstancePath.lineTo(12.728095f, 10.212621f);
                pathInstancePath.cubicTo(13.744925f, 10.212621f, 14.704062f, 9.747758f, 15.573055f, 8.828841f);
                pathInstancePath.cubicTo(16.208824f, 8.140287f, 16.717852f, 7.3448787f, 17.076664f, 6.4792986f);
                pathInstancePath.cubicTo(17.16681f, 6.2666864f, 17.24253f, 6.064885f, 17.300222f, 5.870291f);
                pathInstancePath.cubicTo(16.799906f, 6.2591095f, 16.209614f, 6.515656f, 15.583872f, 6.6162353f);
                pathInstancePath.cubicTo(15.312087f, 6.6604385f, 15.037113f, 6.6821337f, 14.761755f, 6.6811f);
                pathInstancePath.cubicTo(13.444422f, 6.6194677f, 12.142724f, 6.36948f, 10.896359f, 5.93876f);
                pathInstancePath.cubicTo(10.04543f, 5.6725507f, 9.159386f, 5.535291f, 8.267747f, 5.5315537f);
                pathInstancePath.cubicTo(7.4024897f, 5.533464f, 6.5426745f, 5.668374f, 5.7184615f, 5.9315524f);
                pathInstancePath.cubicTo(5.0715413f, 6.1334987f, 4.4534416f, 6.4181366f, 3.8795142f, 6.7783966f);
                pathInstancePath.lineTo(6.52255f, 12.237841f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}

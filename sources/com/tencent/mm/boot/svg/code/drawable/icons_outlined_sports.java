package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_sports extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 72;
        if (i16 != 0 && i16 != 1) {
            i17 = 0;
            if (i16 == 2) {
                Canvas canvas = (Canvas) objArr[0];
                Looper looper = (Looper) objArr[1];
                c.instanceMatrix(looper);
                c.instanceMatrixArray(looper);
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
                paintInstancePaint3.setColor(-436207616);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(38.164463f, 20.326162f);
                pathInstancePath.cubicTo(40.667038f, 21.458645f, 41.850975f, 24.309952f, 40.952255f, 26.853033f);
                pathInstancePath.lineTo(40.783054f, 27.273678f);
                pathInstancePath.lineTo(35.744087f, 38.406f);
                pathInstancePath.lineTo(44.19896f, 42.561382f);
                pathInstancePath.cubicTo(45.38124f, 43.142426f, 46.33944f, 44.09642f, 46.92568f, 45.276134f);
                pathInstancePath.lineTo(53.61742f, 58.74227f);
                pathInstancePath.cubicTo(54.35474f, 60.226025f, 53.74964f, 62.02656f, 52.26589f, 62.763885f);
                pathInstancePath.cubicTo(50.88812f, 63.44854f, 49.2372f, 62.9757f, 48.418045f, 61.716682f);
                pathInstancePath.lineTo(48.244278f, 61.412354f);
                pathInstancePath.lineTo(41.553f, 47.946f);
                pathInstancePath.lineTo(28.677603f, 41.61872f);
                pathInstancePath.cubicTo(28.610256f, 41.585625f, 28.544703f, 41.55034f, 28.480988f, 41.51299f);
                pathInstancePath.lineTo(28.560305f, 41.54954f);
                pathInstancePath.cubicTo(26.057728f, 40.417057f, 24.873793f, 37.56575f, 25.77251f, 35.02267f);
                pathInstancePath.lineTo(25.941713f, 34.602024f);
                pathInstancePath.lineTo(29.370087f, 27.024f);
                pathInstancePath.lineTo(23.112f, 28.134f);
                pathInstancePath.lineTo(17.206055f, 34.996277f);
                pathInstancePath.cubicTo(16.208252f, 36.155357f, 14.517499f, 36.365204f, 13.275668f, 35.54043f);
                pathInstancePath.lineTo(12.9752245f, 35.31263f);
                pathInstancePath.cubicTo(11.816144f, 34.314827f, 11.6063f, 32.624077f, 12.431074f, 31.382246f);
                pathInstancePath.lineTo(12.658871f, 31.081802f);
                pathInstancePath.lineTo(18.565428f, 24.220554f);
                pathInstancePath.cubicTo(19.4675f, 23.172678f, 20.703804f, 22.468512f, 22.065248f, 22.227152f);
                pathInstancePath.lineTo(35.07751f, 19.920311f);
                pathInstancePath.cubicTo(35.251625f, 19.889442f, 35.424896f, 19.874264f, 35.595867f, 19.873758f);
                pathInstancePath.cubicTo(36.448624f, 19.807184f, 37.32994f, 19.948519f, 38.164463f, 20.326162f);
                pathInstancePath.close();
                pathInstancePath.moveTo(24.719149f, 42.423943f);
                pathInstancePath.cubicTo(25.272768f, 43.013412f, 25.921087f, 43.52763f, 26.654352f, 43.94282f);
                pathInstancePath.lineTo(27.167173f, 44.207237f);
                pathInstancePath.lineTo(27.194113f, 44.22626f);
                pathInstancePath.lineTo(29.866087f, 45.54f);
                pathInstancePath.lineTo(26.908669f, 51.342915f);
                pathInstancePath.cubicTo(26.242928f, 52.648983f, 25.122066f, 53.666134f, 23.757692f, 54.20234f);
                pathInstancePath.lineTo(13.097202f, 58.391956f);
                pathInstancePath.cubicTo(11.55516f, 58.997986f, 9.813804f, 58.239197f, 9.207775f, 56.69715f);
                pathInstancePath.cubicTo(8.645034f, 55.265255f, 9.2591f, 53.661503f, 10.58434f, 52.95448f);
                pathInstancePath.lineTo(10.902577f, 52.807724f);
                pathInstancePath.lineTo(20.502556f, 49.034065f);
                pathInstancePath.cubicTo(21.184505f, 48.765995f, 21.744768f, 48.25761f, 22.077631f, 47.60483f);
                pathInstancePath.lineTo(24.719149f, 42.423943f);
                pathInstancePath.close();
                pathInstancePath.moveTo(57.3387f, 21.629114f);
                pathInstancePath.lineTo(57.62132f, 21.87868f);
                pathInstancePath.cubicTo(58.702774f, 22.96013f, 58.78596f, 24.661825f, 57.870888f, 25.838697f);
                pathInstancePath.lineTo(57.62132f, 26.12132f);
                pathInstancePath.lineTo(50.12132f, 33.62132f);
                pathInstancePath.cubicTo(49.133514f, 34.609127f, 47.59463f, 34.784386f, 46.410004f, 34.043995f);
                pathInstancePath.lineTo(42.201088f, 31.413f);
                pathInstancePath.lineTo(43.516f, 28.511019f);
                pathInstancePath.lineTo(43.735527f, 27.972584f);
                pathInstancePath.cubicTo(44.01409f, 27.185902f, 44.171608f, 26.387613f, 44.21725f, 25.598366f);
                pathInstancePath.lineTo(47.562f, 27.69f);
                pathInstancePath.lineTo(53.37868f, 21.87868f);
                pathInstancePath.cubicTo(54.460133f, 20.797228f, 56.161823f, 20.714039f, 57.3387f, 21.629114f);
                pathInstancePath.close();
                pathInstancePath.moveTo(42.0f, 6.0f);
                pathInstancePath.cubicTo(45.31371f, 6.0f, 48.0f, 8.686292f, 48.0f, 12.0f);
                pathInstancePath.cubicTo(48.0f, 15.313708f, 45.31371f, 18.0f, 42.0f, 18.0f);
                pathInstancePath.cubicTo(38.68629f, 18.0f, 36.0f, 15.313708f, 36.0f, 12.0f);
                pathInstancePath.cubicTo(36.0f, 8.686292f, 38.68629f, 6.0f, 42.0f, 6.0f);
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

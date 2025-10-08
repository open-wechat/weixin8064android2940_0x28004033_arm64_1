package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_shake_gray extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
        }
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
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-9934744);
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(19.63084f, 21.080963f);
            pathInstancePath.lineTo(18.14217f, 15.525174f);
            pathInstancePath.cubicTo(17.716177f, 13.935343f, 18.659878f, 12.301132f, 20.255802f, 11.873506f);
            pathInstancePath.lineTo(46.36143f, 4.878524f);
            pathInstancePath.cubicTo(47.95475f, 4.451595f, 49.591873f, 5.394856f, 50.017723f, 6.984146f);
            pathInstancePath.lineTo(52.352222f, 15.69661f);
            pathInstancePath.lineTo(53.80111f, 15.308382f);
            pathInstancePath.cubicTo(56.201706f, 14.665144f, 58.669224f, 16.089766f, 59.31246f, 18.490362f);
            pathInstancePath.lineTo(64.74766f, 38.774803f);
            pathInstancePath.cubicTo(65.3909f, 41.175404f, 63.966278f, 43.642918f, 61.56568f, 44.286156f);
            pathInstancePath.lineTo(60.11679f, 44.674385f);
            pathInstancePath.lineTo(62.45129f, 53.38685f);
            pathInstancePath.cubicTo(62.877285f, 54.97668f, 61.933582f, 56.610893f, 60.337658f, 57.038517f);
            pathInstancePath.lineTo(34.23203f, 64.0335f);
            pathInstancePath.cubicTo(32.63871f, 64.46043f, 31.001587f, 63.51717f, 30.575737f, 61.92788f);
            pathInstancePath.lineTo(30.073505f, 60.05352f);
            pathInstancePath.lineTo(23.190367f, 64.38765f);
            pathInstancePath.cubicTo(21.851406f, 65.23076f, 20.087831f, 64.889f, 19.160738f, 63.606762f);
            pathInstancePath.lineTo(8.842778f, 49.33626f);
            pathInstancePath.cubicTo(8.787135f, 49.2593f, 8.735177f, 49.179745f, 8.687081f, 49.09786f);
            pathInstancePath.cubicTo(7.847965f, 47.669205f, 8.325879f, 45.830814f, 9.754532f, 44.9917f);
            pathInstancePath.lineTo(15.436389f, 41.654472f);
            pathInstancePath.cubicTo(13.322199f, 36.050327f, 12.747536f, 31.40597f, 13.7123995f, 27.721401f);
            pathInstancePath.cubicTo(14.569988f, 24.446487f, 17.129726f, 22.111666f, 19.63084f, 21.080963f);
            pathInstancePath.close();
            pathInstancePath.moveTo(23.22541f, 20.586756f);
            pathInstancePath.cubicTo(26.56504f, 21.41937f, 36.099846f, 29.058357f, 37.88442f, 29.561274f);
            pathInstancePath.cubicTo(39.725742f, 30.080183f, 40.07945f, 36.12351f, 36.584797f, 38.572872f);
            pathInstancePath.cubicTo(35.233646f, 39.51988f, 33.721745f, 40.024612f, 32.049084f, 40.08707f);
            pathInstancePath.cubicTo(30.933979f, 40.128708f, 29.68132f, 39.930367f, 28.291107f, 39.49205f);
            pathInstancePath.lineTo(28.307127f, 39.551975f);
            pathInstancePath.lineTo(33.892654f, 60.39744f);
            pathInstancePath.lineTo(58.813538f, 53.71991f);
            pathInstancePath.lineTo(56.639458f, 45.606133f);
            pathInstancePath.lineTo(54.045914f, 46.30107f);
            pathInstancePath.cubicTo(52.557175f, 46.699978f, 51.00838f, 45.905895f, 50.463318f, 44.464237f);
            pathInstancePath.lineTo(42.519604f, 23.453556f);
            pathInstancePath.cubicTo(41.64069f, 21.128878f, 42.812714f, 18.531853f, 45.137394f, 17.652939f);
            pathInstancePath.cubicTo(45.277264f, 17.600056f, 45.419685f, 17.554178f, 45.56412f, 17.515476f);
            pathInstancePath.lineTo(48.87489f, 16.628359f);
            pathInstancePath.lineTo(46.70081f, 8.514582f);
            pathInstancePath.lineTo(21.77992f, 15.192114f);
            pathInstancePath.lineTo(23.22541f, 20.586756f);
            pathInstancePath.close();
            pathInstancePath.moveTo(60.63393f, 40.808823f);
            pathInstancePath.cubicTo(61.11405f, 40.680176f, 61.398975f, 40.186672f, 61.27033f, 39.706554f);
            pathInstancePath.lineTo(55.83513f, 19.422112f);
            pathInstancePath.cubicTo(55.706482f, 18.941992f, 55.21298f, 18.657066f, 54.732857f, 18.785715f);
            pathInstancePath.lineTo(46.495872f, 20.99281f);
            pathInstancePath.cubicTo(46.466984f, 21.00055f, 46.4385f, 21.009726f, 46.410526f, 21.020302f);
            pathInstancePath.cubicTo(45.94559f, 21.196083f, 45.711185f, 21.715488f, 45.886967f, 22.180426f);
            pathInstancePath.lineTo(53.638653f, 42.683205f);
            pathInstancePath.lineTo(60.63393f, 40.808823f);
            pathInstancePath.close();
            pathInstancePath.moveTo(38.38346f, 50.497814f);
            pathInstancePath.lineTo(49.97457f, 47.391987f);
            pathInstancePath.lineTo(50.90632f, 50.86932f);
            pathInstancePath.lineTo(39.31521f, 53.975147f);
            pathInstancePath.lineTo(38.38346f, 50.497814f);
            pathInstancePath.close();
            pathInstancePath.moveTo(33.1506f, 30.949982f);
            pathInstancePath.cubicTo(32.328472f, 30.397846f, 29.081652f, 28.152082f, 28.722095f, 27.906218f);
            pathInstancePath.cubicTo(28.403164f, 27.688133f, 28.103218f, 27.484318f, 27.815187f, 27.290106f);
            pathInstancePath.cubicTo(24.936466f, 25.349058f, 22.818832f, 24.145329f, 22.456547f, 24.097673f);
            pathInstancePath.cubicTo(20.850422f, 23.88641f, 17.89158f, 25.9732f, 17.194971f, 28.63337f);
            pathInstancePath.cubicTo(16.445839f, 31.494116f, 16.93138f, 35.418182f, 18.80467f, 40.38377f);
            pathInstancePath.lineTo(19.875486f, 43.22221f);
            pathInstancePath.lineTo(12.14673f, 47.76168f);
            pathInstancePath.lineTo(21.748344f, 61.041424f);
            pathInstancePath.lineTo(29.100416f, 56.4219f);
            pathInstancePath.lineTo(23.130272f, 34.14102f);
            pathInstancePath.lineTo(29.206959f, 36.081844f);
            pathInstancePath.cubicTo(31.48609f, 36.77342f, 33.14846f, 36.585167f, 34.518574f, 35.62487f);
            pathInstancePath.cubicTo(35.1246f, 35.20011f, 35.571976f, 34.242756f, 35.642685f, 33.117405f);
            pathInstancePath.cubicTo(35.65678f, 32.89303f, 35.65332f, 32.683052f, 35.63792f, 32.502304f);
            pathInstancePath.cubicTo(34.992462f, 32.16271f, 34.222847f, 31.670094f, 33.1506f, 30.949982f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}

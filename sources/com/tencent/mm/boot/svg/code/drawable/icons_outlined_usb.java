package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_usb extends c {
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-436207616);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(1.71356f, 43.2083f);
        pathInstancePath.cubicTo(1.71356f, 42.2881f, 1.82641f, 41.4027f, 2.0521f, 40.552f);
        pathInstancePath.cubicTo(2.29516f, 39.7013f, 2.58162f, 38.894f, 2.91148f, 38.1301f);
        pathInstancePath.lineTo(12.2344f, 16.6978f);
        pathInstancePath.cubicTo(13.0504f, 14.7881f, 14.2309f, 13.3558f, 15.7761f, 12.401f);
        pathInstancePath.cubicTo(17.3212f, 11.4287f, 19.1441f, 10.9426f, 21.2448f, 10.9426f);
        pathInstancePath.lineTo(42.4948f, 10.9426f);
        pathInstancePath.cubicTo(44.5955f, 10.9426f, 46.4184f, 11.4287f, 47.9636f, 12.401f);
        pathInstancePath.cubicTo(49.5087f, 13.3558f, 50.6893f, 14.7881f, 51.5052f, 16.6978f);
        pathInstancePath.lineTo(60.8021f, 38.1301f);
        pathInstancePath.cubicTo(61.132f, 38.9114f, 61.4184f, 39.7273f, 61.6615f, 40.578f);
        pathInstancePath.cubicTo(61.9045f, 41.4114f, 62.0261f, 42.2881f, 62.0261f, 43.2083f);
        pathInstancePath.cubicTo(62.0261f, 45.2569f, 61.5313f, 47.1232f, 60.5417f, 48.8072f);
        pathInstancePath.cubicTo(59.5521f, 50.4739f, 58.1979f, 51.7933f, 56.4792f, 52.7655f);
        pathInstancePath.cubicTo(54.7604f, 53.7378f, 52.7986f, 54.2239f, 50.5938f, 54.2239f);
        pathInstancePath.lineTo(13.1459f, 54.2239f);
        pathInstancePath.cubicTo(10.9584f, 54.2239f, 8.99655f, 53.7378f, 7.26044f, 52.7655f);
        pathInstancePath.cubicTo(5.54169f, 51.7933f, 4.18752f, 50.4739f, 3.19794f, 48.8072f);
        pathInstancePath.cubicTo(2.20835f, 47.1232f, 1.71356f, 45.2569f, 1.71356f, 43.2083f);
        pathInstancePath.close();
        pathInstancePath.moveTo(4.91669f, 43.2083f);
        pathInstancePath.cubicTo(4.91669f, 44.6839f, 5.26391f, 46.0121f, 5.95835f, 47.1926f);
        pathInstancePath.cubicTo(6.67016f, 48.3558f, 7.64238f, 49.2846f, 8.87502f, 49.9791f);
        pathInstancePath.cubicTo(10.125f, 50.6735f, 11.5486f, 51.0208f, 13.1459f, 51.0208f);
        pathInstancePath.lineTo(50.5938f, 51.0208f);
        pathInstancePath.cubicTo(52.2084f, 51.0208f, 53.632f, 50.6996f, 54.8646f, 50.0572f);
        pathInstancePath.cubicTo(56.0972f, 49.4148f, 57.0608f, 48.5121f, 57.7552f, 47.3489f);
        pathInstancePath.cubicTo(58.467f, 46.1683f, 58.8229f, 44.7881f, 58.8229f, 43.2083f);
        pathInstancePath.cubicTo(58.8229f, 41.7499f, 58.467f, 40.4305f, 57.7552f, 39.2499f);
        pathInstancePath.cubicTo(57.0608f, 38.052f, 56.0972f, 37.1145f, 54.8646f, 36.4374f);
        pathInstancePath.cubicTo(53.632f, 35.743f, 52.2084f, 35.3958f, 50.5938f, 35.3958f);
        pathInstancePath.lineTo(13.1459f, 35.3958f);
        pathInstancePath.cubicTo(11.5486f, 35.3958f, 10.125f, 35.743f, 8.87502f, 36.4374f);
        pathInstancePath.cubicTo(7.64238f, 37.1145f, 6.67016f, 38.052f, 5.95835f, 39.2499f);
        pathInstancePath.cubicTo(5.26391f, 40.4305f, 4.91669f, 41.7499f, 4.91669f, 43.2083f);
        pathInstancePath.close();
        pathInstancePath.moveTo(8.66669f, 33.2083f);
        pathInstancePath.cubicTo(9.32641f, 32.8784f, 10.0295f, 32.6267f, 10.7761f, 32.453f);
        pathInstancePath.cubicTo(11.54f, 32.2794f, 12.3299f, 32.1926f, 13.1459f, 32.1926f);
        pathInstancePath.lineTo(50.5938f, 32.1926f);
        pathInstancePath.cubicTo(51.4097f, 32.1926f, 52.191f, 32.2794f, 52.9375f, 32.453f);
        pathInstancePath.cubicTo(53.7014f, 32.6267f, 54.4132f, 32.8784f, 55.0729f, 33.2083f);
        pathInstancePath.lineTo(48.4063f, 17.5312f);
        pathInstancePath.cubicTo(47.8854f, 16.2812f, 47.1129f, 15.3437f, 46.0886f, 14.7187f);
        pathInstancePath.cubicTo(45.0816f, 14.0763f, 43.875f, 13.7551f, 42.4688f, 13.7551f);
        pathInstancePath.lineTo(21.2709f, 13.7551f);
        pathInstancePath.cubicTo(19.8646f, 13.7551f, 18.6493f, 14.0763f, 17.625f, 14.7187f);
        pathInstancePath.cubicTo(16.6181f, 15.3437f, 15.8542f, 16.2812f, 15.3334f, 17.5312f);
        pathInstancePath.lineTo(8.66669f, 33.2083f);
        pathInstancePath.close();
        pathInstancePath.moveTo(47.3646f, 43.2083f);
        pathInstancePath.cubicTo(47.3646f, 42.3749f, 47.6771f, 41.6458f, 48.3021f, 41.0208f);
        pathInstancePath.cubicTo(48.9445f, 40.3958f, 49.691f, 40.0833f, 50.5417f, 40.0833f);
        pathInstancePath.cubicTo(51.375f, 40.0833f, 52.1042f, 40.3958f, 52.7292f, 41.0208f);
        pathInstancePath.cubicTo(53.3542f, 41.6458f, 53.6667f, 42.3749f, 53.6667f, 43.2083f);
        pathInstancePath.cubicTo(53.6667f, 44.0763f, 53.3542f, 44.8142f, 52.7292f, 45.4218f);
        pathInstancePath.cubicTo(52.1042f, 46.0294f, 51.375f, 46.3333f, 50.5417f, 46.3333f);
        pathInstancePath.cubicTo(49.691f, 46.3333f, 48.9445f, 46.0381f, 48.3021f, 45.4478f);
        pathInstancePath.cubicTo(47.6771f, 44.8402f, 47.3646f, 44.0937f, 47.3646f, 43.2083f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}

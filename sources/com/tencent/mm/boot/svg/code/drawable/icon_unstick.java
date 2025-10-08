package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icon_unstick extends c {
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
            canvas.save();
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(12.78125f, 23.050781f);
            pathInstancePath.lineTo(45.51172f, 55.78125f);
            pathInstancePath.cubicTo(40.9375f, 59.609375f, 34.660156f, 61.972656f, 27.734375f, 61.972656f);
            pathInstancePath.cubicTo(24.875f, 61.972656f, 22.125f, 61.566406f, 19.5625f, 60.82422f);
            pathInstancePath.lineTo(12.003906f, 64.44922f);
            pathInstancePath.cubicTo(11.789062f, 64.55469f, 11.546875f, 64.59375f, 11.308594f, 64.56641f);
            pathInstancePath.cubicTo(10.613281f, 64.484375f, 10.117188f, 63.85547f, 10.199219f, 63.160156f);
            pathInstancePath.lineTo(10.964844f, 56.578125f);
            pathInstancePath.cubicTo(5.710938f, 52.628906f, 2.398438f, 46.86328f, 2.398438f, 40.433594f);
            pathInstancePath.cubicTo(2.398438f, 33.296875f, 6.488281f, 26.96875f, 12.78125f, 23.050781f);
            pathInstancePath.close();
            pathInstancePath.moveTo(12.910156f, 9.601562f);
            pathInstancePath.lineTo(22.644531f, 19.335938f);
            pathInstancePath.cubicTo(24.289062f, 19.050781f, 25.992188f, 18.898438f, 27.734375f, 18.898438f);
            pathInstancePath.cubicTo(41.726562f, 18.898438f, 53.070312f, 28.542969f, 53.070312f, 40.433594f);
            pathInstancePath.cubicTo(53.070312f, 43.13672f, 52.484375f, 45.722656f, 51.41797f, 48.10547f);
            pathInstancePath.lineTo(63.820312f, 60.51172f);
            pathInstancePath.lineTo(60.42578f, 63.90625f);
            pathInstancePath.lineTo(9.515625f, 12.992188f);
            pathInstancePath.close();
            pathInstancePath.moveTo(68.15234f, 25.253906f);
            pathInstancePath.cubicTo(68.23828f, 25.398438f, 68.30859f, 25.550781f, 68.36328f, 25.710938f);
            pathInstancePath.cubicTo(68.921875f, 27.246094f, 68.13281f, 28.941406f, 66.59766f, 29.5f);
            pathInstancePath.cubicTo(66.4375f, 29.558594f, 66.27734f, 29.601562f, 66.11328f, 29.632812f);
            pathInstancePath.lineTo(57.320312f, 31.222656f);
            pathInstancePath.cubicTo(56.546875f, 31.363281f, 55.804688f, 30.847656f, 55.664062f, 30.074219f);
            pathInstancePath.cubicTo(55.558594f, 29.480469f, 55.835938f, 28.882812f, 56.359375f, 28.582031f);
            pathInstancePath.lineTo(64.11719f, 24.152344f);
            pathInstancePath.cubicTo(65.53516f, 23.339844f, 67.34375f, 23.835938f, 68.15234f, 25.253906f);
            pathInstancePath.close();
            pathInstancePath.moveTo(60.859375f, 10.3125f);
            pathInstancePath.cubicTo(61.01172f, 10.421875f, 61.160156f, 10.542969f, 61.29297f, 10.679688f);
            pathInstancePath.cubicTo(62.60547f, 11.992188f, 62.60547f, 14.121094f, 61.29297f, 15.433594f);
            pathInstancePath.cubicTo(61.160156f, 15.566406f, 61.01172f, 15.6875f, 60.859375f, 15.800781f);
            pathInstancePath.lineTo(51.63672f, 22.320312f);
            pathInstancePath.cubicTo(50.992188f, 22.777344f, 50.10547f, 22.625f, 49.648438f, 21.980469f);
            pathInstancePath.cubicTo(49.30078f, 21.488281f, 49.30078f, 20.828125f, 49.648438f, 20.335938f);
            pathInstancePath.lineTo(56.171875f, 11.113281f);
            pathInstancePath.cubicTo(57.246094f, 9.597656f, 59.34375f, 9.238281f, 60.859375f, 10.3125f);
            pathInstancePath.close();
            pathInstancePath.moveTo(45.066406f, 4.605469f);
            pathInstancePath.cubicTo(45.23047f, 4.636719f, 45.390625f, 4.679688f, 45.546875f, 4.738281f);
            pathInstancePath.cubicTo(47.08203f, 5.292969f, 47.875f, 6.992188f, 47.316406f, 8.523438f);
            pathInstancePath.cubicTo(47.257812f, 8.679688f, 47.1875f, 8.832031f, 47.10547f, 8.980469f);
            pathInstancePath.lineTo(42.67578f, 16.730469f);
            pathInstancePath.cubicTo(42.289062f, 17.414062f, 41.41797f, 17.652344f, 40.734375f, 17.261719f);
            pathInstancePath.cubicTo(40.20703f, 16.960938f, 39.929688f, 16.363281f, 40.039062f, 15.769531f);
            pathInstancePath.lineTo(41.628906f, 6.988281f);
            pathInstancePath.cubicTo(41.921875f, 5.378906f, 43.45703f, 4.316406f, 45.066406f, 4.605469f);
            pathInstancePath.close();
            pathInstancePath.moveTo(45.066406f, 4.605469f);
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}

package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_fans extends c {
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
        pathInstancePath.moveTo(37.328125f, 10.089844f);
        pathInstancePath.cubicTo(37.91797f, 10.378906f, 38.398438f, 10.859375f, 38.691406f, 11.449219f);
        pathInstancePath.lineTo(45.69922f, 25.652344f);
        pathInstancePath.lineTo(53.59375f, 26.796875f);
        pathInstancePath.cubicTo(55.464844f, 24.78125f, 57.0625f, 22.734375f, 58.289062f, 20.710938f);
        pathInstancePath.cubicTo(57.23828f, 22.816406f, 55.933594f, 24.898438f, 54.441406f, 26.921875f);
        pathInstancePath.lineTo(61.371094f, 27.929688f);
        pathInstancePath.cubicTo(63.007812f, 28.167969f, 64.14453f, 29.6875f, 63.90625f, 31.328125f);
        pathInstancePath.cubicTo(63.8125f, 31.980469f, 63.503906f, 32.585938f, 63.03125f, 33.046875f);
        pathInstancePath.lineTo(51.691406f, 44.097656f);
        pathInstancePath.lineTo(54.371094f, 59.70703f);
        pathInstancePath.cubicTo(54.648438f, 61.339844f, 53.55078f, 62.890625f, 51.91797f, 63.171875f);
        pathInstancePath.cubicTo(51.26953f, 63.28125f, 50.601562f, 63.17578f, 50.015625f, 62.867188f);
        pathInstancePath.lineTo(36.0f, 55.5f);
        pathInstancePath.lineTo(21.984375f, 62.867188f);
        pathInstancePath.cubicTo(20.515625f, 63.640625f, 18.703125f, 63.07422f, 17.933594f, 61.609375f);
        pathInstancePath.cubicTo(17.625f, 61.027344f, 17.519531f, 60.35547f, 17.628906f, 59.70703f);
        pathInstancePath.lineTo(18.9375f, 52.07422f);
        pathInstancePath.cubicTo(9.769531f, 54.507812f, 4.464844f, 51.492188f, 10.753906f, 39.58203f);
        pathInstancePath.cubicTo(7.800781f, 47.5f, 12.328125f, 49.390625f, 19.699219f, 47.652344f);
        pathInstancePath.lineTo(20.308594f, 44.097656f);
        pathInstancePath.lineTo(8.96875f, 33.046875f);
        pathInstancePath.cubicTo(7.78125f, 31.890625f, 7.757812f, 29.988281f, 8.914062f, 28.804688f);
        pathInstancePath.cubicTo(9.375f, 28.332031f, 9.976562f, 28.023438f, 10.628906f, 27.929688f);
        pathInstancePath.lineTo(26.300781f, 25.652344f);
        pathInstancePath.lineTo(33.308594f, 11.449219f);
        pathInstancePath.cubicTo(34.04297f, 9.964844f, 35.84375f, 9.355469f, 37.328125f, 10.089844f);
        pathInstancePath.close();
        pathInstancePath.moveTo(22.808594f, 50.8125f);
        pathInstancePath.lineTo(21.382812f, 59.117188f);
        pathInstancePath.lineTo(36.0f, 51.433594f);
        pathInstancePath.lineTo(50.617188f, 59.117188f);
        pathInstancePath.lineTo(47.82422f, 42.84375f);
        pathInstancePath.lineTo(59.648438f, 31.316406f);
        pathInstancePath.lineTo(51.83203f, 30.179688f);
        pathInstancePath.cubicTo(43.80078f, 39.496094f, 32.101562f, 47.277344f, 22.808594f, 50.8125f);
        pathInstancePath.close();
        pathInstancePath.moveTo(36.0f, 14.132812f);
        pathInstancePath.lineTo(28.691406f, 28.941406f);
        pathInstancePath.lineTo(12.351562f, 31.316406f);
        pathInstancePath.lineTo(24.175781f, 42.84375f);
        pathInstancePath.lineTo(23.546875f, 46.51172f);
        pathInstancePath.cubicTo(31.980469f, 43.558594f, 42.628906f, 37.16797f, 50.40625f, 29.972656f);
        pathInstancePath.lineTo(43.308594f, 28.941406f);
        pathInstancePath.close();
        pathInstancePath.moveTo(60.097656f, 6.023438f);
        pathInstancePath.cubicTo(60.183594f, 6.054688f, 60.253906f, 6.121094f, 60.285156f, 6.210938f);
        pathInstancePath.lineTo(61.910156f, 10.96875f);
        pathInstancePath.lineTo(66.66797f, 12.59375f);
        pathInstancePath.cubicTo(66.82422f, 12.648438f, 66.91016f, 12.820312f, 66.85547f, 12.976562f);
        pathInstancePath.cubicTo(66.82422f, 13.0625f, 66.75781f, 13.132812f, 66.66797f, 13.164062f);
        pathInstancePath.lineTo(61.910156f, 14.789062f);
        pathInstancePath.lineTo(60.285156f, 19.546875f);
        pathInstancePath.cubicTo(60.23047f, 19.703125f, 60.058594f, 19.789062f, 59.902344f, 19.734375f);
        pathInstancePath.cubicTo(59.816406f, 19.703125f, 59.746094f, 19.636719f, 59.714844f, 19.546875f);
        pathInstancePath.lineTo(58.089844f, 14.789062f);
        pathInstancePath.lineTo(53.33203f, 13.164062f);
        pathInstancePath.cubicTo(53.17578f, 13.109375f, 53.089844f, 12.9375f, 53.14453f, 12.78125f);
        pathInstancePath.cubicTo(53.17578f, 12.695312f, 53.242188f, 12.625f, 53.33203f, 12.59375f);
        pathInstancePath.lineTo(58.089844f, 10.96875f);
        pathInstancePath.lineTo(59.714844f, 6.210938f);
        pathInstancePath.cubicTo(59.76953f, 6.054688f, 59.941406f, 5.96875f, 60.097656f, 6.023438f);
        pathInstancePath.close();
        pathInstancePath.moveTo(60.097656f, 6.023438f);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}

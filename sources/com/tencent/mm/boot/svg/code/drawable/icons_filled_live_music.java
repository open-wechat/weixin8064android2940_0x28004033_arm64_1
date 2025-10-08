package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_live_music extends c {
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
            pathInstancePath.moveTo(63.48828f, 17.089844f);
            pathInstancePath.cubicTo(63.503906f, 17.226562f, 63.5f, 17.367188f, 63.472656f, 17.503906f);
            pathInstancePath.lineTo(56.785156f, 55.429688f);
            pathInstancePath.cubicTo(56.066406f, 59.51172f, 52.17578f, 62.234375f, 48.097656f, 61.515625f);
            pathInstancePath.cubicTo(44.01953f, 60.796875f, 41.296875f, 56.90625f, 42.015625f, 52.828125f);
            pathInstancePath.cubicTo(42.703125f, 48.910156f, 46.316406f, 46.242188f, 50.214844f, 46.671875f);
            pathInstancePath.lineTo(50.703125f, 46.742188f);
            pathInstancePath.cubicTo(52.21875f, 47.01172f, 53.66797f, 46.089844f, 54.097656f, 44.652344f);
            pathInstancePath.lineTo(54.179688f, 44.308594f);
            pathInstancePath.lineTo(57.08203f, 27.851562f);
            pathInstancePath.lineTo(33.804688f, 30.273438f);
            pathInstancePath.lineTo(29.15625f, 56.652344f);
            pathInstancePath.cubicTo(28.464844f, 60.566406f, 24.851562f, 63.234375f, 20.953125f, 62.804688f);
            pathInstancePath.lineTo(20.464844f, 62.734375f);
            pathInstancePath.cubicTo(16.386719f, 62.015625f, 13.664062f, 58.125f, 14.382812f, 54.046875f);
            pathInstancePath.cubicTo(15.074219f, 50.132812f, 18.6875f, 47.464844f, 22.582031f, 47.89453f);
            pathInstancePath.lineTo(23.070312f, 47.964844f);
            pathInstancePath.cubicTo(23.070312f, 47.964844f, 23.074219f, 47.964844f, 23.074219f, 47.964844f);
            pathInstancePath.cubicTo(24.703125f, 48.25f, 26.261719f, 47.164062f, 26.546875f, 45.53125f);
            pathInstancePath.cubicTo(26.550781f, 45.527344f, 26.550781f, 45.523438f, 26.550781f, 45.523438f);
            pathInstancePath.lineTo(30.84375f, 21.167969f);
            pathInstancePath.cubicTo(31.074219f, 19.851562f, 32.152344f, 18.84375f, 33.484375f, 18.707031f);
            pathInstancePath.lineTo(61.839844f, 15.753906f);
            pathInstancePath.cubicTo(62.664062f, 15.667969f, 63.402344f, 16.265625f, 63.48828f, 17.089844f);
            pathInstancePath.close();
            pathInstancePath.moveTo(23.992188f, 8.25f);
            pathInstancePath.cubicTo(24.699219f, 11.226562f, 22.863281f, 14.210938f, 19.886719f, 14.921875f);
            pathInstancePath.cubicTo(19.75f, 14.953125f, 19.613281f, 14.980469f, 19.476562f, 15.003906f);
            pathInstancePath.lineTo(16.6875f, 15.449219f);
            pathInstancePath.lineTo(20.828125f, 30.902344f);
            pathInstancePath.cubicTo(21.6875f, 34.10547f, 19.789062f, 37.39453f, 16.585938f, 38.25f);
            pathInstancePath.cubicTo(13.386719f, 39.109375f, 10.097656f, 37.210938f, 9.238281f, 34.007812f);
            pathInstancePath.cubicTo(8.417969f, 30.953125f, 10.113281f, 27.816406f, 13.050781f, 26.792969f);
            pathInstancePath.lineTo(13.480469f, 26.660156f);
            pathInstancePath.cubicTo(14.195312f, 26.46875f, 14.648438f, 25.796875f, 14.589844f, 25.085938f);
            pathInstancePath.lineTo(14.542969f, 24.820312f);
            pathInstancePath.lineTo(11.121094f, 12.058594f);
            pathInstancePath.cubicTo(10.902344f, 11.257812f, 11.375f, 10.433594f, 12.175781f, 10.21875f);
            pathInstancePath.cubicTo(12.257812f, 10.195312f, 12.34375f, 10.179688f, 12.429688f, 10.171875f);
            pathInstancePath.cubicTo(15.402344f, 9.886719f, 17.597656f, 9.636719f, 19.015625f, 9.414062f);
            pathInstancePath.cubicTo(20.699219f, 9.152344f, 22.359375f, 8.761719f, 23.992188f, 8.25f);
            pathInstancePath.close();
            pathInstancePath.moveTo(23.992188f, 8.25f);
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}

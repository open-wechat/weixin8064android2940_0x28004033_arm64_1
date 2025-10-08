package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_finder_game extends c {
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
            pathInstancePath.moveTo(50.910156f, 15.0f);
            pathInstancePath.cubicTo(56.820312f, 15.0f, 63.734375f, 20.710938f, 65.40234f, 36.746094f);
            pathInstancePath.cubicTo(66.61328f, 48.390625f, 65.99609f, 55.214844f, 63.453125f, 58.222656f);
            pathInstancePath.cubicTo(62.460938f, 59.402344f, 61.17578f, 60.0f, 59.648438f, 60.0f);
            pathInstancePath.cubicTo(55.71875f, 60.0f, 53.48047f, 57.503906f, 50.878906f, 54.621094f);
            pathInstancePath.cubicTo(49.960938f, 53.601562f, 49.007812f, 52.539062f, 47.90625f, 51.48828f);
            pathInstancePath.cubicTo(45.0f, 48.73828f, 42.07422f, 48.35547f, 39.347656f, 48.35547f);
            pathInstancePath.cubicTo(38.86328f, 48.35547f, 38.382812f, 48.371094f, 37.92578f, 48.382812f);
            pathInstancePath.cubicTo(37.48828f, 48.39453f, 37.0625f, 48.402344f, 36.660156f, 48.402344f);
            pathInstancePath.lineTo(35.347656f, 48.402344f);
            pathInstancePath.cubicTo(34.945312f, 48.402344f, 34.51953f, 48.390625f, 34.078125f, 48.382812f);
            pathInstancePath.cubicTo(33.625f, 48.371094f, 33.148438f, 48.35547f, 32.65625f, 48.35547f);
            pathInstancePath.cubicTo(29.925781f, 48.35547f, 27.003906f, 48.73828f, 24.101562f, 51.48828f);
            pathInstancePath.cubicTo(22.992188f, 52.539062f, 22.042969f, 53.597656f, 21.121094f, 54.621094f);
            pathInstancePath.cubicTo(18.527344f, 57.503906f, 16.28125f, 60.0f, 12.351562f, 60.0f);
            pathInstancePath.cubicTo(10.824219f, 60.0f, 9.542969f, 59.402344f, 8.546875f, 58.222656f);
            pathInstancePath.cubicTo(6.003906f, 55.20703f, 5.386719f, 48.382812f, 6.597656f, 36.746094f);
            pathInstancePath.cubicTo(8.273438f, 20.710938f, 15.179688f, 15.0f, 21.089844f, 15.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(27.300781f, 27.0f);
            pathInstancePath.lineTo(23.699219f, 27.0f);
            pathInstancePath.lineTo(23.699219f, 31.195312f);
            pathInstancePath.lineTo(19.5f, 31.199219f);
            pathInstancePath.lineTo(19.5f, 34.80078f);
            pathInstancePath.lineTo(23.699219f, 34.796875f);
            pathInstancePath.lineTo(23.699219f, 39.0f);
            pathInstancePath.lineTo(27.300781f, 39.0f);
            pathInstancePath.lineTo(27.300781f, 34.796875f);
            pathInstancePath.lineTo(31.5f, 34.80078f);
            pathInstancePath.lineTo(31.5f, 31.199219f);
            pathInstancePath.lineTo(27.300781f, 31.195312f);
            pathInstancePath.close();
            pathInstancePath.moveTo(48.0f, 27.0f);
            pathInstancePath.cubicTo(44.6875f, 27.0f, 42.0f, 29.6875f, 42.0f, 33.0f);
            pathInstancePath.cubicTo(42.0f, 36.3125f, 44.6875f, 39.0f, 48.0f, 39.0f);
            pathInstancePath.cubicTo(51.3125f, 39.0f, 54.0f, 36.3125f, 54.0f, 33.0f);
            pathInstancePath.cubicTo(54.0f, 29.6875f, 51.3125f, 27.0f, 48.0f, 27.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(48.0f, 30.601562f);
            pathInstancePath.cubicTo(49.32422f, 30.601562f, 50.398438f, 31.675781f, 50.398438f, 33.0f);
            pathInstancePath.cubicTo(50.398438f, 34.32422f, 49.32422f, 35.398438f, 48.0f, 35.398438f);
            pathInstancePath.cubicTo(46.67578f, 35.398438f, 45.601562f, 34.32422f, 45.601562f, 33.0f);
            pathInstancePath.cubicTo(45.601562f, 31.675781f, 46.67578f, 30.601562f, 48.0f, 30.601562f);
            pathInstancePath.close();
            pathInstancePath.moveTo(48.0f, 30.601562f);
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}

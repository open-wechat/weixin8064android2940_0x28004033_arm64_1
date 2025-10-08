package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_feed_dislike extends c {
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
        pathInstancePath.moveTo(13.960938f, 19.054688f);
        pathInstancePath.lineTo(16.507812f, 21.597656f);
        pathInstancePath.cubicTo(16.386719f, 21.707031f, 16.269531f, 21.820312f, 16.152344f, 21.9375f);
        pathInstancePath.cubicTo(11.746094f, 26.34375f, 11.695312f, 33.46875f, 15.988281f, 37.898438f);
        pathInstancePath.lineTo(36.941406f, 58.851562f);
        pathInstancePath.lineTo(45.347656f, 50.4375f);
        pathInstancePath.lineTo(47.890625f, 52.984375f);
        pathInstancePath.lineTo(39.0625f, 61.820312f);
        pathInstancePath.cubicTo(37.890625f, 62.992188f, 35.992188f, 62.992188f, 34.820312f, 61.820312f);
        pathInstancePath.lineTo(13.445312f, 40.445312f);
        pathInstancePath.cubicTo(7.75f, 34.57422f, 7.804688f, 25.195312f, 13.605469f, 19.394531f);
        pathInstancePath.close();
        pathInstancePath.moveTo(14.089844f, 9.0f);
        pathInstancePath.lineTo(20.546875f, 15.453125f);
        pathInstancePath.cubicTo(25.496094f, 14.210938f, 30.949219f, 15.523438f, 34.820312f, 19.394531f);
        pathInstancePath.cubicTo(35.367188f, 19.941406f, 36.07422f, 20.625f, 36.941406f, 21.441406f);
        pathInstancePath.cubicTo(37.808594f, 20.625f, 38.515625f, 19.941406f, 39.0625f, 19.394531f);
        pathInstancePath.cubicTo(44.921875f, 13.535156f, 54.41797f, 13.535156f, 60.277344f, 19.394531f);
        pathInstancePath.cubicTo(66.078125f, 25.195312f, 66.13281f, 34.57422f, 60.4375f, 40.441406f);
        pathInstancePath.lineTo(52.984375f, 47.890625f);
        pathInstancePath.lineTo(64.27344f, 59.183594f);
        pathInstancePath.lineTo(61.73047f, 61.73047f);
        pathInstancePath.lineTo(11.546875f, 11.546875f);
        pathInstancePath.close();
        pathInstancePath.moveTo(23.703125f, 18.613281f);
        pathInstancePath.lineTo(50.4375f, 45.347656f);
        pathInstancePath.lineTo(57.85547f, 37.933594f);
        pathInstancePath.cubicTo(62.1875f, 33.46875f, 62.13672f, 26.34375f, 57.73047f, 21.9375f);
        pathInstancePath.cubicTo(53.277344f, 17.488281f, 46.058594f, 17.488281f, 41.609375f, 21.9375f);
        pathInstancePath.cubicTo(41.03125f, 22.515625f, 40.30078f, 23.222656f, 39.410156f, 24.058594f);
        pathInstancePath.lineTo(36.941406f, 26.386719f);
        pathInstancePath.lineTo(34.472656f, 24.058594f);
        pathInstancePath.cubicTo(33.58203f, 23.222656f, 32.851562f, 22.515625f, 32.273438f, 21.9375f);
        pathInstancePath.cubicTo(29.917969f, 19.582031f, 26.789062f, 18.472656f, 23.703125f, 18.613281f);
        pathInstancePath.close();
        pathInstancePath.moveTo(23.703125f, 18.613281f);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}

package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_icons_filled_gift extends c {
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
        pathInstancePath.moveTo(60.0f, 39.0f);
        pathInstancePath.lineTo(60.0f, 60.0f);
        pathInstancePath.cubicTo(60.0f, 61.65625f, 58.65625f, 63.0f, 57.0f, 63.0f);
        pathInstancePath.lineTo(38.25f, 62.996094f);
        pathInstancePath.lineTo(38.25f, 39.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(33.75f, 39.0f);
        pathInstancePath.lineTo(33.75f, 62.996094f);
        pathInstancePath.lineTo(15.0f, 63.0f);
        pathInstancePath.cubicTo(13.34375f, 63.0f, 12.0f, 61.65625f, 12.0f, 60.0f);
        pathInstancePath.lineTo(12.0f, 39.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(46.5f, 12.0f);
        pathInstancePath.lineTo(45.984375f, 12.007812f);
        pathInstancePath.cubicTo(43.242188f, 12.152344f, 40.941406f, 14.113281f, 40.339844f, 16.765625f);
        pathInstancePath.lineTo(40.253906f, 17.242188f);
        pathInstancePath.lineTo(39.703125f, 21.0f);
        pathInstancePath.lineTo(46.5f, 21.0f);
        pathInstancePath.cubicTo(48.839844f, 21.0f, 50.76172f, 19.214844f, 50.98047f, 16.933594f);
        pathInstancePath.lineTo(51.0f, 16.5f);
        pathInstancePath.cubicTo(51.0f, 14.160156f, 49.214844f, 12.238281f, 46.933594f, 12.019531f);
        pathInstancePath.close();
        pathInstancePath.moveTo(25.6875f, 12.0f);
        pathInstancePath.lineTo(25.5f, 12.0f);
        pathInstancePath.cubicTo(23.015625f, 12.0f, 21.0f, 14.015625f, 21.0f, 16.5f);
        pathInstancePath.cubicTo(21.0f, 18.839844f, 22.785156f, 20.761719f, 25.066406f, 20.980469f);
        pathInstancePath.lineTo(25.5f, 21.0f);
        pathInstancePath.lineTo(32.296875f, 21.0f);
        pathInstancePath.lineTo(31.746094f, 17.242188f);
        pathInstancePath.cubicTo(31.355469f, 14.558594f, 29.261719f, 12.492188f, 26.65625f, 12.078125f);
        pathInstancePath.lineTo(26.164062f, 12.019531f);
        pathInstancePath.close();
        pathInstancePath.moveTo(9.0f, 24.0f);
        pathInstancePath.cubicTo(9.0f, 22.34375f, 10.34375f, 21.0f, 12.0f, 21.0f);
        pathInstancePath.lineTo(17.707031f, 21.003906f);
        pathInstancePath.cubicTo(16.9375f, 19.679688f, 16.5f, 18.140625f, 16.5f, 16.5f);
        pathInstancePath.cubicTo(16.5f, 11.707031f, 20.246094f, 7.789062f, 24.972656f, 7.515625f);
        pathInstancePath.lineTo(25.6875f, 7.5f);
        pathInstancePath.cubicTo(30.617188f, 7.5f, 34.847656f, 10.878906f, 36.003906f, 15.578125f);
        pathInstancePath.cubicTo(37.109375f, 11.058594f, 41.066406f, 7.761719f, 45.75f, 7.515625f);
        pathInstancePath.lineTo(46.5f, 7.5f);
        pathInstancePath.cubicTo(51.46875f, 7.5f, 55.5f, 11.53125f, 55.5f, 16.5f);
        pathInstancePath.cubicTo(55.5f, 18.140625f, 55.0625f, 19.679688f, 54.29297f, 21.003906f);
        pathInstancePath.lineTo(60.0f, 21.0f);
        pathInstancePath.cubicTo(61.65625f, 21.0f, 63.0f, 22.34375f, 63.0f, 24.0f);
        pathInstancePath.lineTo(63.0f, 34.5f);
        pathInstancePath.lineTo(9.0f, 34.5f);
        pathInstancePath.close();
        pathInstancePath.moveTo(9.0f, 24.0f);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}

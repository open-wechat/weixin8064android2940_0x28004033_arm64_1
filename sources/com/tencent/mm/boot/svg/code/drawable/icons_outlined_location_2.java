package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_location_2 extends c {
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
        c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-436207616);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(36.0f, 7.5f);
        pathInstancePath.cubicTo(48.426407f, 7.5f, 58.5f, 17.502045f, 58.5f, 29.840193f);
        pathInstancePath.cubicTo(58.5f, 37.801018f, 53.917423f, 45.823196f, 49.09366f, 52.06238f);
        pathInstancePath.lineTo(48.019505f, 53.41877f);
        pathInstancePath.lineTo(46.947998f, 54.711956f);
        pathInstancePath.lineTo(46.416546f, 55.333447f);
        pathInstancePath.lineTo(46.416546f, 55.333447f);
        pathInstancePath.lineTo(45.36886f, 56.523407f);
        pathInstancePath.lineTo(44.35029f, 57.638927f);
        pathInstancePath.lineTo(43.371418f, 58.675507f);
        pathInstancePath.lineTo(42.000717f, 60.072525f);
        pathInstancePath.lineTo(40.778893f, 61.266632f);
        pathInstancePath.lineTo(39.741684f, 62.242645f);
        pathInstancePath.lineTo(38.076416f, 63.72601f);
        pathInstancePath.cubicTo(37.033005f, 64.67709f, 35.37659f, 64.746994f, 34.22446f, 63.96144f);
        pathInstancePath.lineTo(33.635967f, 63.479675f);
        pathInstancePath.lineTo(32.258316f, 62.242645f);
        pathInstancePath.lineTo(30.83258f, 60.89208f);
        pathInstancePath.lineTo(29.999285f, 60.072525f);
        pathInstancePath.lineTo(28.62858f, 58.675507f);
        pathInstancePath.lineTo(27.649712f, 57.638927f);
        pathInstancePath.lineTo(26.63114f, 56.523407f);
        pathInstancePath.lineTo(25.583454f, 55.333447f);
        pathInstancePath.lineTo(25.052002f, 54.711956f);
        pathInstancePath.lineTo(25.052002f, 54.711956f);
        pathInstancePath.lineTo(23.980495f, 53.41877f);
        pathInstancePath.lineTo(22.906342f, 52.06238f);
        pathInstancePath.cubicTo(18.082577f, 45.823196f, 13.5f, 37.801018f, 13.5f, 29.840193f);
        pathInstancePath.cubicTo(13.5f, 17.502045f, 23.573593f, 7.5f, 36.0f, 7.5f);
        pathInstancePath.close();
        pathInstancePath.moveTo(36.0f, 14.1f);
        pathInstancePath.cubicTo(27.427979f, 14.1f, 20.45646f, 20.809223f, 20.113243f, 29.192137f);
        pathInstancePath.lineTo(20.1f, 29.840193f);
        pathInstancePath.cubicTo(20.1f, 30.020752f, 20.103458f, 30.202772f, 20.110373f, 30.386261f);
        pathInstancePath.cubicTo(20.314962f, 35.8151f, 23.523222f, 42.29678f, 28.861837f, 48.957825f);
        pathInstancePath.cubicTo(30.91333f, 51.517498f, 33.125935f, 53.914043f, 35.33602f, 56.06538f);
        pathInstancePath.lineTo(36.0f, 56.703f);
        pathInstancePath.lineTo(36.66398f, 56.06538f);
        pathInstancePath.cubicTo(38.874065f, 53.914043f, 41.08667f, 51.517498f, 43.138165f, 48.957825f);
        pathInstancePath.cubicTo(48.476776f, 42.29678f, 51.685036f, 35.8151f, 51.88963f, 30.386261f);
        pathInstancePath.lineTo(51.9f, 29.840193f);
        pathInstancePath.cubicTo(51.9f, 21.157696f, 44.791817f, 14.1f, 36.0f, 14.1f);
        pathInstancePath.close();
        pathInstancePath.moveTo(36.0f, 19.5f);
        pathInstancePath.cubicTo(41.79899f, 19.5f, 46.5f, 24.20101f, 46.5f, 30.0f);
        pathInstancePath.cubicTo(46.5f, 35.79899f, 41.79899f, 40.5f, 36.0f, 40.5f);
        pathInstancePath.cubicTo(30.20101f, 40.5f, 25.5f, 35.79899f, 25.5f, 30.0f);
        pathInstancePath.cubicTo(25.5f, 24.20101f, 30.20101f, 19.5f, 36.0f, 19.5f);
        pathInstancePath.close();
        pathInstancePath.moveTo(36.0f, 26.1f);
        pathInstancePath.cubicTo(33.84609f, 26.1f, 32.1f, 27.84609f, 32.1f, 30.0f);
        pathInstancePath.cubicTo(32.1f, 32.15391f, 33.84609f, 33.9f, 36.0f, 33.9f);
        pathInstancePath.cubicTo(38.15391f, 33.9f, 39.9f, 32.15391f, 39.9f, 30.0f);
        pathInstancePath.cubicTo(39.9f, 27.84609f, 38.15391f, 26.1f, 36.0f, 26.1f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}

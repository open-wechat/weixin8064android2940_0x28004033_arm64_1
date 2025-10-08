package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import com.tencent.thumbplayer.core.common.TPPixelFormat;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_live_gift_bg extends c {
    private final int width = TPPixelFormat.TP_PIX_FMT_MEDIACODEC;
    private final int height = 171;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return TPPixelFormat.TP_PIX_FMT_MEDIACODEC;
        }
        if (i16 == 1) {
            return 171;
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
        paintInstancePaint3.setColor(-3873);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(51.7361f, 0.0263672f);
        pathInstancePath.cubicTo(66.8847f, 0.0263672f, 79.8901f, 10.3861f, 83.4459f, 24.8017f);
        pathInstancePath.cubicTo(86.8486f, 10.9376f, 99.0094f, 0.824498f, 113.411f, 0.0714482f);
        pathInstancePath.lineTo(115.715f, 0.0263672f);
        pathInstancePath.cubicTo(130.995f, 0.0263672f, 143.382f, 12.3854f, 143.382f, 27.6311f);
        pathInstancePath.cubicTo(143.382f, 32.6619f, 142.033f, 37.3783f, 139.677f, 41.4401f);
        pathInstancePath.lineTo(157.215f, 41.4335f);
        pathInstancePath.cubicTo(162.309f, 41.4335f, 166.437f, 45.5532f, 166.437f, 50.6351f);
        pathInstancePath.lineTo(166.437f, 96.643f);
        pathInstancePath.lineTo(157.215f, 96.643f);
        pathInstancePath.lineTo(157.215f, 161.054f);
        pathInstancePath.cubicTo(157.215f, 166.136f, 153.086f, 170.256f, 147.993f, 170.256f);
        pathInstancePath.lineTo(18.8819f, 170.256f);
        pathInstancePath.cubicTo(13.7887f, 170.256f, 9.65972f, 166.136f, 9.65972f, 161.054f);
        pathInstancePath.lineTo(9.65972f, 96.643f);
        pathInstancePath.lineTo(0.4375f, 96.643f);
        pathInstancePath.lineTo(0.4375f, 50.6351f);
        pathInstancePath.cubicTo(0.4375f, 45.5532f, 4.56643f, 41.4335f, 9.65972f, 41.4335f);
        pathInstancePath.lineTo(27.1982f, 41.4401f);
        pathInstancePath.cubicTo(24.8418f, 37.3783f, 23.4931f, 32.6619f, 23.4931f, 27.6311f);
        pathInstancePath.cubicTo(23.4931f, 12.3854f, 35.8798f, 0.0263672f, 51.1597f, 0.0263672f);
        pathInstancePath.lineTo(51.7361f, 0.0263672f);
        pathInstancePath.close();
        pathInstancePath.moveTo(51.7361f, 11.0683f);
        pathInstancePath.lineTo(51.1597f, 11.0683f);
        pathInstancePath.cubicTo(41.9918f, 11.0683f, 34.5597f, 18.4837f, 34.5597f, 27.6311f);
        pathInstancePath.cubicTo(34.5597f, 33.3958f, 37.5114f, 38.4727f, 41.9891f, 41.4392f);
        pathInstancePath.lineTo(74.8424f, 41.4335f);
        pathInstancePath.lineTo(73.104f, 29.5047f);
        pathInstancePath.cubicTo(71.7079f, 19.9531f, 64.1649f, 12.629f, 54.8282f, 11.2885f);
        pathInstancePath.lineTo(53.2562f, 11.1211f);
        pathInstancePath.lineTo(51.7361f, 11.0683f);
        pathInstancePath.close();
        pathInstancePath.moveTo(115.715f, 11.0683f);
        pathInstancePath.lineTo(115.139f, 11.0683f);
        pathInstancePath.cubicTo(104.927f, 11.0683f, 96.1885f, 18.1885f, 94.0428f, 28.0115f);
        pathInstancePath.lineTo(93.771f, 29.5047f);
        pathInstancePath.lineTo(92.0234f, 41.4335f);
        pathInstancePath.lineTo(124.888f, 41.4379f);
        pathInstancePath.cubicTo(129.009f, 38.7066f, 131.837f, 34.1873f, 132.26f, 28.9895f);
        pathInstancePath.lineTo(132.315f, 27.6311f);
        pathInstancePath.cubicTo(132.315f, 18.9411f, 125.608f, 11.8141f, 117.077f, 11.1232f);
        pathInstancePath.lineTo(115.715f, 11.0683f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}

package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class news_filled extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 24;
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
        paintInstancePaint3.setColor(-16777216);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(7.39055f, 10.3148f);
        pathInstancePath.lineTo(4.06097f, 12.2024f);
        pathInstancePath.lineTo(2.94388f, 8.07319f);
        pathInstancePath.cubicTo(2.75951f, 7.38678f, 3.17164f, 6.67891f, 3.86575f, 6.49658f);
        pathInstancePath.lineTo(8.03044f, 5.39187f);
        pathInstancePath.lineTo(8.04128f, 9.18862f);
        pathInstancePath.cubicTo(8.04128f, 9.64981f, 7.79184f, 10.0788f, 7.39055f, 10.3148f);
        pathInstancePath.close();
        pathInstancePath.moveTo(8.04128f, 15.2055f);
        pathInstancePath.lineTo(8.03044f, 19.0023f);
        pathInstancePath.lineTo(3.86575f, 17.8976f);
        pathInstancePath.cubicTo(3.17164f, 17.7152f, 2.75951f, 17.0074f, 2.94388f, 16.3209f);
        pathInstancePath.lineTo(4.06097f, 12.2024f);
        pathInstancePath.lineTo(7.39055f, 14.0901f);
        pathInstancePath.cubicTo(7.79184f, 14.3153f, 8.04128f, 14.7443f, 8.04128f, 15.2055f);
        pathInstancePath.close();
        pathInstancePath.moveTo(12.6615f, 17.0932f);
        pathInstancePath.lineTo(15.9802f, 19.0023f);
        pathInstancePath.lineTo(12.9218f, 22.0161f);
        pathInstancePath.cubicTo(12.412f, 22.5202f, 11.5878f, 22.5202f, 11.078f, 22.0161f);
        pathInstancePath.lineTo(8.03044f, 19.0023f);
        pathInstancePath.lineTo(11.3492f, 17.0932f);
        pathInstancePath.cubicTo(11.7505f, 16.8572f, 12.2493f, 16.8572f, 12.6615f, 17.0932f);
        pathInstancePath.close();
        pathInstancePath.moveTo(16.6093f, 14.0794f);
        pathInstancePath.lineTo(19.9388f, 12.1917f);
        pathInstancePath.lineTo(21.0559f, 16.3102f);
        pathInstancePath.cubicTo(21.2403f, 16.9966f, 20.8282f, 17.7045f, 20.1341f, 17.8868f);
        pathInstancePath.lineTo(15.9694f, 18.9915f);
        pathInstancePath.lineTo(15.9585f, 15.1948f);
        pathInstancePath.cubicTo(15.9585f, 14.7443f, 16.208f, 14.3153f, 16.6093f, 14.0794f);
        pathInstancePath.close();
        pathInstancePath.moveTo(15.9585f, 9.18862f);
        pathInstancePath.lineTo(15.9694f, 5.39187f);
        pathInstancePath.lineTo(20.1341f, 6.49658f);
        pathInstancePath.cubicTo(20.8282f, 6.67891f, 21.2403f, 7.38678f, 21.0559f, 8.07319f);
        pathInstancePath.lineTo(19.9388f, 12.1917f);
        pathInstancePath.lineTo(16.6093f, 10.3041f);
        pathInstancePath.cubicTo(16.208f, 10.0788f, 15.9585f, 9.64981f, 15.9585f, 9.18862f);
        pathInstancePath.close();
        pathInstancePath.moveTo(11.3492f, 7.30097f);
        pathInstancePath.lineTo(8.03044f, 5.39187f);
        pathInstancePath.lineTo(11.078f, 2.37807f);
        pathInstancePath.cubicTo(11.5878f, 1.87398f, 12.412f, 1.87398f, 12.9218f, 2.37807f);
        pathInstancePath.lineTo(15.9694f, 5.39187f);
        pathInstancePath.lineTo(12.6506f, 7.30097f);
        pathInstancePath.cubicTo(12.2493f, 7.53693f, 11.7505f, 7.53693f, 11.3492f, 7.30097f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}

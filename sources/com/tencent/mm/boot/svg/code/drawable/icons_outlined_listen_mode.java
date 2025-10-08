package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_listen_mode extends c {
    private final int width = 25;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 25;
        }
        if (i16 == 1) {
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
        pathInstancePath.moveTo(14.9324f, 3.21166f);
        pathInstancePath.cubicTo(11.7693f, 3.21166f, 9.20509f, 5.77585f, 9.20509f, 8.93894f);
        pathInstancePath.lineTo(8.08132f, 8.93894f);
        pathInstancePath.cubicTo(8.08132f, 5.15521f, 11.1486f, 2.08789f, 14.9324f, 2.08789f);
        pathInstancePath.cubicTo(18.7161f, 2.08789f, 21.7834f, 5.15521f, 21.7834f, 8.93894f);
        pathInstancePath.cubicTo(21.7834f, 10.337f, 21.4397f, 11.7136f, 20.7825f, 12.9475f);
        pathInstancePath.lineTo(17.0148f, 20.0221f);
        pathInstancePath.cubicTo(16.1428f, 21.6595f, 14.1605f, 22.3542f, 12.4571f, 21.6194f);
        pathInstancePath.cubicTo(11.7506f, 21.3146f, 11.1932f, 20.8087f, 10.8227f, 20.1977f);
        pathInstancePath.lineTo(11.6655f, 19.3961f);
        pathInstancePath.cubicTo(11.9107f, 19.9114f, 12.3367f, 20.3436f, 12.9022f, 20.5875f);
        pathInstancePath.cubicTo(14.0686f, 21.0907f, 15.4258f, 20.615f, 16.0229f, 19.4938f);
        pathInstancePath.lineTo(19.7907f, 12.4192f);
        pathInstancePath.cubicTo(20.3612f, 11.3479f, 20.6597f, 10.1527f, 20.6597f, 8.93894f);
        pathInstancePath.cubicTo(20.6597f, 5.77585f, 18.0955f, 3.21166f, 14.9324f, 3.21166f);
        pathInstancePath.close();
        pathInstancePath.moveTo(12.9948f, 8.84728f);
        pathInstancePath.cubicTo(12.9948f, 7.77622f, 13.8631f, 6.90794f, 14.9342f, 6.90794f);
        pathInstancePath.cubicTo(16.0052f, 6.90794f, 16.8735f, 7.77622f, 16.8735f, 8.84728f);
        pathInstancePath.cubicTo(16.8735f, 9.27453f, 16.7685f, 9.69522f, 16.5676f, 10.0723f);
        pathInstancePath.lineTo(14.5522f, 13.8566f);
        pathInstancePath.lineTo(15.5441f, 14.3849f);
        pathInstancePath.lineTo(17.5595f, 10.6006f);
        pathInstancePath.cubicTo(17.8469f, 10.0609f, 17.9973f, 9.45876f, 17.9973f, 8.84728f);
        pathInstancePath.cubicTo(17.9973f, 7.15558f, 16.6259f, 5.78418f, 14.9342f, 5.78418f);
        pathInstancePath.cubicTo(13.2425f, 5.78418f, 11.8711f, 7.15558f, 11.8711f, 8.84728f);
        pathInstancePath.lineTo(12.9948f, 8.84728f);
        pathInstancePath.close();
        pathInstancePath.moveTo(3.59766f, 13.4184f);
        pathInstancePath.cubicTo(3.8738f, 13.4184f, 4.09766f, 13.6422f, 4.09766f, 13.9184f);
        pathInstancePath.lineTo(4.09766f, 16.6096f);
        pathInstancePath.cubicTo(4.09766f, 16.8857f, 3.8738f, 17.1096f, 3.59766f, 17.1096f);
        pathInstancePath.cubicTo(3.32151f, 17.1096f, 3.09766f, 16.8857f, 3.09766f, 16.6096f);
        pathInstancePath.lineTo(3.09766f, 13.9184f);
        pathInstancePath.cubicTo(3.09766f, 13.6422f, 3.32151f, 13.4184f, 3.59766f, 13.4184f);
        pathInstancePath.close();
        pathInstancePath.moveTo(6.39844f, 12.3178f);
        pathInstancePath.cubicTo(6.39844f, 12.0416f, 6.17458f, 11.8178f, 5.89844f, 11.8178f);
        pathInstancePath.cubicTo(5.6223f, 11.8178f, 5.39844f, 12.0416f, 5.39844f, 12.3178f);
        pathInstancePath.lineTo(5.39844f, 18.2104f);
        pathInstancePath.cubicTo(5.39844f, 18.4865f, 5.6223f, 18.7104f, 5.89844f, 18.7104f);
        pathInstancePath.cubicTo(6.17458f, 18.7104f, 6.39844f, 18.4865f, 6.39844f, 18.2104f);
        pathInstancePath.lineTo(6.39844f, 12.3178f);
        pathInstancePath.close();
        pathInstancePath.moveTo(8.19727f, 11.8178f);
        pathInstancePath.cubicTo(8.47341f, 11.8178f, 8.69727f, 12.0416f, 8.69727f, 12.3178f);
        pathInstancePath.lineTo(8.69727f, 18.2104f);
        pathInstancePath.cubicTo(8.69727f, 18.4865f, 8.47341f, 18.7104f, 8.19727f, 18.7104f);
        pathInstancePath.cubicTo(7.92112f, 18.7104f, 7.69727f, 18.4865f, 7.69727f, 18.2104f);
        pathInstancePath.lineTo(7.69727f, 12.3178f);
        pathInstancePath.cubicTo(7.69727f, 12.0416f, 7.92112f, 11.8178f, 8.19727f, 11.8178f);
        pathInstancePath.close();
        pathInstancePath.moveTo(10.998f, 13.9184f);
        pathInstancePath.cubicTo(10.998f, 13.6422f, 10.7742f, 13.4184f, 10.498f, 13.4184f);
        pathInstancePath.cubicTo(10.2219f, 13.4184f, 9.99805f, 13.6422f, 9.99805f, 13.9184f);
        pathInstancePath.lineTo(9.99805f, 16.6096f);
        pathInstancePath.cubicTo(9.99805f, 16.8857f, 10.2219f, 17.1096f, 10.498f, 17.1096f);
        pathInstancePath.cubicTo(10.7742f, 17.1096f, 10.998f, 16.8857f, 10.998f, 16.6096f);
        pathInstancePath.lineTo(10.998f, 13.9184f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}

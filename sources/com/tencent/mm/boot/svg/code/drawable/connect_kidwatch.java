package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import ev4.c;

/* loaded from: classes12.dex */
public class connect_kidwatch extends c {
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint2, looper);
        paintInstancePaint3.setStrokeWidth(1.0f);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint4.setColor(-16777216);
        paintInstancePaint4.setStrokeWidth(1.2f);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(14.040588f, 1.6f);
        pathInstancePath.cubicTo(14.612605f, 1.6f, 15.144863f, 1.8018758f, 15.562161f, 2.1439788f);
        pathInstancePath.cubicTo(15.979461f, 2.4860818f, 16.2818f, 2.9684122f, 16.393978f, 3.5293012f);
        pathInstancePath.lineTo(16.393978f, 3.5293012f);
        pathInstancePath.lineTo(16.61931f, 4.6561613f);
        pathInstancePath.cubicTo(17.477869f, 4.813973f, 18.223148f, 5.2946806f, 18.725643f, 5.9671397f);
        pathInstancePath.cubicTo(19.14932f, 6.5341234f, 19.4f, 7.2378073f, 19.4f, 8.0f);
        pathInstancePath.lineTo(19.4f, 8.0f);
        pathInstancePath.lineTo(19.4f, 16.0f);
        pathInstancePath.cubicTo(19.4f, 16.762192f, 19.14932f, 17.465878f, 18.725643f, 18.03286f);
        pathInstancePath.cubicTo(18.223148f, 18.70532f, 17.477869f, 19.186028f, 16.61931f, 19.343838f);
        pathInstancePath.lineTo(16.61931f, 19.343838f);
        pathInstancePath.lineTo(16.393982f, 20.470678f);
        pathInstancePath.cubicTo(16.286753f, 21.006828f, 16.00579f, 21.471195f, 15.61674f, 21.809908f);
        pathInstancePath.cubicTo(15.229675f, 22.14689f, 14.735665f, 22.359625f, 14.199301f, 22.39481f);
        pathInstancePath.lineTo(14.199301f, 22.39481f);
        pathInstancePath.lineTo(9.959412f, 22.4f);
        pathInstancePath.cubicTo(9.412643f, 22.4f, 8.902194f, 22.215565f, 8.493759f, 21.900496f);
        pathInstancePath.cubicTo(8.087106f, 21.586802f, 7.7814655f, 21.143675f, 7.6419187f, 20.62412f);
        pathInstancePath.lineTo(7.6419187f, 20.62412f);
        pathInstancePath.lineTo(7.3784494f, 19.343426f);
        pathInstancePath.cubicTo(6.520835f, 19.18519f, 5.776415f, 18.704735f, 5.274358f, 18.03286f);
        pathInstancePath.cubicTo(4.85068f, 17.465878f, 4.6f, 16.762192f, 4.6f, 16.0f);
        pathInstancePath.lineTo(4.6f, 16.0f);
        pathInstancePath.lineTo(4.6f, 8.0f);
        pathInstancePath.cubicTo(4.6f, 7.2378073f, 4.85068f, 6.5341234f, 5.274358f, 5.9671397f);
        pathInstancePath.cubicTo(5.776852f, 5.2946806f, 6.5221314f, 4.813973f, 7.38069f, 4.6561613f);
        pathInstancePath.lineTo(7.38069f, 4.6561613f);
        pathInstancePath.lineTo(7.606018f, 3.5293212f);
        pathInstancePath.cubicTo(7.7181997f, 2.9684122f, 8.020539f, 2.4860818f, 8.437839f, 2.1439788f);
        pathInstancePath.cubicTo(8.855137f, 1.8018758f, 9.387395f, 1.6f, 9.959412f, 1.6f);
        pathInstancePath.lineTo(9.959412f, 1.6f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint5.setColor(-16777216);
        paintInstancePaint5.setStrokeWidth(1.2f);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(6.6f, 8.6f);
        pathInstancePath2.cubicTo(6.6f, 7.495431f, 7.495431f, 6.6f, 8.6f, 6.6f);
        pathInstancePath2.lineTo(15.4f, 6.6f);
        pathInstancePath2.cubicTo(16.50457f, 6.6f, 17.4f, 7.495431f, 17.4f, 8.6f);
        pathInstancePath2.lineTo(17.4f, 15.4f);
        pathInstancePath2.cubicTo(17.4f, 16.50457f, 16.50457f, 17.4f, 15.4f, 17.4f);
        pathInstancePath2.lineTo(8.6f, 17.4f);
        pathInstancePath2.cubicTo(7.495431f, 17.4f, 6.6f, 16.50457f, 6.6f, 15.4f);
        pathInstancePath2.lineTo(6.6f, 8.6f);
        pathInstancePath2.close();
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint6.setColor(-16777216);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(11.0f, 4.0f);
        pathInstancePath3.cubicTo(11.0f, 3.4477153f, 11.447715f, 3.0f, 12.0f, 3.0f);
        pathInstancePath3.lineTo(12.0f, 3.0f);
        pathInstancePath3.cubicTo(12.552285f, 3.0f, 13.0f, 3.4477153f, 13.0f, 4.0f);
        pathInstancePath3.lineTo(13.0f, 4.0f);
        pathInstancePath3.cubicTo(13.0f, 4.5522847f, 12.552285f, 5.0f, 12.0f, 5.0f);
        pathInstancePath3.lineTo(12.0f, 5.0f);
        pathInstancePath3.cubicTo(11.447715f, 5.0f, 11.0f, 4.5522847f, 11.0f, 4.0f);
        pathInstancePath3.lineTo(11.0f, 4.0f);
        pathInstancePath3.close();
        canvas.drawPath(pathInstancePath3, paintInstancePaint6);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}

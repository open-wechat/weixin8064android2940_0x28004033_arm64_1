package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class game_notify_bell_dark extends c {
    private final int width = 40;
    private final int height = 40;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 40;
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
        paintInstancePaint3.setColor(420523775);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 20.0f);
        pathInstancePath.cubicTo(0.0f, 8.954305f, 8.954305f, 0.0f, 20.0f, 0.0f);
        pathInstancePath.lineTo(20.0f, 0.0f);
        pathInstancePath.cubicTo(31.045696f, 0.0f, 40.0f, 8.954305f, 40.0f, 20.0f);
        pathInstancePath.lineTo(40.0f, 20.0f);
        pathInstancePath.cubicTo(40.0f, 31.045696f, 31.045696f, 40.0f, 20.0f, 40.0f);
        pathInstancePath.lineTo(20.0f, 40.0f);
        pathInstancePath.cubicTo(8.954305f, 40.0f, 0.0f, 31.045696f, 0.0f, 20.0f);
        pathInstancePath.lineTo(0.0f, 20.0f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-15683841);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(19.0001f, 28.0f);
        pathInstancePath2.lineTo(13.1868f, 28.0f);
        pathInstancePath2.cubicTo(12.9738f, 28.0f, 12.7664f, 27.932f, 12.5948f, 27.8059f);
        pathInstancePath2.cubicTo(12.1497f, 27.4789f, 12.054f, 26.8531f, 12.3809f, 26.408f);
        pathInstancePath2.lineTo(12.3809f, 26.408f);
        pathInstancePath2.cubicTo(13.4604f, 24.9387f, 14.0001f, 23.4693f, 14.0001f, 22.0f);
        pathInstancePath2.lineTo(14.0001f, 18.0f);
        pathInstancePath2.cubicTo(14.0001f, 15.3773f, 15.6828f, 13.1477f, 18.0275f, 12.3318f);
        pathInstancePath2.cubicTo(18.0095f, 12.2239f, 18.0001f, 12.113f, 18.0001f, 12.0f);
        pathInstancePath2.cubicTo(18.0001f, 10.8954f, 18.8955f, 10.0f, 20.0001f, 10.0f);
        pathInstancePath2.cubicTo(21.1047f, 10.0f, 22.0001f, 10.8954f, 22.0001f, 12.0f);
        pathInstancePath2.cubicTo(22.0001f, 12.113f, 21.9907f, 12.2239f, 21.9727f, 12.3318f);
        pathInstancePath2.cubicTo(24.3174f, 13.1477f, 26.0001f, 15.3773f, 26.0001f, 18.0f);
        pathInstancePath2.lineTo(26.0001f, 22.0f);
        pathInstancePath2.cubicTo(26.0001f, 23.4693f, 26.5398f, 24.9386f, 27.6192f, 26.4079f);
        pathInstancePath2.cubicTo(27.7453f, 26.5796f, 27.8134f, 26.787f, 27.8134f, 27.0f);
        pathInstancePath2.cubicTo(27.8134f, 27.5523f, 27.3656f, 28.0f, 26.8133f, 28.0f);
        pathInstancePath2.lineTo(21.0001f, 28.0f);
        pathInstancePath2.lineTo(21.0001f, 28.2f);
        pathInstancePath2.cubicTo(21.0001f, 28.7523f, 20.5524f, 29.2f, 20.0001f, 29.2f);
        pathInstancePath2.cubicTo(19.4478f, 29.2f, 19.0001f, 28.7523f, 19.0001f, 28.2f);
        pathInstancePath2.lineTo(19.0001f, 28.0f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}

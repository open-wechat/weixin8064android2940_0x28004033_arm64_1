package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icon_outlined_close_comment extends c {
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16777216);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(10.25783f, 12.349655f);
        pathInstancePath.lineTo(13.508f, 15.6f);
        pathInstancePath.lineTo(12.0f, 15.6f);
        pathInstancePath.cubicTo(11.502944f, 15.6f, 11.1f, 16.002943f, 11.1f, 16.5f);
        pathInstancePath.lineTo(11.1f, 48.0f);
        pathInstancePath.cubicTo(11.1f, 48.497055f, 11.502944f, 48.9f, 12.0f, 48.9f);
        pathInstancePath.lineTo(26.1f, 48.9f);
        pathInstancePath.lineTo(26.1f, 55.8f);
        pathInstancePath.lineTo(33.00883f, 48.9f);
        pathInstancePath.lineTo(46.808f, 48.899f);
        pathInstancePath.lineTo(50.409f, 52.5f);
        pathInstancePath.lineTo(34.5f, 52.5f);
        pathInstancePath.lineTo(27.62132f, 59.37f);
        pathInstancePath.cubicTo(26.449747f, 60.541573f, 24.550253f, 60.541573f, 23.37868f, 59.37f);
        pathInstancePath.cubicTo(22.81607f, 58.807392f, 22.5f, 58.06565f, 22.5f, 57.27f);
        pathInstancePath.lineTo(22.5f, 52.5f);
        pathInstancePath.lineTo(12.0f, 52.5f);
        pathInstancePath.cubicTo(9.514719f, 52.5f, 7.5f, 50.485283f, 7.5f, 48.0f);
        pathInstancePath.lineTo(7.5f, 16.5f);
        pathInstancePath.cubicTo(7.5f, 14.632412f, 8.637693f, 13.030547f, 10.25783f, 12.349655f);
        pathInstancePath.close();
        pathInstancePath.moveTo(60.0f, 12.0f);
        pathInstancePath.cubicTo(62.485283f, 12.0f, 64.5f, 14.014719f, 64.5f, 16.5f);
        pathInstancePath.lineTo(64.5f, 48.0f);
        pathInstancePath.cubicTo(64.5f, 50.485283f, 62.485283f, 52.5f, 60.0f, 52.5f);
        pathInstancePath.lineTo(55.5f, 52.5f);
        pathInstancePath.lineTo(51.899f, 48.899f);
        pathInstancePath.lineTo(60.0f, 48.9f);
        pathInstancePath.cubicTo(60.497055f, 48.9f, 60.9f, 48.497055f, 60.9f, 48.0f);
        pathInstancePath.lineTo(60.9f, 16.5f);
        pathInstancePath.cubicTo(60.9f, 16.002943f, 60.497055f, 15.6f, 60.0f, 15.6f);
        pathInstancePath.lineTo(18.599f, 15.6f);
        pathInstancePath.lineTo(14.999f, 12.0f);
        pathInstancePath.lineTo(60.0f, 12.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(11.545586f, 8.545585f);
        pathInstancePath2.lineTo(14.09117f, 6.0f);
        pathInstancePath2.lineTo(64.27494f, 56.183765f);
        pathInstancePath2.lineTo(61.72935f, 58.72935f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}

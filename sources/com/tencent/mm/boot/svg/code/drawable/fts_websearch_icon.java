package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class fts_websearch_icon extends c {
    private final int width = 20;
    private final int height = 20;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 20;
        if (i16 != 0 && i16 != 1) {
            i17 = 0;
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
                paintInstancePaint3.setColor(-47546);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(9.50746f, 6.50746f);
                pathInstancePath.lineTo(10.6716f, 4.08955f);
                pathInstancePath.cubicTo(10.806f, 3.79851f, 10.806f, 3.50746f, 10.694f, 3.23881f);
                pathInstancePath.cubicTo(10.5821f, 2.97015f, 10.3582f, 2.76866f, 10.0448f, 2.65672f);
                pathInstancePath.lineTo(9.79851f, 2.56716f);
                pathInstancePath.cubicTo(9.68657f, 2.52239f, 9.57463f, 2.5f, 9.46269f, 2.5f);
                pathInstancePath.cubicTo(8.97015f, 2.5f, 8.56716f, 2.83582f, 8.45522f, 3.32836f);
                pathInstancePath.lineTo(7.9403f, 5.94776f);
                pathInstancePath.cubicTo(7.80597f, 6.57463f, 8.00746f, 7.15672f, 8.36567f, 7.29104f);
                pathInstancePath.cubicTo(8.41045f, 7.31343f, 8.45522f, 7.31343f, 8.52239f, 7.31343f);
                pathInstancePath.cubicTo(8.85821f, 7.33582f, 9.26119f, 7.0f, 9.50746f, 6.50746f);
                pathInstancePath.close();
                pathInstancePath.moveTo(6.75373f, 8.20896f);
                pathInstancePath.cubicTo(6.79851f, 7.82836f, 6.32836f, 7.42537f, 5.70149f, 7.29104f);
                pathInstancePath.lineTo(3.77612f, 6.8209f);
                pathInstancePath.cubicTo(3.68657f, 6.79851f, 3.59701f, 6.79851f, 3.50746f, 6.79851f);
                pathInstancePath.cubicTo(2.99254f, 6.79851f, 2.56716f, 7.1791f, 2.52239f, 7.69403f);
                pathInstancePath.lineTo(2.5f, 7.96269f);
                pathInstancePath.cubicTo(2.5f, 8.27612f, 2.61194f, 8.56716f, 2.81343f, 8.76866f);
                pathInstancePath.cubicTo(2.99254f, 8.94776f, 3.23881f, 9.03731f, 3.50746f, 9.03731f);
                pathInstancePath.cubicTo(3.52985f, 9.03731f, 3.55224f, 9.03731f, 3.57463f, 9.03731f);
                pathInstancePath.lineTo(5.54478f, 8.94776f);
                pathInstancePath.cubicTo(6.19403f, 8.8806f, 6.70895f, 8.56716f, 6.75373f, 8.20896f);
                pathInstancePath.close();
                pathInstancePath.moveTo(7.20149f, 10.1567f);
                pathInstancePath.cubicTo(6.8209f, 10.0448f, 6.30597f, 10.403f, 6.0597f, 10.9851f);
                pathInstancePath.lineTo(4.1791f, 15.1045f);
                pathInstancePath.cubicTo(4.04478f, 15.3955f, 4.04478f, 15.6866f, 4.1791f, 15.9552f);
                pathInstancePath.cubicTo(4.31343f, 16.2239f, 4.53731f, 16.4254f, 4.85075f, 16.5149f);
                pathInstancePath.lineTo(5.09701f, 16.6045f);
                pathInstancePath.lineTo(5.1194f, 16.6045f);
                pathInstancePath.cubicTo(5.16418f, 16.6045f, 5.20896f, 16.6045f, 5.25373f, 16.6045f);
                pathInstancePath.cubicTo(5.79104f, 16.6045f, 6.39552f, 16.3582f, 6.52985f, 15.8433f);
                pathInstancePath.lineTo(7.62687f, 11.4552f);
                pathInstancePath.cubicTo(7.73881f, 10.8507f, 7.58209f, 10.2687f, 7.20149f, 10.1567f);
                pathInstancePath.close();
                pathInstancePath.moveTo(10.4925f, 10.6493f);
                pathInstancePath.cubicTo(10.2015f, 10.3358f, 9.8209f, 10.1343f, 9.50746f, 10.1343f);
                pathInstancePath.cubicTo(9.37313f, 10.1343f, 9.26119f, 10.1791f, 9.17164f, 10.2463f);
                pathInstancePath.cubicTo(8.8806f, 10.4925f, 8.92537f, 11.097f, 9.30597f, 11.6343f);
                pathInstancePath.lineTo(12.8657f, 16.8284f);
                pathInstancePath.cubicTo(13.0672f, 17.1418f, 13.403f, 17.2985f, 13.7388f, 17.2985f);
                pathInstancePath.cubicTo(13.9851f, 17.2985f, 14.2313f, 17.209f, 14.4328f, 17.0522f);
                pathInstancePath.lineTo(14.6343f, 16.8955f);
                pathInstancePath.cubicTo(14.8806f, 16.694f, 15.0149f, 16.4254f, 15.0373f, 16.1119f);
                pathInstancePath.cubicTo(15.0597f, 15.7985f, 14.9478f, 15.5075f, 14.7463f, 15.2836f);
                pathInstancePath.lineTo(10.4925f, 10.6493f);
                pathInstancePath.close();
                pathInstancePath.moveTo(17.4776f, 8.02985f);
                pathInstancePath.cubicTo(17.4328f, 7.3806f, 16.8955f, 6.91045f, 16.2463f, 7.0f);
                pathInstancePath.lineTo(10.9627f, 7.78358f);
                pathInstancePath.cubicTo(10.3358f, 7.87313f, 9.84328f, 8.25373f, 9.86567f, 8.65672f);
                pathInstancePath.cubicTo(9.88806f, 9.0597f, 10.403f, 9.37313f, 11.0522f, 9.37313f);
                pathInstancePath.lineTo(16.2687f, 9.4403f);
                pathInstancePath.lineTo(16.291f, 9.4403f);
                pathInstancePath.cubicTo(16.6269f, 9.4403f, 16.9627f, 9.28358f, 17.209f, 9.03731f);
                pathInstancePath.cubicTo(17.4104f, 8.81343f, 17.5f, 8.54478f, 17.5f, 8.27612f);
                pathInstancePath.lineTo(17.4776f, 8.02985f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}

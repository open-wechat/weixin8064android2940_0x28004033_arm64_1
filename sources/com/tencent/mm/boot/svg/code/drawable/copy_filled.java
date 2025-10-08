package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class copy_filled extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 24;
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
                paintInstancePaint3.setColor(-16777216);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(8.0f, 3.61f);
                pathInstancePath.cubicTo(8.0f, 3.04051f, 8.0f, 2.75576f, 8.11259f, 2.53903f);
                pathInstancePath.cubicTo(8.20746f, 2.35638f, 8.35638f, 2.20746f, 8.53903f, 2.11259f);
                pathInstancePath.cubicTo(8.75576f, 2.0f, 9.04051f, 2.0f, 9.61f, 2.0f);
                pathInstancePath.lineTo(18.39f, 2.0f);
                pathInstancePath.cubicTo(18.9595f, 2.0f, 19.2442f, 2.0f, 19.461f, 2.11259f);
                pathInstancePath.cubicTo(19.6436f, 2.20746f, 19.7925f, 2.35638f, 19.8874f, 2.53903f);
                pathInstancePath.cubicTo(20.0f, 2.75576f, 20.0f, 3.04051f, 20.0f, 3.61f);
                pathInstancePath.lineTo(20.0f, 16.39f);
                pathInstancePath.cubicTo(20.0f, 16.9595f, 20.0f, 17.2442f, 19.8874f, 17.461f);
                pathInstancePath.cubicTo(19.7925f, 17.6436f, 19.6436f, 17.7925f, 19.461f, 17.8874f);
                pathInstancePath.cubicTo(19.2442f, 18.0f, 18.9595f, 18.0f, 18.39f, 18.0f);
                pathInstancePath.lineTo(17.0f, 18.0f);
                pathInstancePath.lineTo(17.0f, 6.61f);
                pathInstancePath.cubicTo(17.0f, 6.04051f, 17.0f, 5.75576f, 16.8874f, 5.53903f);
                pathInstancePath.cubicTo(16.7925f, 5.35638f, 16.6436f, 5.20746f, 16.461f, 5.11259f);
                pathInstancePath.cubicTo(16.2442f, 5.0f, 15.9595f, 5.0f, 15.39f, 5.0f);
                pathInstancePath.lineTo(8.0f, 5.0f);
                pathInstancePath.lineTo(8.0f, 3.61f);
                pathInstancePath.close();
                pathInstancePath.moveTo(4.11259f, 6.53903f);
                pathInstancePath.cubicTo(4.0f, 6.75576f, 4.0f, 7.04051f, 4.0f, 7.61f);
                pathInstancePath.lineTo(4.0f, 20.39f);
                pathInstancePath.cubicTo(4.0f, 20.9595f, 4.0f, 21.2442f, 4.11259f, 21.461f);
                pathInstancePath.cubicTo(4.20746f, 21.6436f, 4.35638f, 21.7925f, 4.53903f, 21.8874f);
                pathInstancePath.cubicTo(4.75576f, 22.0f, 5.04051f, 22.0f, 5.61f, 22.0f);
                pathInstancePath.lineTo(14.39f, 22.0f);
                pathInstancePath.cubicTo(14.9595f, 22.0f, 15.2442f, 22.0f, 15.461f, 21.8874f);
                pathInstancePath.cubicTo(15.6436f, 21.7925f, 15.7925f, 21.6436f, 15.8874f, 21.461f);
                pathInstancePath.cubicTo(16.0f, 21.2442f, 16.0f, 20.9595f, 16.0f, 20.39f);
                pathInstancePath.lineTo(16.0f, 7.61f);
                pathInstancePath.cubicTo(16.0f, 7.04051f, 16.0f, 6.75576f, 15.8874f, 6.53903f);
                pathInstancePath.cubicTo(15.7925f, 6.35638f, 15.6436f, 6.20746f, 15.461f, 6.11259f);
                pathInstancePath.cubicTo(15.2442f, 6.0f, 14.9595f, 6.0f, 14.39f, 6.0f);
                pathInstancePath.lineTo(5.61f, 6.0f);
                pathInstancePath.cubicTo(5.04051f, 6.0f, 4.75576f, 6.0f, 4.53903f, 6.11259f);
                pathInstancePath.cubicTo(4.35638f, 6.20746f, 4.20746f, 6.35638f, 4.11259f, 6.53903f);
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

package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_eyes_off extends c {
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
        pathInstancePath.moveTo(56.765636f, 50.401676f);
        pathInstancePath.lineTo(66.27565f, 59.91169f);
        pathInstancePath.lineTo(63.09367f, 63.09367f);
        pathInstancePath.lineTo(12.18198f, 12.18198f);
        pathInstancePath.lineTo(15.363961f, 9.0f);
        pathInstancePath.lineTo(23.576626f, 17.212666f);
        pathInstancePath.cubicTo(27.459063f, 15.780132f, 31.641382f, 15.0f, 36.0f, 15.0f);
        pathInstancePath.cubicTo(50.42337f, 15.0f, 62.91619f, 23.542883f, 69.0f, 36.0f);
        pathInstancePath.cubicTo(66.16364f, 41.807686f, 61.934246f, 46.76459f, 56.765636f, 50.401676f);
        pathInstancePath.close();
        pathInstancePath.moveTo(32.47154f, 26.107576f);
        pathInstancePath.lineTo(45.89242f, 39.52846f);
        pathInstancePath.cubicTo(46.285793f, 38.4257f, 46.5f, 37.237865f, 46.5f, 36.0f);
        pathInstancePath.cubicTo(46.5f, 30.20101f, 41.79899f, 25.5f, 36.0f, 25.5f);
        pathInstancePath.cubicTo(34.762135f, 25.5f, 33.5743f, 25.714207f, 32.47154f, 26.107576f);
        pathInstancePath.close();
        pathInstancePath.moveTo(48.423374f, 54.787334f);
        pathInstancePath.cubicTo(44.54094f, 56.219868f, 40.358616f, 57.0f, 36.0f, 57.0f);
        pathInstancePath.cubicTo(21.576628f, 57.0f, 9.08381f, 48.45712f, 3.0f, 36.0f);
        pathInstancePath.cubicTo(5.8363595f, 30.192312f, 10.065755f, 25.235407f, 15.234364f, 21.598326f);
        pathInstancePath.lineTo(26.107576f, 32.47154f);
        pathInstancePath.cubicTo(25.714207f, 33.5743f, 25.5f, 34.762135f, 25.5f, 36.0f);
        pathInstancePath.cubicTo(25.5f, 41.79899f, 30.20101f, 46.5f, 36.0f, 46.5f);
        pathInstancePath.cubicTo(37.237865f, 46.5f, 38.4257f, 46.285793f, 39.52846f, 45.89242f);
        pathInstancePath.lineTo(48.423374f, 54.787334f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}

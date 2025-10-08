package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class appbrand_menu_back_to_home extends c {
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
        paintInstancePaint3.setColor(-15683841);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(37.97733f, 10.986356f);
        pathInstancePath.lineTo(38.12132f, 11.121321f);
        pathInstancePath.lineTo(63.878685f, 36.8787f);
        pathInstancePath.cubicTo(64.44129f, 37.441307f, 64.75736f, 38.20437f, 64.75736f, 39.00002f);
        pathInstancePath.cubicTo(64.75736f, 40.5977f, 63.508442f, 41.90368f, 61.933636f, 41.994926f);
        pathInstancePath.lineTo(61.757362f, 42.00002f);
        pathInstancePath.lineTo(53.999638f, 41.99964f);
        pathInstancePath.lineTo(54.0f, 60.0f);
        pathInstancePath.cubicTo(54.0f, 61.59768f, 52.75108f, 62.90366f, 51.176273f, 62.994907f);
        pathInstancePath.lineTo(51.0f, 63.0f);
        pathInstancePath.lineTo(40.5f, 63.0f);
        pathInstancePath.lineTo(40.5f, 51.0f);
        pathInstancePath.lineTo(31.5f, 51.0f);
        pathInstancePath.lineTo(31.5f, 63.0f);
        pathInstancePath.lineTo(21.0f, 63.0f);
        pathInstancePath.cubicTo(19.402319f, 63.0f, 18.096338f, 61.75108f, 18.005093f, 60.176273f);
        pathInstancePath.lineTo(18.0f, 60.0f);
        pathInstancePath.lineTo(17.999638f, 41.99964f);
        pathInstancePath.lineTo(10.242638f, 42.00002f);
        pathInstancePath.cubicTo(9.513292f, 42.00002f, 8.811331f, 41.734432f, 8.266049f, 41.256817f);
        pathInstancePath.lineTo(8.121318f, 41.121338f);
        pathInstancePath.cubicTo(6.996608f, 39.99663f, 6.9516187f, 38.20107f, 7.9863515f, 37.02269f);
        pathInstancePath.lineTo(8.121317f, 36.8787f);
        pathInstancePath.lineTo(33.87868f, 11.121321f);
        pathInstancePath.lineTo(34.02267f, 10.986354f);
        pathInstancePath.cubicTo(35.15195f, 9.994735f, 36.848053f, 9.994735f, 37.97733f, 10.986356f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}

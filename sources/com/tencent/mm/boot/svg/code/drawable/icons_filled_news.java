package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_news extends c {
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
        pathInstancePath.moveTo(22.171946f, 30.944338f);
        pathInstancePath.lineTo(12.183209f, 36.60729f);
        pathInstancePath.lineTo(8.831939f, 24.219584f);
        pathInstancePath.cubicTo(8.278817f, 22.160328f, 9.515207f, 20.03672f, 11.59755f, 19.48973f);
        pathInstancePath.lineTo(24.091606f, 16.175617f);
        pathInstancePath.lineTo(24.124142f, 27.565872f);
        pathInstancePath.cubicTo(24.124142f, 28.949434f, 23.3758f, 30.23647f, 22.171946f, 30.944338f);
        pathInstancePath.close();
        pathInstancePath.moveTo(24.124142f, 45.61653f);
        pathInstancePath.lineTo(24.091606f, 57.006786f);
        pathInstancePath.lineTo(11.59755f, 53.692673f);
        pathInstancePath.cubicTo(9.515207f, 53.145683f, 8.278817f, 51.022076f, 8.831939f, 48.962822f);
        pathInstancePath.lineTo(12.183209f, 36.60729f);
        pathInstancePath.lineTo(22.171946f, 42.27024f);
        pathInstancePath.cubicTo(23.3758f, 42.945934f, 24.124142f, 44.23297f, 24.124142f, 45.61653f);
        pathInstancePath.close();
        pathInstancePath.moveTo(37.984734f, 51.279484f);
        pathInstancePath.lineTo(47.940933f, 57.006786f);
        pathInstancePath.lineTo(38.765614f, 66.0482f);
        pathInstancePath.cubicTo(37.236393f, 67.56047f, 34.76361f, 67.56047f, 33.23439f, 66.0482f);
        pathInstancePath.lineTo(24.091606f, 57.006786f);
        pathInstancePath.lineTo(34.047806f, 51.279484f);
        pathInstancePath.cubicTo(35.25166f, 50.571613f, 36.748344f, 50.571613f, 37.984734f, 51.279484f);
        pathInstancePath.close();
        pathInstancePath.moveTo(49.828056f, 42.238068f);
        pathInstancePath.lineTo(59.816795f, 36.575115f);
        pathInstancePath.lineTo(63.168064f, 48.930645f);
        pathInstancePath.cubicTo(63.721188f, 50.989902f, 62.484795f, 53.113506f, 60.402454f, 53.660496f);
        pathInstancePath.lineTo(47.908398f, 56.974613f);
        pathInstancePath.lineTo(47.875862f, 45.584354f);
        pathInstancePath.cubicTo(47.875862f, 44.23297f, 48.624203f, 42.945934f, 49.828056f, 42.238068f);
        pathInstancePath.close();
        pathInstancePath.moveTo(47.875862f, 27.565872f);
        pathInstancePath.lineTo(47.908398f, 16.175617f);
        pathInstancePath.lineTo(60.402454f, 19.48973f);
        pathInstancePath.cubicTo(62.484795f, 20.03672f, 63.721188f, 22.160328f, 63.168064f, 24.219584f);
        pathInstancePath.lineTo(59.816795f, 36.575115f);
        pathInstancePath.lineTo(49.828056f, 30.912163f);
        pathInstancePath.cubicTo(48.624203f, 30.23647f, 47.875862f, 28.949434f, 47.875862f, 27.565872f);
        pathInstancePath.close();
        pathInstancePath.moveTo(34.047806f, 21.90292f);
        pathInstancePath.lineTo(24.091606f, 16.175617f);
        pathInstancePath.lineTo(33.23439f, 7.134199f);
        pathInstancePath.cubicTo(34.76361f, 5.6219335f, 37.236393f, 5.6219335f, 38.765614f, 7.134199f);
        pathInstancePath.lineTo(47.908398f, 16.175617f);
        pathInstancePath.lineTo(37.952198f, 21.90292f);
        pathInstancePath.cubicTo(36.748344f, 22.61079f, 35.25166f, 22.61079f, 34.047806f, 21.90292f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}

package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_transfer_text_off extends c {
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
        paintInstancePaint3.setColor(-436207616);
        paintInstancePaint3.setColor(-436207616);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(20.8351f, 20.5502f);
        pathInstancePath.cubicTo(20.9393f, 20.3924f, 21.0f, 20.2033f, 21.0f, 20.0f);
        pathInstancePath.lineTo(21.0f, 4.0f);
        pathInstancePath.cubicTo(21.0f, 3.44772f, 20.5523f, 3.0f, 20.0f, 3.0f);
        pathInstancePath.lineTo(4.0f, 3.0f);
        pathInstancePath.cubicTo(3.79672f, 3.0f, 3.60761f, 3.06065f, 3.44978f, 3.16485f);
        pathInstancePath.lineTo(8.98314f, 8.69822f);
        pathInstancePath.lineTo(11.2961f, 8.69822f);
        pathInstancePath.cubicTo(11.0512f, 8.28574f, 10.7603f, 7.89428f, 10.4292f, 7.51719f);
        pathInstancePath.lineTo(10.2841f, 7.35198f);
        pathInstancePath.lineTo(11.7492f, 6.82178f);
        pathInstancePath.lineTo(11.816f, 6.909f);
        pathInstancePath.cubicTo(12.2036f, 7.41509f, 12.5585f, 8.01191f, 12.8815f, 8.69822f);
        pathInstancePath.lineTo(17.0939f, 8.69822f);
        pathInstancePath.lineTo(17.0939f, 10.1422f);
        pathInstancePath.lineTo(15.3919f, 10.1422f);
        pathInstancePath.cubicTo(14.9794f, 11.3984f, 14.4251f, 12.4977f, 13.7281f, 13.4432f);
        pathInstancePath.lineTo(16.0649f, 15.78f);
        pathInstancePath.cubicTo(16.4397f, 15.9458f, 16.8307f, 16.1035f, 17.2377f, 16.2535f);
        pathInstancePath.lineTo(17.4143f, 16.3185f);
        pathInstancePath.lineTo(17.0943f, 16.8094f);
        pathInstancePath.lineTo(20.8351f, 20.5502f);
        pathInstancePath.close();
        pathInstancePath.moveTo(9.82404f, 12.509f);
        pathInstancePath.cubicTo(10.192f, 13.1014f, 10.6255f, 13.6588f, 11.1245f, 14.1822f);
        pathInstancePath.cubicTo(10.0205f, 15.0803f, 8.63163f, 15.7415f, 6.96243f, 16.172f);
        pathInstancePath.lineTo(6.7666f, 16.2225f);
        pathInstancePath.lineTo(7.54698f, 17.5045f);
        pathInstancePath.lineTo(7.65662f, 17.4736f);
        pathInstancePath.cubicTo(9.4223f, 16.9753f, 10.9286f, 16.1906f, 12.1619f, 15.1277f);
        pathInstancePath.cubicTo(12.4839f, 15.389f, 12.8274f, 15.6388f, 13.1922f, 15.8771f);
        pathInstancePath.lineTo(18.3151f, 21.0f);
        pathInstancePath.lineTo(4.0f, 21.0f);
        pathInstancePath.cubicTo(3.44772f, 21.0f, 3.0f, 20.5523f, 3.0f, 20.0f);
        pathInstancePath.lineTo(3.0f, 5.68492f);
        pathInstancePath.lineTo(7.04788f, 9.7328f);
        pathInstancePath.lineTo(7.04788f, 10.1422f);
        pathInstancePath.lineTo(7.45729f, 10.1422f);
        pathInstancePath.lineTo(9.82404f, 12.509f);
        pathInstancePath.close();
        pathInstancePath.moveTo(12.7335f, 12.4486f);
        pathInstancePath.cubicTo(13.2087f, 11.7627f, 13.5943f, 10.9932f, 13.8868f, 10.1422f);
        pathInstancePath.lineTo(10.4271f, 10.1422f);
        pathInstancePath.lineTo(12.7335f, 12.4486f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-436207616);
        paintInstancePaint4.setColor(-436207616);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(20.9637f, 22.2365f);
        pathInstancePath2.lineTo(1.76367f, 3.03646f);
        pathInstancePath2.lineTo(3.03646f, 1.76367f);
        pathInstancePath2.lineTo(22.2365f, 20.9637f);
        pathInstancePath2.lineTo(20.9637f, 22.2365f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}

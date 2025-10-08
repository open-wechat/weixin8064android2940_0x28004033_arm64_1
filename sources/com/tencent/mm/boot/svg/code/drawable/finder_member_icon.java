package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_member_icon extends c {
    private final int width = 16;
    private final int height = 16;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 16;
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
        pathInstancePath.moveTo(11.0597f, 2.3335f);
        pathInstancePath.cubicTo(11.3433f, 2.3335f, 11.6169f, 2.43715f, 11.8259f, 2.6245f);
        pathInstancePath.lineTo(11.9011f, 2.69863f);
        pathInstancePath.lineTo(14.3737f, 5.37725f);
        pathInstancePath.cubicTo(14.7446f, 5.77903f, 14.76f, 6.37947f, 14.439f, 6.78317f);
        pathInstancePath.lineTo(8.59586f, 13.3963f);
        pathInstancePath.cubicTo(8.29835f, 13.733f, 7.79412f, 13.7554f, 7.46905f, 13.4636f);
        pathInstancePath.lineTo(7.40228f, 13.3963f);
        pathInstancePath.lineTo(1.56804f, 6.79194f);
        pathInstancePath.cubicTo(1.26027f, 6.40199f, 1.25444f, 5.85606f, 1.55524f, 5.45979f);
        pathInstancePath.lineTo(1.62439f, 5.37728f);
        pathInstancePath.lineTo(4.09707f, 2.6986f);
        pathInstancePath.cubicTo(4.28904f, 2.49068f, 4.55245f, 2.36392f, 4.83267f, 2.33832f);
        pathInstancePath.lineTo(4.93843f, 2.3335f);
        pathInstancePath.lineTo(11.0597f, 2.3335f);
        pathInstancePath.close();
        pathInstancePath.moveTo(5.90629f, 6.40672f);
        pathInstancePath.cubicTo(5.68987f, 6.22126f, 5.36431f, 6.21967f, 5.14552f, 6.41446f);
        pathInstancePath.cubicTo(4.92674f, 6.60925f, 4.89068f, 6.93281f, 5.04987f, 7.16923f);
        pathInstancePath.lineTo(5.09814f, 7.23138f);
        pathInstancePath.lineTo(7.56691f, 10.0042f);
        pathInstancePath.lineTo(7.62295f, 10.0593f);
        pathInstancePath.cubicTo(7.83857f, 10.2443f, 8.15956f, 10.2443f, 8.37518f, 10.0593f);
        pathInstancePath.lineTo(8.43122f, 10.0042f);
        pathInstancePath.lineTo(10.9f, 7.23138f);
        pathInstancePath.lineTo(10.9483f, 7.16923f);
        pathInstancePath.cubicTo(11.093f, 6.95431f, 11.0763f, 6.66736f, 10.9077f, 6.47062f);
        pathInstancePath.lineTo(10.8526f, 6.41446f);
        pathInstancePath.lineTo(10.7905f, 6.3662f);
        pathInstancePath.cubicTo(10.5755f, 6.22148f, 10.2886f, 6.23812f, 10.0918f, 6.40672f);
        pathInstancePath.lineTo(10.0357f, 6.46185f);
        pathInstancePath.lineTo(7.99871f, 8.74883f);
        pathInstancePath.lineTo(5.96244f, 6.46185f);
        pathInstancePath.lineTo(5.90629f, 6.40672f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}

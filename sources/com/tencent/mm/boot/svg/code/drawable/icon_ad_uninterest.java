package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icon_ad_uninterest extends c {
    private final int width = 20;
    private final int height = 20;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 20;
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
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(3.01421f, 2.64999f);
        pathInstancePath.lineTo(2.30711f, 3.3571f);
        pathInstancePath.lineTo(3.94733f, 4.99733f);
        pathInstancePath.lineTo(4.66314f, 5.71313f);
        pathInstancePath.lineTo(12.6413f, 13.6913f);
        pathInstancePath.lineTo(13.3483f, 14.3983f);
        pathInstancePath.lineTo(16.247f, 17.297f);
        pathInstancePath.lineTo(16.9541f, 16.5899f);
        pathInstancePath.lineTo(14.0554f, 13.6912f);
        pathInstancePath.lineTo(16.529f, 11.2173f);
        pathInstancePath.cubicTo(18.1111f, 9.58676f, 18.0961f, 6.98243f, 16.4841f, 5.37038f);
        pathInstancePath.cubicTo(14.8569f, 3.7432f, 12.2187f, 3.7432f, 10.5915f, 5.37038f);
        pathInstancePath.cubicTo(10.4392f, 5.52272f, 10.2427f, 5.71219f, 10.0022f, 5.93878f);
        pathInstancePath.cubicTo(9.76175f, 5.71219f, 9.56533f, 5.52272f, 9.41299f, 5.37038f);
        pathInstancePath.cubicTo(8.17737f, 4.13476f, 6.35878f, 3.83742f, 4.84258f, 4.47837f);
        pathInstancePath.lineTo(3.01421f, 2.64999f);
        pathInstancePath.close();
        pathInstancePath.moveTo(5.62701f, 5.26279f);
        pathInstancePath.lineTo(13.3483f, 12.9841f);
        pathInstancePath.lineTo(15.8114f, 10.5209f);
        pathInstancePath.cubicTo(17.0148f, 9.28062f, 17.0007f, 7.30127f, 15.7769f, 6.07749f);
        pathInstancePath.cubicTo(14.5403f, 4.84083f, 12.5353f, 4.84083f, 11.2986f, 6.07749f);
        pathInstancePath.cubicTo(11.1384f, 6.23771f, 10.9352f, 6.43374f, 10.688f, 6.66662f);
        pathInstancePath.lineTo(10.0022f, 7.31272f);
        pathInstancePath.lineTo(9.31649f, 6.66662f);
        pathInstancePath.cubicTo(9.06933f, 6.43374f, 8.8661f, 6.23771f, 8.70588f, 6.07749f);
        pathInstancePath.cubicTo(7.87192f, 5.24353f, 6.68854f, 4.97196f, 5.62701f, 5.26279f);
        pathInstancePath.close();
        pathInstancePath.moveTo(3.4751f, 11.2176f);
        pathInstancePath.cubicTo(1.99515f, 9.69169f, 1.91306f, 7.31351f, 3.22912f, 5.69333f);
        pathInstancePath.lineTo(3.94131f, 6.40552f);
        pathInstancePath.cubicTo(3.01011f, 7.63284f, 3.09116f, 9.38541f, 4.18221f, 10.5105f);
        pathInstancePath.lineTo(10.0022f, 16.3306f);
        pathInstancePath.lineTo(11.9342f, 14.3984f);
        pathInstancePath.lineTo(12.6413f, 15.1055f);
        pathInstancePath.lineTo(10.5915f, 17.1555f);
        pathInstancePath.cubicTo(10.2661f, 17.4809f, 9.73844f, 17.481f, 9.41299f, 17.1556f);
        pathInstancePath.lineTo(3.4751f, 11.2176f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}

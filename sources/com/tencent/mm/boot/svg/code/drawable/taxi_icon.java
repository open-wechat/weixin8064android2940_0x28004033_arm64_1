package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class taxi_icon extends c {
    private final int width = 120;
    private final int height = 120;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 120;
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16268960);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(67.92738f, 16.0f);
        pathInstancePath.cubicTo(68.94156f, 16.0f, 69.79519f, 16.759092f, 69.91368f, 17.766317f);
        pathInstancePath.lineTo(70.73721f, 24.766317f);
        pathInstancePath.cubicTo(70.746475f, 24.845015f, 70.75103f, 24.92318f, 70.75111f, 25.000534f);
        pathInstancePath.lineTo(83.86636f, 25.0f);
        pathInstancePath.cubicTo(86.32811f, 25.0f, 88.54007f, 26.503708f, 89.44565f, 28.792835f);
        pathInstancePath.lineTo(99.85472f, 55.105057f);
        pathInstancePath.cubicTo(105.79522f, 57.441925f, 110.0f, 63.229923f, 110.0f, 70.0f);
        pathInstancePath.lineTo(110.0f, 90.0f);
        pathInstancePath.cubicTo(110.0f, 92.20914f, 108.20914f, 94.0f, 106.0f, 94.0f);
        pathInstancePath.lineTo(97.87405f, 94.000244f);
        pathInstancePath.cubicTo(97.95627f, 94.31979f, 98.0f, 94.654785f, 98.0f, 95.0f);
        pathInstancePath.lineTo(98.0f, 99.0f);
        pathInstancePath.cubicTo(98.0f, 101.20914f, 96.20914f, 103.0f, 94.0f, 103.0f);
        pathInstancePath.lineTo(90.0f, 103.0f);
        pathInstancePath.cubicTo(87.79086f, 103.0f, 86.0f, 101.20914f, 86.0f, 99.0f);
        pathInstancePath.lineTo(86.0f, 95.0f);
        pathInstancePath.cubicTo(86.0f, 94.654785f, 86.04373f, 94.31979f, 86.12595f, 94.000244f);
        pathInstancePath.lineTo(33.874046f, 94.000244f);
        pathInstancePath.cubicTo(33.95627f, 94.31979f, 34.0f, 94.654785f, 34.0f, 95.0f);
        pathInstancePath.lineTo(34.0f, 99.0f);
        pathInstancePath.cubicTo(34.0f, 101.20914f, 32.20914f, 103.0f, 30.0f, 103.0f);
        pathInstancePath.lineTo(26.0f, 103.0f);
        pathInstancePath.cubicTo(23.790861f, 103.0f, 22.0f, 101.20914f, 22.0f, 99.0f);
        pathInstancePath.lineTo(22.0f, 95.0f);
        pathInstancePath.cubicTo(22.0f, 94.654785f, 22.043732f, 94.31979f, 22.125956f, 94.000244f);
        pathInstancePath.lineTo(14.0f, 94.0f);
        pathInstancePath.cubicTo(11.790861f, 94.0f, 10.0f, 92.20914f, 10.0f, 90.0f);
        pathInstancePath.lineTo(10.0f, 70.0f);
        pathInstancePath.cubicTo(10.0f, 63.229923f, 14.204777f, 57.441925f, 20.145279f, 55.105057f);
        pathInstancePath.lineTo(30.55435f, 28.792835f);
        pathInstancePath.cubicTo(31.459929f, 26.503708f, 33.671894f, 25.0f, 36.133636f, 25.0f);
        pathInstancePath.lineTo(49.24909f, 25.0f);
        pathInstancePath.cubicTo(49.24909f, 24.921906f, 49.253662f, 24.843878f, 49.262787f, 24.766317f);
        pathInstancePath.lineTo(50.086315f, 17.766317f);
        pathInstancePath.cubicTo(50.20481f, 16.759092f, 51.058445f, 16.0f, 52.072617f, 16.0f);
        pathInstancePath.lineTo(67.92738f, 16.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(32.0f, 68.0f);
        pathInstancePath.cubicTo(27.581722f, 68.0f, 24.0f, 71.58172f, 24.0f, 76.0f);
        pathInstancePath.cubicTo(24.0f, 80.41828f, 27.581722f, 84.0f, 32.0f, 84.0f);
        pathInstancePath.cubicTo(36.418278f, 84.0f, 40.0f, 80.41828f, 40.0f, 76.0f);
        pathInstancePath.cubicTo(40.0f, 71.58172f, 36.418278f, 68.0f, 32.0f, 68.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(88.0f, 68.0f);
        pathInstancePath.cubicTo(83.58172f, 68.0f, 80.0f, 71.58172f, 80.0f, 76.0f);
        pathInstancePath.cubicTo(80.0f, 80.41828f, 83.58172f, 84.0f, 88.0f, 84.0f);
        pathInstancePath.cubicTo(92.41828f, 84.0f, 96.0f, 80.41828f, 96.0f, 76.0f);
        pathInstancePath.cubicTo(96.0f, 71.58172f, 92.41828f, 68.0f, 88.0f, 68.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(75.088844f, 35.0f);
        pathInstancePath.lineTo(45.234837f, 35.0f);
        pathInstancePath.cubicTo(43.472168f, 35.0f, 41.91726f, 36.153828f, 41.406467f, 37.840862f);
        pathInstancePath.lineTo(35.78103f, 56.420433f);
        pathInstancePath.cubicTo(35.72413f, 56.60836f, 35.695213f, 56.803646f, 35.695213f, 57.0f);
        pathInstancePath.cubicTo(35.695213f, 58.10457f, 36.590645f, 59.0f, 37.695213f, 59.0f);
        pathInstancePath.lineTo(82.34409f, 59.0f);
        pathInstancePath.cubicTo(82.531006f, 59.0f, 82.716995f, 58.973797f, 82.89663f, 58.92216f);
        pathInstancePath.cubicTo(83.95821f, 58.617f, 84.57141f, 57.509037f, 84.26625f, 56.44746f);
        pathInstancePath.lineTo(78.93316f, 37.894917f);
        pathInstancePath.cubicTo(78.44042f, 36.1808f, 76.872375f, 35.0f, 75.088844f, 35.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(16777215);
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint4, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(0.0f, 0.0f);
        pathInstancePath2.lineTo(120.0f, 0.0f);
        pathInstancePath2.lineTo(120.0f, 120.0f);
        pathInstancePath2.lineTo(0.0f, 120.0f);
        pathInstancePath2.lineTo(0.0f, 0.0f);
        pathInstancePath2.close();
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}

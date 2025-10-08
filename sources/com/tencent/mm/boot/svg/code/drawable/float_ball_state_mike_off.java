package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class float_ball_state_mike_off extends c {
    private final int width = 60;
    private final int height = 60;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 60;
        }
        if (i16 != 2) {
            return 0;
        }
        Canvas canvas = (Canvas) objArr[0];
        Looper looper = (Looper) objArr[1];
        Matrix matrixInstanceMatrix = c.instanceMatrix(looper);
        float[] fArrInstanceMatrixArray = c.instanceMatrixArray(looper);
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
        paintInstancePaint3.setColor(-16268960);
        canvas.save();
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 5.0f, 0.0f, 1.0f, 5.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(13.541667f, 20.833334f);
        pathInstancePath.lineTo(13.541667f, 25.0f);
        pathInstancePath.cubicTo(13.541667f, 31.328262f, 18.671738f, 36.458332f, 25.0f, 36.458332f);
        pathInstancePath.cubicTo(27.028416f, 36.458332f, 28.933727f, 35.931263f, 30.586452f, 35.006607f);
        pathInstancePath.lineTo(32.863476f, 37.283802f);
        pathInstancePath.cubicTo(31.00807f, 38.474003f, 28.865313f, 39.255337f, 26.562386f, 39.50062f);
        pathInstancePath.lineTo(26.5625f, 45.833332f);
        pathInstancePath.lineTo(23.4375f, 45.833332f);
        pathInstancePath.lineTo(23.436659f, 39.50052f);
        pathInstancePath.cubicTo(16.117636f, 38.72049f, 10.416667f, 32.526012f, 10.416667f, 25.0f);
        pathInstancePath.lineTo(10.416667f, 20.833334f);
        pathInstancePath.lineTo(13.541667f, 20.833334f);
        pathInstancePath.close();
        pathInstancePath.moveTo(8.459708f, 8.459708f);
        pathInstancePath.lineTo(10.669417f, 6.25f);
        pathInstancePath.lineTo(16.665709f, 12.246667f);
        pathInstancePath.lineTo(16.666666f, 11.979167f);
        pathInstancePath.cubicTo(16.666666f, 7.7474174f, 20.031206f, 4.3014984f, 24.231165f, 4.1705284f);
        pathInstancePath.lineTo(24.479166f, 4.1666665f);
        pathInstancePath.lineTo(25.520834f, 4.1666665f);
        pathInstancePath.cubicTo(29.752583f, 4.1666665f, 33.1985f, 7.5312057f, 33.32947f, 11.731166f);
        pathInstancePath.lineTo(33.333332f, 11.979167f);
        pathInstancePath.lineTo(33.333332f, 25.520834f);
        pathInstancePath.cubicTo(33.333332f, 26.528337f, 33.14262f, 27.4913f, 32.795326f, 28.375587f);
        pathInstancePath.lineTo(35.00655f, 30.586554f);
        pathInstancePath.cubicTo(35.93124f, 28.933807f, 36.458332f, 27.028458f, 36.458332f, 25.0f);
        pathInstancePath.lineTo(36.45767f, 20.833334f);
        pathInstancePath.lineTo(39.583332f, 20.833334f);
        pathInstancePath.lineTo(39.583332f, 25.0f);
        pathInstancePath.cubicTo(39.583332f, 27.896093f, 38.739136f, 30.595015f, 37.283398f, 32.864105f);
        pathInstancePath.lineTo(46.024757f, 41.60534f);
        pathInstancePath.lineTo(43.81505f, 43.81505f);
        pathInstancePath.lineTo(8.459708f, 8.459708f);
        pathInstancePath.close();
        pathInstancePath.moveTo(16.66471f, 21.083666f);
        pathInstancePath.lineTo(28.375782f, 32.79525f);
        pathInstancePath.cubicTo(27.564268f, 33.113987f, 26.686493f, 33.300858f, 25.768835f, 33.32947f);
        pathInstancePath.lineTo(25.520834f, 33.333332f);
        pathInstancePath.lineTo(24.479166f, 33.333332f);
        pathInstancePath.cubicTo(20.247417f, 33.333332f, 16.801498f, 29.968794f, 16.670528f, 25.768835f);
        pathInstancePath.lineTo(16.666666f, 25.520834f);
        pathInstancePath.lineTo(16.66471f, 21.083666f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}

package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class float_ball_state_mike_on extends c {
    private final int width = 60;
    private final int height = 60;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 60;
        if (i16 != 0 && i16 != 1) {
            i17 = 0;
            if (i16 == 2) {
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
                pathInstancePath.cubicTo(31.328262f, 36.458332f, 36.458332f, 31.328262f, 36.458332f, 25.0f);
                pathInstancePath.lineTo(36.458332f, 20.833334f);
                pathInstancePath.lineTo(39.583332f, 20.833334f);
                pathInstancePath.lineTo(39.583332f, 25.0f);
                pathInstancePath.cubicTo(39.583332f, 32.52634f, 33.881866f, 38.721027f, 26.562386f, 39.50062f);
                pathInstancePath.lineTo(26.5625f, 45.833332f);
                pathInstancePath.lineTo(23.4375f, 45.833332f);
                pathInstancePath.lineTo(23.436659f, 39.50052f);
                pathInstancePath.cubicTo(16.117636f, 38.72049f, 10.416667f, 32.526012f, 10.416667f, 25.0f);
                pathInstancePath.lineTo(10.416667f, 20.833334f);
                pathInstancePath.lineTo(13.541667f, 20.833334f);
                pathInstancePath.close();
                pathInstancePath.moveTo(25.0f, 4.1666665f);
                pathInstancePath.cubicTo(29.602373f, 4.1666665f, 33.333332f, 7.897627f, 33.333332f, 12.5f);
                pathInstancePath.lineTo(33.333332f, 12.5f);
                pathInstancePath.lineTo(33.333332f, 25.0f);
                pathInstancePath.cubicTo(33.333332f, 29.602373f, 29.602373f, 33.333332f, 25.0f, 33.333332f);
                pathInstancePath.cubicTo(20.397627f, 33.333332f, 16.666666f, 29.602373f, 16.666666f, 25.0f);
                pathInstancePath.lineTo(16.666666f, 25.0f);
                pathInstancePath.lineTo(16.666666f, 12.5f);
                pathInstancePath.cubicTo(16.666666f, 7.897627f, 20.397627f, 4.1666665f, 25.0f, 4.1666665f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}

package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class scan_translation_hl extends c {
    private final int width = 108;
    private final int height = 108;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 108;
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
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-12470759);
                float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 16.0f, 0.0f, 1.0f, 9.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(34.16953f, 37.009228f);
                pathInstancePath.lineTo(35.931976f, 41.59285f);
                pathInstancePath.lineTo(38.864815f, 41.59285f);
                pathInstancePath.lineTo(32.066803f, 23.913153f);
                pathInstancePath.lineTo(31.717865f, 23.913153f);
                pathInstancePath.lineTo(28.785027f, 23.913153f);
                pathInstancePath.lineTo(21.987013f, 41.59285f);
                pathInstancePath.lineTo(24.919851f, 41.59285f);
                pathInstancePath.lineTo(26.682299f, 37.009228f);
                pathInstancePath.lineTo(34.16953f, 37.009228f);
                pathInstancePath.close();
                pathInstancePath.moveTo(33.162415f, 34.39001f);
                pathInstancePath.lineTo(27.689413f, 34.39001f);
                pathInstancePath.lineTo(30.425915f, 27.273148f);
                pathInstancePath.lineTo(33.162415f, 34.39001f);
                pathInstancePath.close();
                pathInstancePath.moveTo(13.695652f, 9.0f);
                pathInstancePath.lineTo(70.53812f, 9.0f);
                pathInstancePath.cubicTo(73.131454f, 9.0f, 75.233765f, 11.102315f, 75.233765f, 13.695652f);
                pathInstancePath.lineTo(75.233765f, 84.99253f);
                pathInstancePath.cubicTo(75.233765f, 87.58586f, 73.131454f, 89.68818f, 70.53812f, 89.68818f);
                pathInstancePath.lineTo(13.695652f, 89.68818f);
                pathInstancePath.cubicTo(11.102315f, 89.68818f, 9.0f, 87.58586f, 9.0f, 84.99253f);
                pathInstancePath.lineTo(9.0f, 13.695652f);
                pathInstancePath.cubicTo(9.0f, 11.102315f, 11.102315f, 9.0f, 13.695652f, 9.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(21.042503f, 53.150135f);
                pathInstancePath.lineTo(21.042503f, 57.717392f);
                pathInstancePath.lineTo(63.191265f, 57.717392f);
                pathInstancePath.lineTo(63.191265f, 53.150135f);
                pathInstancePath.lineTo(21.042503f, 53.150135f);
                pathInstancePath.close();
                pathInstancePath.moveTo(21.042503f, 63.807064f);
                pathInstancePath.lineTo(21.042503f, 68.37432f);
                pathInstancePath.lineTo(63.191265f, 68.37432f);
                pathInstancePath.lineTo(63.191265f, 63.807064f);
                pathInstancePath.lineTo(21.042503f, 63.807064f);
                pathInstancePath.close();
                pathInstancePath.moveTo(21.042503f, 72.941574f);
                pathInstancePath.lineTo(21.042503f, 77.508835f);
                pathInstancePath.lineTo(63.191265f, 77.508835f);
                pathInstancePath.lineTo(63.191265f, 72.941574f);
                pathInstancePath.lineTo(21.042503f, 72.941574f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(67.70934f, 6.0869565f);
                pathInstancePath2.lineTo(8.366434f, 6.0869565f);
                pathInstancePath2.cubicTo(7.0697656f, 6.0869565f, 6.018608f, 7.138114f, 6.018608f, 8.434783f);
                pathInstancePath2.lineTo(6.018608f, 82.17391f);
                pathInstancePath2.lineTo(4.695652f, 82.17391f);
                pathInstancePath2.cubicTo(2.1023152f, 82.17391f, -5.705862E-16f, 80.071594f, -8.881784E-16f, 77.478264f);
                pathInstancePath2.lineTo(0.0f, 4.695652f);
                pathInstancePath2.cubicTo(-3.175922E-16f, 2.1023152f, 2.1023152f, 2.2527451E-15f, 4.695652f, 1.7763568E-15f);
                pathInstancePath2.lineTo(63.01369f, 0.0f);
                pathInstancePath2.cubicTo(65.607025f, -5.0830803E-15f, 67.70934f, 2.1023152f, 67.70934f, 4.695652f);
                pathInstancePath2.lineTo(67.70934f, 6.0869565f);
                pathInstancePath2.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
                canvas.drawPath(pathInstancePath2, paintInstancePaint5);
                canvas.restore();
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}

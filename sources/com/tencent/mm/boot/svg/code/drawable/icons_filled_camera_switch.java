package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_camera_switch extends c {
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
        paintInstancePaint3.setColor(-16777216);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 6.0f, 0.0f, 1.0f, 12.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(38.197224f, 5.551115E-15f);
        pathInstancePath.cubicTo(38.698753f, 5.4589855E-15f, 39.167103f, 0.25065172f, 39.4453f, 0.6679497f);
        pathInstancePath.lineTo(45.0f, 9.0f);
        pathInstancePath.lineTo(57.0f, 9.0f);
        pathInstancePath.cubicTo(58.656853f, 9.0f, 60.0f, 10.343145f, 60.0f, 12.0f);
        pathInstancePath.lineTo(60.0f, 45.0f);
        pathInstancePath.cubicTo(60.0f, 46.656853f, 58.656853f, 48.0f, 57.0f, 48.0f);
        pathInstancePath.lineTo(3.0f, 48.0f);
        pathInstancePath.cubicTo(1.3431457f, 48.0f, 6.8642445E-15f, 46.656853f, 6.661338E-15f, 45.0f);
        pathInstancePath.lineTo(7.1054274E-15f, 12.0f);
        pathInstancePath.cubicTo(6.902521E-15f, 10.343145f, 1.3431457f, 9.0f, 3.0f, 9.0f);
        pathInstancePath.lineTo(15.0f, 9.0f);
        pathInstancePath.lineTo(20.5547f, 0.6679497f);
        pathInstancePath.cubicTo(20.8329f, 0.25065172f, 21.301247f, -3.4646604E-15f, 21.802776f, -2.220446E-15f);
        pathInstancePath.lineTo(38.197224f, 0.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(23.1f, 36.819073f);
        pathInstancePath.cubicTo(25.051779f, 38.19314f, 27.431664f, 39.0f, 30.0f, 39.0f);
        pathInstancePath.cubicTo(36.62742f, 39.0f, 42.0f, 33.62742f, 42.0f, 27.0f);
        pathInstancePath.lineTo(38.4f, 27.0f);
        pathInstancePath.cubicTo(38.4f, 31.639193f, 34.63919f, 35.4f, 30.0f, 35.4f);
        pathInstancePath.cubicTo(28.070463f, 35.4f, 26.254343f, 34.746292f, 24.801285f, 33.6f);
        pathInstancePath.lineTo(28.5f, 33.6f);
        pathInstancePath.lineTo(28.5f, 30.0f);
        pathInstancePath.lineTo(21.0f, 30.0f);
        pathInstancePath.cubicTo(20.171574f, 30.0f, 19.5f, 30.671574f, 19.5f, 31.5f);
        pathInstancePath.lineTo(19.5f, 33.6f);
        pathInstancePath.lineTo(19.5f, 39.0f);
        pathInstancePath.lineTo(23.1f, 39.0f);
        pathInstancePath.lineTo(23.1f, 36.819073f);
        pathInstancePath.close();
        pathInstancePath.moveTo(36.9f, 17.18093f);
        pathInstancePath.cubicTo(34.94822f, 15.806861f, 32.568336f, 15.0f, 30.0f, 15.0f);
        pathInstancePath.cubicTo(23.372583f, 15.0f, 18.0f, 20.372583f, 18.0f, 27.0f);
        pathInstancePath.lineTo(21.6f, 27.0f);
        pathInstancePath.cubicTo(21.6f, 22.360807f, 25.360807f, 18.6f, 30.0f, 18.6f);
        pathInstancePath.cubicTo(31.931503f, 18.6f, 33.747807f, 19.255857f, 35.198837f, 20.4f);
        pathInstancePath.lineTo(31.5f, 20.4f);
        pathInstancePath.lineTo(31.5f, 24.0f);
        pathInstancePath.lineTo(36.9f, 24.0f);
        pathInstancePath.lineTo(39.0f, 24.0f);
        pathInstancePath.cubicTo(39.828426f, 24.0f, 40.5f, 23.328426f, 40.5f, 22.5f);
        pathInstancePath.lineTo(40.5f, 15.0f);
        pathInstancePath.lineTo(36.9f, 15.0f);
        pathInstancePath.lineTo(36.9f, 17.18093f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}

package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class mmsight_camera_navbar_icon_switch extends c {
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
        paintInstancePaint3.setColor(-855310);
        canvas.save();
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 21.0f, 0.0f, 1.0f, 30.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(4.0f, 56.998116f);
        pathInstancePath.cubicTo(4.0f, 56.9978f, 73.99772f, 57.0f, 73.99772f, 57.0f);
        pathInstancePath.cubicTo(74.00232f, 57.0f, 74.0f, 14.001884f, 74.0f, 14.001884f);
        pathInstancePath.cubicTo(74.0f, 14.004772f, 56.5f, 14.0f, 56.5f, 14.0f);
        pathInstancePath.lineTo(49.0f, 4.0f);
        pathInstancePath.lineTo(29.0f, 4.0f);
        pathInstancePath.lineTo(21.5f, 14.0f);
        pathInstancePath.lineTo(3.999805f, 14.0f);
        pathInstancePath.cubicTo(3.9999309f, 14.00048f, 4.0f, 56.998116f, 4.0f, 56.998116f);
        pathInstancePath.close();
        pathInstancePath.moveTo(3.993171f, 10.0f);
        pathInstancePath.lineTo(19.5f, 10.0f);
        pathInstancePath.lineTo(27.0f, 0.0f);
        pathInstancePath.lineTo(51.0f, 0.0f);
        pathInstancePath.lineTo(58.5f, 10.0f);
        pathInstancePath.lineTo(74.00683f, 10.0f);
        pathInstancePath.cubicTo(76.20044f, 10.0f, 78.0f, 11.791705f, 78.0f, 14.001884f);
        pathInstancePath.lineTo(78.0f, 56.998116f);
        pathInstancePath.cubicTo(78.0f, 59.214787f, 76.20812f, 61.0f, 73.99772f, 61.0f);
        pathInstancePath.lineTo(4.002278f, 61.0f);
        pathInstancePath.cubicTo(1.7944237f, 61.0f, 0.0f, 59.208294f, 0.0f, 56.998116f);
        pathInstancePath.lineTo(0.0f, 14.001884f);
        pathInstancePath.cubicTo(0.0f, 11.785213f, 1.7878035f, 10.0f, 3.993171f, 10.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(21.0f, 33.0f);
        pathInstancePath2.cubicTo(21.0f, 42.941124f, 29.058874f, 51.0f, 39.0f, 51.0f);
        pathInstancePath2.cubicTo(44.03602f, 51.0f, 48.588997f, 48.93187f, 51.855957f, 45.598595f);
        pathInstancePath2.lineTo(49.027344f, 42.769985f);
        pathInstancePath2.cubicTo(46.484406f, 45.379486f, 42.931446f, 47.0f, 39.0f, 47.0f);
        pathInstancePath2.cubicTo(31.268013f, 47.0f, 25.0f, 40.731987f, 25.0f, 33.0f);
        pathInstancePath2.lineTo(30.5f, 33.0f);
        pathInstancePath2.lineTo(22.5f, 25.0f);
        pathInstancePath2.lineTo(14.5f, 33.0f);
        pathInstancePath2.lineTo(21.0f, 33.0f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(57.0f, 33.0f);
        pathInstancePath2.cubicTo(57.0f, 23.058874f, 48.941124f, 15.0f, 39.0f, 15.0f);
        pathInstancePath2.cubicTo(33.96398f, 15.0f, 29.411005f, 17.068129f, 26.144045f, 20.401403f);
        pathInstancePath2.lineTo(28.972656f, 23.230017f);
        pathInstancePath2.cubicTo(31.515596f, 20.620514f, 35.068554f, 19.0f, 39.0f, 19.0f);
        pathInstancePath2.cubicTo(46.731987f, 19.0f, 53.0f, 25.268013f, 53.0f, 33.0f);
        pathInstancePath2.lineTo(47.5f, 33.0f);
        pathInstancePath2.lineTo(55.5f, 41.0f);
        pathInstancePath2.lineTo(63.5f, 33.0f);
        pathInstancePath2.lineTo(57.0f, 33.0f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}

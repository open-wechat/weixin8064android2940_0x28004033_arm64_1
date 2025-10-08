package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class app_brand_menu_copy_shortlink extends c {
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-436207616);
        canvas.save();
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 9.0f, 0.0f, 1.0f, 9.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(43.970562f, 27.0f);
        pathInstancePath.lineTo(41.42498f, 24.454416f);
        pathInstancePath.lineTo(47.78894f, 18.090454f);
        pathInstancePath.cubicTo(51.069344f, 14.810051f, 51.069344f, 9.491465f, 47.78894f, 6.2110605f);
        pathInstancePath.cubicTo(44.508533f, 2.9306567f, 39.18995f, 2.9306567f, 35.909546f, 6.2110605f);
        pathInstancePath.lineTo(24.242283f, 17.878323f);
        pathInstancePath.cubicTo(20.96188f, 21.158726f, 20.96188f, 26.477312f, 24.242283f, 29.757717f);
        pathInstancePath.lineTo(21.6967f, 32.303303f);
        pathInstancePath.cubicTo(17.010408f, 27.61701f, 17.010408f, 20.01903f, 21.6967f, 15.332738f);
        pathInstancePath.lineTo(33.36396f, 3.6654763f);
        pathInstancePath.cubicTo(38.05025f, -1.0208153f, 45.64823f, -1.0208153f, 50.334522f, 3.6654763f);
        pathInstancePath.cubicTo(55.020817f, 8.351768f, 55.020817f, 15.949747f, 50.334522f, 20.63604f);
        pathInstancePath.lineTo(43.970562f, 27.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(10.029437f, 27.0f);
        pathInstancePath.lineTo(12.575022f, 29.545584f);
        pathInstancePath.lineTo(6.2110605f, 35.909546f);
        pathInstancePath.cubicTo(2.9306567f, 39.18995f, 2.9306567f, 44.508533f, 6.2110605f, 47.78894f);
        pathInstancePath.cubicTo(9.491465f, 51.069344f, 14.810051f, 51.069344f, 18.090454f, 47.78894f);
        pathInstancePath.lineTo(29.757717f, 36.121677f);
        pathInstancePath.cubicTo(33.03812f, 32.841274f, 33.03812f, 27.522688f, 29.757717f, 24.242283f);
        pathInstancePath.lineTo(32.303303f, 21.6967f);
        pathInstancePath.cubicTo(36.989594f, 26.38299f, 36.989594f, 33.980972f, 32.303303f, 38.667263f);
        pathInstancePath.lineTo(20.63604f, 50.334522f);
        pathInstancePath.cubicTo(15.949747f, 55.020817f, 8.351768f, 55.020817f, 3.6654763f, 50.334522f);
        pathInstancePath.cubicTo(-1.0208153f, 45.64823f, -1.0208153f, 38.05025f, 3.6654763f, 33.36396f);
        pathInstancePath.lineTo(10.029437f, 27.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}

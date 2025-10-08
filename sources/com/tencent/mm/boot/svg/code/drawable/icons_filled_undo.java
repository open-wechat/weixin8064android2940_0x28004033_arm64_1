package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_undo extends c {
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
        paintInstancePaint3.setColor(-436207616);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 6.0f, 0.0f, 1.0f, 12.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(35.25f, 22.13604f);
        pathInstancePath.lineTo(43.47792f, 30.36396f);
        pathInstancePath.lineTo(40.29594f, 33.54594f);
        pathInstancePath.lineTo(30.75f, 24.0f);
        pathInstancePath.lineTo(30.75f, 12.0f);
        pathInstancePath.lineTo(35.25f, 12.0f);
        pathInstancePath.lineTo(35.25f, 22.13604f);
        pathInstancePath.close();
        pathInstancePath.moveTo(9.395418f, 19.63806f);
        pathInstancePath.cubicTo(11.446767f, 8.465796f, 21.234737f, -5.3290705E-15f, 33.0f, -7.1054274E-15f);
        pathInstancePath.cubicTo(46.254833f, -8.881784E-15f, 57.0f, 10.745166f, 57.0f, 24.0f);
        pathInstancePath.cubicTo(57.0f, 37.254833f, 46.254833f, 48.0f, 33.0f, 48.0f);
        pathInstancePath.cubicTo(26.372583f, 48.0f, 20.372583f, 45.31371f, 16.029438f, 40.970562f);
        pathInstancePath.lineTo(20.272078f, 36.72792f);
        pathInstancePath.cubicTo(23.629839f, 40.085682f, 28.155792f, 42.0f, 33.0f, 42.0f);
        pathInstancePath.cubicTo(42.941124f, 42.0f, 51.0f, 33.941124f, 51.0f, 24.0f);
        pathInstancePath.cubicTo(51.0f, 14.058874f, 42.941124f, 6.0f, 33.0f, 6.0f);
        pathInstancePath.cubicTo(24.319149f, 6.0f, 17.07356f, 12.145084f, 15.375973f, 20.322512f);
        pathInstancePath.lineTo(21.213203f, 14.485281f);
        pathInstancePath.lineTo(25.455845f, 18.727922f);
        pathInstancePath.lineTo(13.788582f, 30.395184f);
        pathInstancePath.cubicTo(13.202796f, 30.98097f, 12.253048f, 30.98097f, 11.667262f, 30.395184f);
        pathInstancePath.lineTo(6.8034467E-13f, 18.727922f);
        pathInstancePath.lineTo(4.2426405f, 14.485281f);
        pathInstancePath.lineTo(9.395418f, 19.63806f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}

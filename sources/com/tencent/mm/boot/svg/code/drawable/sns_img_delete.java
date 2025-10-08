package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class sns_img_delete extends c {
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint2, looper);
        paintInstancePaint3.setStrokeWidth(1.0f);
        canvas.save();
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 6.0f, 0.0f, 1.0f, 4.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-1);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(15.0f, 1.0f);
        pathInstancePath.cubicTo(15.0f, 0.44771522f, 15.447715f, 0.0f, 16.0f, 0.0f);
        pathInstancePath.lineTo(32.0f, 0.0f);
        pathInstancePath.cubicTo(32.552284f, 0.0f, 33.0f, 0.44771522f, 33.0f, 1.0f);
        pathInstancePath.lineTo(33.0f, 6.0f);
        pathInstancePath.cubicTo(33.0f, 6.5522847f, 32.552284f, 7.0f, 32.0f, 7.0f);
        pathInstancePath.lineTo(16.0f, 7.0f);
        pathInstancePath.cubicTo(15.447715f, 7.0f, 15.0f, 6.5522847f, 15.0f, 6.0f);
        pathInstancePath.lineTo(15.0f, 1.0f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint5.setColor(-1);
        paintInstancePaint5.setStrokeWidth(4.5f);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(7.25f, 8.25f);
        pathInstancePath2.lineTo(40.75f, 8.25f);
        pathInstancePath2.lineTo(40.75f, 50.75f);
        pathInstancePath2.lineTo(7.25f, 50.75f);
        pathInstancePath2.lineTo(7.25f, 8.25f);
        pathInstancePath2.close();
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint6.setColor(-1);
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 17.0f, 0.0f, 1.0f, 17.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint6, looper);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(0.0f, 1.0f);
        pathInstancePath3.cubicTo(0.0f, 0.44771522f, 0.44771522f, -2.6645353E-15f, 1.0f, -2.6645353E-15f);
        pathInstancePath3.lineTo(2.0f, -2.6645353E-15f);
        pathInstancePath3.cubicTo(2.5522847f, -2.6645353E-15f, 3.0f, 0.44771522f, 3.0f, 1.0f);
        pathInstancePath3.lineTo(3.0f, 21.0f);
        pathInstancePath3.cubicTo(3.0f, 21.552284f, 2.5522847f, 22.0f, 2.0f, 22.0f);
        pathInstancePath3.lineTo(1.0f, 22.0f);
        pathInstancePath3.cubicTo(0.44771522f, 22.0f, 0.0f, 21.552284f, 0.0f, 21.0f);
        pathInstancePath3.lineTo(0.0f, 1.0f);
        pathInstancePath3.close();
        canvas.drawPath(pathInstancePath3, paintInstancePaint7);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint8 = c.instancePaint(paintInstancePaint6, looper);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(11.998957f, -1.7763568E-15f);
        pathInstancePath4.cubicTo(11.447248f, -1.7763568E-15f, 11.0f, 0.43945834f, 11.0f, 1.0024617f);
        pathInstancePath4.lineTo(11.0f, 20.997538f);
        pathInstancePath4.cubicTo(11.0f, 21.551182f, 11.44266f, 22.0f, 11.998957f, 22.0f);
        pathInstancePath4.lineTo(13.001043f, 22.0f);
        pathInstancePath4.cubicTo(13.552752f, 22.0f, 14.0f, 21.560541f, 14.0f, 20.997538f);
        pathInstancePath4.lineTo(14.0f, 1.0024617f);
        pathInstancePath4.cubicTo(14.0f, 0.44881737f, 13.55734f, -1.7763568E-15f, 13.001043f, -1.7763568E-15f);
        pathInstancePath4.lineTo(11.998957f, -1.7763568E-15f);
        pathInstancePath4.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath4, 2);
        canvas.drawPath(pathInstancePath4, paintInstancePaint8);
        canvas.restore();
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint9 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint9.setColor(-1);
        Path pathInstancePath5 = c.instancePath(looper);
        pathInstancePath5.moveTo(0.0f, 7.0f);
        pathInstancePath5.cubicTo(0.0f, 6.4477153f, 0.44771522f, 6.0f, 1.0f, 6.0f);
        pathInstancePath5.lineTo(47.0f, 6.0f);
        pathInstancePath5.cubicTo(47.552284f, 6.0f, 48.0f, 6.4477153f, 48.0f, 7.0f);
        pathInstancePath5.lineTo(48.0f, 8.0f);
        pathInstancePath5.cubicTo(48.0f, 8.552285f, 47.552284f, 9.0f, 47.0f, 9.0f);
        pathInstancePath5.lineTo(1.0f, 9.0f);
        pathInstancePath5.cubicTo(0.44771522f, 9.0f, 0.0f, 8.552285f, 0.0f, 8.0f);
        pathInstancePath5.lineTo(0.0f, 7.0f);
        pathInstancePath5.close();
        canvas.drawPath(pathInstancePath5, paintInstancePaint9);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}

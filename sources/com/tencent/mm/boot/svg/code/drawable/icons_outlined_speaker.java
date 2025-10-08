package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_speaker extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 24;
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
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 0.0f);
        pathInstancePath.lineTo(24.0f, 0.0f);
        pathInstancePath.lineTo(24.0f, 24.0f);
        pathInstancePath.lineTo(0.0f, 24.0f);
        pathInstancePath.lineTo(0.0f, 0.0f);
        pathInstancePath.close();
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16777216);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 5.2f, 0.0f, 1.0f, 3.5f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(7.212489f, 15.69777f);
        pathInstancePath2.cubicTo(9.114182f, 13.796077f, 10.2f, 11.228917f, 10.2f, 8.485281f);
        pathInstancePath2.cubicTo(10.2f, 5.7416463f, 9.114182f, 3.1744857f, 7.212489f, 1.2727922f);
        pathInstancePath2.lineTo(8.485281f, 0.0f);
        pathInstancePath2.cubicTo(10.656855f, 2.171573f, 12.0f, 5.1715727f, 12.0f, 8.485281f);
        pathInstancePath2.cubicTo(12.0f, 11.79899f, 10.656855f, 14.79899f, 8.485281f, 16.970562f);
        pathInstancePath2.lineTo(7.212489f, 15.69777f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(4.2426405f, 12.727922f);
        pathInstancePath3.cubicTo(5.361765f, 11.608798f, 6.0f, 10.09984f, 6.0f, 8.485281f);
        pathInstancePath3.cubicTo(6.0f, 6.8707223f, 5.361765f, 5.361765f, 4.2426405f, 4.2426405f);
        pathInstancePath3.lineTo(5.515433f, 2.9698484f);
        pathInstancePath3.cubicTo(6.926955f, 4.381371f, 7.8f, 6.331371f, 7.8f, 8.485281f);
        pathInstancePath3.cubicTo(7.8f, 10.639192f, 6.926955f, 12.589191f, 5.515433f, 14.000714f);
        pathInstancePath3.lineTo(4.2426405f, 12.727922f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(2.5455844f, 11.030866f);
        pathInstancePath4.cubicTo(3.1970563f, 10.379394f, 3.6f, 9.479394f, 3.6f, 8.485281f);
        pathInstancePath4.cubicTo(3.6f, 7.491169f, 3.1970563f, 6.591169f, 2.5455844f, 5.939697f);
        pathInstancePath4.lineTo(0.0f, 8.485281f);
        pathInstancePath4.lineTo(2.5455844f, 11.030866f);
        pathInstancePath4.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath4, 2);
        canvas.drawPath(pathInstancePath4, paintInstancePaint6);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}

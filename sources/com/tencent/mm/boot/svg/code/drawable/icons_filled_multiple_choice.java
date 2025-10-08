package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_multiple_choice extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 72;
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
                float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 7.0f, 0.0f, 1.0f, 12.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-1);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(55.334522f, 27.0f);
                pathInstancePath.lineTo(61.698486f, 33.36396f);
                pathInstancePath.lineTo(43.879395f, 51.183052f);
                pathInstancePath.cubicTo(43.566975f, 51.495472f, 43.16828f, 51.669037f, 42.760006f, 51.70375f);
                pathInstancePath.lineTo(42.6066f, 51.71026f);
                pathInstancePath.cubicTo(42.145943f, 51.71026f, 41.68528f, 51.534523f, 41.33381f, 51.183052f);
                pathInstancePath.lineTo(32.0f, 41.849243f);
                pathInstancePath.lineTo(38.36396f, 35.485283f);
                pathInstancePath.lineTo(42.606f, 39.727f);
                pathInstancePath.lineTo(55.334522f, 27.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(29.0f, 39.0f);
                pathInstancePath.lineTo(29.0f, 48.0f);
                pathInstancePath.lineTo(14.0f, 48.0f);
                pathInstancePath.lineTo(14.0f, 39.0f);
                pathInstancePath.lineTo(29.0f, 39.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(9.5f, 39.0f);
                pathInstancePath.lineTo(9.5f, 48.0f);
                pathInstancePath.lineTo(0.5f, 48.0f);
                pathInstancePath.lineTo(0.5f, 39.0f);
                pathInstancePath.lineTo(9.5f, 39.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(47.0f, 19.5f);
                pathInstancePath.lineTo(47.0f, 28.5f);
                pathInstancePath.lineTo(14.0f, 28.5f);
                pathInstancePath.lineTo(14.0f, 19.5f);
                pathInstancePath.lineTo(47.0f, 19.5f);
                pathInstancePath.close();
                pathInstancePath.moveTo(9.5f, 19.5f);
                pathInstancePath.lineTo(9.5f, 28.5f);
                pathInstancePath.lineTo(0.5f, 28.5f);
                pathInstancePath.lineTo(0.5f, 19.5f);
                pathInstancePath.lineTo(9.5f, 19.5f);
                pathInstancePath.close();
                pathInstancePath.moveTo(53.0f, 0.0f);
                pathInstancePath.lineTo(53.0f, 9.0f);
                pathInstancePath.lineTo(14.0f, 9.0f);
                pathInstancePath.lineTo(14.0f, 0.0f);
                pathInstancePath.lineTo(53.0f, 0.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(9.5f, 0.0f);
                pathInstancePath.lineTo(9.5f, 9.0f);
                pathInstancePath.lineTo(0.5f, 9.0f);
                pathInstancePath.lineTo(0.5f, 0.0f);
                pathInstancePath.lineTo(9.5f, 0.0f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}

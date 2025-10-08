package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class panel_icon_transfer extends c {
    private final int width = 192;
    private final int height = 192;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 192;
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
                paintInstancePaint3.setColor(-13421773);
                float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 48.0f, 0.0f, 1.0f, 48.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 9.0f, 0.0f, 1.0f, 9.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray2);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(57.0f, 42.0f);
                pathInstancePath.lineTo(71.83607f, 42.0f);
                pathInstancePath.cubicTo(73.49293f, 42.0f, 74.83607f, 43.343147f, 74.83607f, 45.0f);
                pathInstancePath.cubicTo(74.83607f, 45.95563f, 74.38078f, 46.85409f, 73.61016f, 47.419216f);
                pathInstancePath.lineTo(39.985905f, 72.077f);
                pathInstancePath.cubicTo(39.31786f, 72.5669f, 38.379154f, 72.422485f, 37.889256f, 71.75444f);
                pathInstancePath.cubicTo(37.593067f, 71.35055f, 37.51801f, 70.82548f, 37.68917f, 70.35478f);
                pathInstancePath.lineTo(44.727272f, 51.0f);
                pathInstancePath.lineTo(3.0f, 51.0f);
                pathInstancePath.cubicTo(1.3431457f, 51.0f, 2.0290612E-16f, 49.656853f, 0.0f, 48.0f);
                pathInstancePath.lineTo(0.0f, 45.0f);
                pathInstancePath.cubicTo(-2.0290612E-16f, 43.343147f, 1.3431457f, 42.0f, 3.0f, 42.0f);
                pathInstancePath.lineTo(57.0f, 42.0f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(30.272728f, 24.0f);
                pathInstancePath2.lineTo(75.0f, 24.0f);
                pathInstancePath2.cubicTo(76.65685f, 24.0f, 78.0f, 25.343145f, 78.0f, 27.0f);
                pathInstancePath2.lineTo(78.0f, 30.0f);
                pathInstancePath2.cubicTo(78.0f, 31.656855f, 76.65685f, 33.0f, 75.0f, 33.0f);
                pathInstancePath2.lineTo(21.0f, 33.0f);
                pathInstancePath2.lineTo(3.1639297f, 33.0f);
                pathInstancePath2.cubicTo(1.5070753f, 33.0f, 0.16392961f, 31.656855f, 0.16392961f, 30.0f);
                pathInstancePath2.cubicTo(0.16392961f, 29.044369f, 0.6192133f, 28.14591f, 1.3898386f, 27.580786f);
                pathInstancePath2.lineTo(35.014095f, 2.9229982f);
                pathInstancePath2.cubicTo(35.68214f, 2.4330964f, 36.620846f, 2.5775125f, 37.110744f, 3.2455602f);
                pathInstancePath2.cubicTo(37.406933f, 3.6494505f, 37.48199f, 4.174522f, 37.31083f, 4.6452203f);
                pathInstancePath2.lineTo(30.272728f, 24.0f);
                pathInstancePath2.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
                canvas.drawPath(pathInstancePath2, paintInstancePaint5);
                canvas.restore();
                canvas.restore();
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}

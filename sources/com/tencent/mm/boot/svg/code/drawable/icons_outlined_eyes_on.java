package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_eyes_on extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
        }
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
            paintInstancePaint3.setColor(-16777216);
            canvas.save();
            float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 3.0f, 0.0f, 1.0f, 15.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(33.0f, 38.4f);
            pathInstancePath.cubicTo(45.102955f, 38.4f, 56.058674f, 31.649624f, 61.943615f, 21.0f);
            pathInstancePath.cubicTo(56.058674f, 10.350376f, 45.102955f, 3.6f, 33.0f, 3.6f);
            pathInstancePath.cubicTo(20.897047f, 3.6f, 9.941325f, 10.350376f, 4.0563836f, 21.0f);
            pathInstancePath.cubicTo(9.941325f, 31.649624f, 20.897047f, 38.4f, 33.0f, 38.4f);
            pathInstancePath.close();
            pathInstancePath.moveTo(33.0f, 0.0f);
            pathInstancePath.cubicTo(47.42337f, 0.0f, 59.91619f, 8.542883f, 66.0f, 21.0f);
            pathInstancePath.cubicTo(59.91619f, 33.45712f, 47.42337f, 42.0f, 33.0f, 42.0f);
            pathInstancePath.cubicTo(18.576628f, 42.0f, 6.0838094f, 33.45712f, -1.0963674E-11f, 21.0f);
            pathInstancePath.cubicTo(6.0838094f, 8.542883f, 18.576628f, 0.0f, 33.0f, 0.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(33.0f, 29.4f);
            pathInstancePath.cubicTo(37.63919f, 29.4f, 41.4f, 25.639193f, 41.4f, 21.0f);
            pathInstancePath.cubicTo(41.4f, 16.360807f, 37.63919f, 12.6f, 33.0f, 12.6f);
            pathInstancePath.cubicTo(28.360807f, 12.6f, 24.6f, 16.360807f, 24.6f, 21.0f);
            pathInstancePath.cubicTo(24.6f, 25.639193f, 28.360807f, 29.4f, 33.0f, 29.4f);
            pathInstancePath.close();
            pathInstancePath.moveTo(33.0f, 33.0f);
            pathInstancePath.cubicTo(26.372583f, 33.0f, 21.0f, 27.627417f, 21.0f, 21.0f);
            pathInstancePath.cubicTo(21.0f, 14.372583f, 26.372583f, 9.0f, 33.0f, 9.0f);
            pathInstancePath.cubicTo(39.62742f, 9.0f, 45.0f, 14.372583f, 45.0f, 21.0f);
            pathInstancePath.cubicTo(45.0f, 27.627417f, 39.62742f, 33.0f, 33.0f, 33.0f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}

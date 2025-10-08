package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class sight_list_checkbox_unselected_red extends c {
    private final int width = 90;
    private final int height = 90;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 90;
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
                paintInstancePaint3.setColor(-27648);
                float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 11.0f, 0.0f, 1.0f, 11.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(26.4f, 1.66f);
                pathInstancePath.cubicTo(42.28f, -1.94f, 59.61f, 8.21f, 64.37f, 23.75f);
                pathInstancePath.cubicTo(69.73f, 39.03f, 61.77f, 57.35f, 46.96f, 63.88f);
                pathInstancePath.cubicTo(32.58f, 71.02f, 13.62f, 65.47f, 5.24f, 51.82f);
                pathInstancePath.cubicTo(-2.86f, 39.68f, -1.34f, 22.27f, 8.7f, 11.7f);
                pathInstancePath.cubicTo(13.34f, 6.59f, 19.66f, 3.07f, 26.4f, 1.66f);
                pathInstancePath.lineTo(26.4f, 1.66f);
                pathInstancePath.close();
                pathInstancePath.moveTo(26.42f, 4.73f);
                pathInstancePath.cubicTo(22.56f, 5.59f, 18.89f, 7.26f, 15.66f, 9.55f);
                pathInstancePath.cubicTo(3.91f, 17.54f, -0.47f, 34.34f, 5.99f, 47.02f);
                pathInstancePath.cubicTo(12.27f, 60.81f, 29.81f, 67.79f, 43.84f, 61.97f);
                pathInstancePath.cubicTo(58.14f, 56.76f, 66.51f, 39.71f, 61.68f, 25.23f);
                pathInstancePath.cubicTo(57.54f, 10.62f, 41.2f, 1.03f, 26.42f, 4.73f);
                pathInstancePath.lineTo(26.42f, 4.73f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}

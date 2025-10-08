package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class searchbar_icon extends c {
    private final int width = 96;
    private final int height = 96;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 96;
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
                paintInstancePaint3.setColor(-5592406);
                float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 18.0f, 0.0f, 1.0f, 18.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(3.35f, 12.4f);
                pathInstancePath.cubicTo(7.25f, 5.36f, 14.93f, 0.63f, 22.96f, 0.27f);
                pathInstancePath.cubicTo(31.48f, -0.27f, 40.05f, 4.2f, 44.53f, 11.46f);
                pathInstancePath.cubicTo(49.92f, 19.74f, 49.24f, 31.19f, 43.22f, 38.97f);
                pathInstancePath.cubicTo(48.42f, 44.2f, 53.65f, 49.4f, 58.86f, 54.62f);
                pathInstancePath.cubicTo(57.46f, 56.07f, 56.03f, 57.5f, 54.53f, 58.84f);
                pathInstancePath.cubicTo(49.4f, 53.57f, 44.14f, 48.41f, 38.95f, 43.2f);
                pathInstancePath.cubicTo(34.16f, 46.84f, 28.05f, 48.71f, 22.04f, 48.11f);
                pathInstancePath.cubicTo(13.48f, 47.41f, 5.55f, 41.7f, 2.22f, 33.77f);
                pathInstancePath.cubicTo(-0.77f, 26.99f, -0.35f, 18.82f, 3.35f, 12.4f);
                pathInstancePath.lineTo(3.35f, 12.4f);
                pathInstancePath.close();
                pathInstancePath.moveTo(22.25f, 6.34f);
                pathInstancePath.cubicTo(12.73f, 7.14f, 5.11f, 16.55f, 6.33f, 26.04f);
                pathInstancePath.cubicTo(7.03f, 35.6f, 16.43f, 43.3f, 25.94f, 42.13f);
                pathInstancePath.cubicTo(35.7f, 41.45f, 43.55f, 31.72f, 42.08f, 22.03f);
                pathInstancePath.cubicTo(41.15f, 12.55f, 31.71f, 5.05f, 22.25f, 6.34f);
                pathInstancePath.lineTo(22.25f, 6.34f);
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

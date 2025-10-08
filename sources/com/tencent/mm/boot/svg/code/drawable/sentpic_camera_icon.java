package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class sentpic_camera_icon extends c {
    private final int width = 128;
    private final int height = 128;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 128;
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
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-5658199);
                canvas.save();
                float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 17.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(8.006973f, 18.0f);
                pathInstancePath.cubicTo(3.584844f, 18.0f, 0.0f, 21.589066f, 0.0f, 26.007586f);
                pathInstancePath.lineTo(0.0f, 85.99242f);
                pathInstancePath.cubicTo(0.0f, 90.41488f, 3.5907528f, 94.0f, 8.006973f, 94.0f);
                pathInstancePath.lineTo(119.99303f, 94.0f);
                pathInstancePath.cubicTo(124.41515f, 94.0f, 128.0f, 90.410934f, 128.0f, 85.99242f);
                pathInstancePath.lineTo(128.0f, 26.007586f);
                pathInstancePath.cubicTo(128.0f, 21.58512f, 124.40925f, 18.0f, 119.99303f, 18.0f);
                pathInstancePath.lineTo(8.006973f, 18.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(51.428135f, 0.0f);
                pathInstancePath.lineTo(64.0f, 0.0f);
                pathInstancePath.lineTo(64.0f, 18.0f);
                pathInstancePath.lineTo(26.375288f, 18.0f);
                pathInstancePath.cubicTo(36.35272f, 18.0f, 41.71253f, 0.0f, 51.428135f, 0.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(76.5697f, 0.0f);
                pathInstancePath.lineTo(64.0f, 0.0f);
                pathInstancePath.lineTo(64.0f, 18.0f);
                pathInstancePath.lineTo(101.62471f, 18.0f);
                pathInstancePath.cubicTo(91.647285f, 18.0f, 86.28747f, 0.0f, 76.5697f, 0.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(93.0f, 53.0f);
                pathInstancePath.cubicTo(93.0f, 69.01692f, 80.01692f, 82.0f, 64.0f, 82.0f);
                pathInstancePath.cubicTo(47.983078f, 82.0f, 35.0f, 69.01692f, 35.0f, 53.0f);
                pathInstancePath.cubicTo(35.0f, 36.983078f, 47.983078f, 24.0f, 64.0f, 24.0f);
                pathInstancePath.cubicTo(80.01692f, 24.0f, 93.0f, 36.983078f, 93.0f, 53.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(84.0f, 53.0f);
                pathInstancePath.cubicTo(84.0f, 64.046f, 75.046f, 73.0f, 64.0f, 73.0f);
                pathInstancePath.cubicTo(52.954f, 73.0f, 44.0f, 64.046f, 44.0f, 53.0f);
                pathInstancePath.cubicTo(44.0f, 41.954f, 52.954f, 33.0f, 64.0f, 33.0f);
                pathInstancePath.cubicTo(75.046f, 33.0f, 84.0f, 41.954f, 84.0f, 53.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(6.4545455f, 6.4315085f);
                pathInstancePath.lineTo(24.454546f, 6.4315085f);
                pathInstancePath.lineTo(24.454546f, 12.431508f);
                pathInstancePath.lineTo(6.4545455f, 12.431508f);
                pathInstancePath.lineTo(6.4545455f, 6.4315085f);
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

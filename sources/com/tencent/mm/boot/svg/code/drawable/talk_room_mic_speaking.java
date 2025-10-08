package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class talk_room_mic_speaking extends c {
    private final int width = 80;
    private final int height = 80;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 80;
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
            float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.3333334f, 0.0f, 0.0f, 0.0f, 1.3333334f, 0.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-6626030);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(36.83f, 10.18f);
            pathInstancePath.cubicTo(38.71f, 8.29f, 40.59f, 6.41f, 42.48f, 4.54f);
            pathInstancePath.cubicTo(53.62f, 15.45f, 56.31f, 33.8f, 48.53f, 47.35f);
            pathInstancePath.cubicTo(46.75f, 50.69f, 44.3f, 53.6f, 41.66f, 56.28f);
            pathInstancePath.cubicTo(39.84f, 54.34f, 38.0f, 52.42f, 36.19f, 50.48f);
            pathInstancePath.cubicTo(41.15f, 45.64f, 44.46f, 39.07f, 44.9f, 32.11f);
            pathInstancePath.cubicTo(45.62f, 24.06f, 42.44f, 15.94f, 36.83f, 10.18f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint4.setColor(-6626030);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(29.09f, 17.92f);
            pathInstancePath2.cubicTo(30.73f, 16.27f, 32.37f, 14.63f, 34.02f, 12.99f);
            pathInstancePath2.cubicTo(39.1f, 18.26f, 41.84f, 25.78f, 40.78f, 33.09f);
            pathInstancePath2.cubicTo(40.19f, 38.61f, 37.33f, 43.62f, 33.49f, 47.54f);
            pathInstancePath2.cubicTo(31.88f, 45.86f, 30.27f, 44.18f, 28.68f, 42.48f);
            pathInstancePath2.cubicTo(35.5f, 36.1f, 35.71f, 24.52f, 29.09f, 17.92f);
            pathInstancePath2.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
            canvas.drawPath(pathInstancePath2, paintInstancePaint4);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint5.setColor(-6626030);
            Path pathInstancePath3 = c.instancePath(looper);
            pathInstancePath3.moveTo(13.42f, 19.61f);
            pathInstancePath3.cubicTo(19.82f, 17.14f, 27.45f, 22.12f, 27.94f, 28.9f);
            pathInstancePath3.cubicTo(28.83f, 35.53f, 22.57f, 41.8f, 15.94f, 40.95f);
            pathInstancePath3.cubicTo(9.72f, 40.5f, 4.88f, 34.08f, 6.19f, 27.96f);
            pathInstancePath3.cubicTo(6.92f, 24.17f, 9.75f, 20.85f, 13.42f, 19.61f);
            pathInstancePath3.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 1);
            canvas.drawPath(pathInstancePath3, paintInstancePaint5);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}

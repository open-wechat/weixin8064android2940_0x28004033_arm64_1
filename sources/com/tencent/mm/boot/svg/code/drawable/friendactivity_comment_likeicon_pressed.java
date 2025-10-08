package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class friendactivity_comment_likeicon_pressed extends c {
    private final int width = 80;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 80;
        }
        if (i16 == 1) {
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
            float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.3333334f, 0.0f, 0.0f, 0.0f, 1.3333334f, 0.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-2171170);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(10.02f, 4.03f);
            pathInstancePath.cubicTo(16.37f, -0.03f, 25.25f, 2.32f, 30.0f, 7.82f);
            pathInstancePath.cubicTo(34.75f, 2.31f, 43.65f, -0.03f, 50.0f, 4.04f);
            pathInstancePath.cubicTo(56.64f, 8.75f, 57.4f, 18.37f, 54.62f, 25.46f);
            pathInstancePath.cubicTo(49.99f, 36.69f, 40.55f, 45.38f, 30.0f, 51.04f);
            pathInstancePath.cubicTo(19.44f, 45.38f, 10.0f, 36.68f, 5.38f, 25.44f);
            pathInstancePath.cubicTo(2.59f, 18.35f, 3.37f, 8.73f, 10.02f, 4.03f);
            pathInstancePath.moveTo(10.78f, 12.53f);
            pathInstancePath.cubicTo(9.05f, 17.39f, 9.87f, 23.01f, 12.63f, 27.35f);
            pathInstancePath.cubicTo(16.91f, 34.26f, 23.39f, 39.46f, 30.0f, 44.02f);
            pathInstancePath.cubicTo(35.84f, 40.01f, 41.47f, 35.49f, 45.75f, 29.79f);
            pathInstancePath.cubicTo(48.53f, 26.15f, 50.43f, 21.67f, 50.08f, 17.01f);
            pathInstancePath.cubicTo(50.12f, 13.43f, 48.4f, 9.15f, 44.52f, 8.35f);
            pathInstancePath.cubicTo(38.67f, 6.6f, 34.27f, 11.91f, 30.0f, 14.96f);
            pathInstancePath.cubicTo(26.8f, 12.47f, 23.72f, 9.6f, 19.86f, 8.15f);
            pathInstancePath.cubicTo(16.34f, 7.44f, 12.05f, 8.89f, 10.78f, 12.53f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}

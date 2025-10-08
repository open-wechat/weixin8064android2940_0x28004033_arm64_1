package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_live_star_shine extends c {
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-1);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 0.70710677f, -0.70710677f, 12.117641f, 0.70710677f, 0.70710677f, -5.019291f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(12.1176405f, 15.899811f);
        pathInstancePath.lineTo(7.188856f, 17.772009f);
        pathInstancePath.cubicTo(6.898442f, 17.882322f, 6.573587f, 17.736322f, 6.463273f, 17.445908f);
        pathInstancePath.cubicTo(6.414396f, 17.317232f, 6.414396f, 17.1751f, 6.463273f, 17.046425f);
        pathInstancePath.lineTo(8.335471f, 12.1176405f);
        pathInstancePath.lineTo(8.335471f, 12.1176405f);
        pathInstancePath.lineTo(6.463273f, 7.188856f);
        pathInstancePath.cubicTo(6.352959f, 6.898442f, 6.49896f, 6.573587f, 6.7893744f, 6.463273f);
        pathInstancePath.cubicTo(6.91805f, 6.414396f, 7.0601807f, 6.414396f, 7.188856f, 6.463273f);
        pathInstancePath.lineTo(12.1176405f, 8.335471f);
        pathInstancePath.lineTo(12.1176405f, 8.335471f);
        pathInstancePath.lineTo(17.046425f, 6.463273f);
        pathInstancePath.cubicTo(17.33684f, 6.352959f, 17.661694f, 6.49896f, 17.772009f, 6.7893744f);
        pathInstancePath.cubicTo(17.820885f, 6.91805f, 17.820885f, 7.0601807f, 17.772009f, 7.188856f);
        pathInstancePath.lineTo(15.899811f, 12.1176405f);
        pathInstancePath.lineTo(15.899811f, 12.1176405f);
        pathInstancePath.lineTo(17.772009f, 17.046425f);
        pathInstancePath.cubicTo(17.882322f, 17.33684f, 17.736322f, 17.661694f, 17.445908f, 17.772009f);
        pathInstancePath.cubicTo(17.317232f, 17.820885f, 17.1751f, 17.820885f, 17.046425f, 17.772009f);
        pathInstancePath.lineTo(12.1176405f, 15.899811f);
        pathInstancePath.lineTo(12.1176405f, 15.899811f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}

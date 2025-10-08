package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_volume_down extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16515072);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 6.0f, 0.0f, 1.0f, 12.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(27.9f, 2.1f);
        pathInstancePath.lineTo(16.5f, 13.5f);
        pathInstancePath.lineTo(3.0f, 13.5f);
        pathInstancePath.cubicTo(1.2f, 13.5f, 0.0f, 14.7f, 0.0f, 16.5f);
        pathInstancePath.lineTo(0.0f, 31.5f);
        pathInstancePath.cubicTo(0.0f, 33.3f, 1.2f, 34.5f, 3.0f, 34.5f);
        pathInstancePath.lineTo(16.5f, 34.5f);
        pathInstancePath.lineTo(27.9f, 45.9f);
        pathInstancePath.cubicTo(28.5f, 46.5f, 29.1f, 46.8f, 30.0f, 46.8f);
        pathInstancePath.cubicTo(31.8f, 46.8f, 33.0f, 45.6f, 33.0f, 43.8f);
        pathInstancePath.lineTo(33.0f, 4.2f);
        pathInstancePath.cubicTo(33.0f, 3.3f, 32.7f, 2.7f, 32.1f, 2.1f);
        pathInstancePath.cubicTo(30.9f, 0.9f, 29.1f, 0.9f, 27.9f, 2.1f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(42.6f, 35.7f);
        pathInstancePath2.lineTo(39.3f, 32.4f);
        pathInstancePath2.lineTo(39.6f, 32.1f);
        pathInstancePath2.cubicTo(41.7f, 30.0f, 42.9f, 27.0f, 42.9f, 24.0f);
        pathInstancePath2.cubicTo(42.9f, 21.0f, 41.7f, 18.0f, 39.6f, 15.9f);
        pathInstancePath2.lineTo(39.3f, 15.6f);
        pathInstancePath2.lineTo(42.6f, 12.3f);
        pathInstancePath2.lineTo(42.9f, 12.6f);
        pathInstancePath2.cubicTo(45.9f, 15.6f, 47.7f, 19.8f, 47.7f, 24.0f);
        pathInstancePath2.cubicTo(47.7f, 28.2f, 45.9f, 32.4f, 42.9f, 35.4f);
        pathInstancePath2.lineTo(42.6f, 35.7f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}

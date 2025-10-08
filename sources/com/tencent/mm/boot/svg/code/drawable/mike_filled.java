package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class mike_filled extends c {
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(looper);
        paintInstancePaint3.setFlags(385);
        paintInstancePaint3.setStyle(Paint.Style.FILL);
        Paint paintInstancePaint4 = c.instancePaint(looper);
        paintInstancePaint4.setFlags(385);
        paintInstancePaint4.setStyle(Paint.Style.STROKE);
        paintInstancePaint3.setColor(-16777216);
        paintInstancePaint4.setStrokeWidth(1.0f);
        paintInstancePaint4.setStrokeCap(Paint.Cap.BUTT);
        paintInstancePaint4.setStrokeJoin(Paint.Join.MITER);
        paintInstancePaint4.setStrokeMiter(4.0f);
        paintInstancePaint4.setPathEffect(null);
        Path pathInstancePath = c.instancePath(looper);
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint5.setColor(-1);
        paintInstancePaint5.setColor(-1);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(0.0f, 0.0f);
        pathInstancePath2.lineTo(24.0f, 0.0f);
        pathInstancePath2.lineTo(24.0f, 24.0f);
        pathInstancePath2.lineTo(0.0f, 24.0f);
        pathInstancePath2.lineTo(0.0f, 0.0f);
        pathInstancePath2.close();
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        WeChatSVGRenderC2Java.addPath(pathInstancePath, matrixInstanceMatrix, pathInstancePath2, true);
        canvas.clipPath(pathInstancePath);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint6.setColor(-16268960);
        paintInstancePaint6.setColor(-16268960);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(7.38012f, 10.32f);
        pathInstancePath3.lineTo(7.38012f, 12.0f);
        pathInstancePath3.cubicTo(7.38012f, 14.5515f, 9.44856f, 16.62f, 12.0001f, 16.62f);
        pathInstancePath3.cubicTo(14.5517f, 16.62f, 16.6201f, 14.5515f, 16.6201f, 12.0f);
        pathInstancePath3.lineTo(16.6201f, 10.32f);
        pathInstancePath3.lineTo(17.8801f, 10.32f);
        pathInstancePath3.lineTo(17.8801f, 12.0f);
        pathInstancePath3.cubicTo(17.8801f, 15.0346f, 15.5813f, 17.5323f, 12.6301f, 17.8466f);
        pathInstancePath3.lineTo(12.6301f, 20.4f);
        pathInstancePath3.lineTo(11.3701f, 20.4f);
        pathInstancePath3.lineTo(11.3703f, 17.8466f);
        pathInstancePath3.cubicTo(8.41901f, 17.5324f, 6.12012f, 15.0346f, 6.12012f, 12.0f);
        pathInstancePath3.lineTo(6.12012f, 10.32f);
        pathInstancePath3.lineTo(7.38012f, 10.32f);
        pathInstancePath3.close();
        pathInstancePath3.moveTo(12.0001f, 3.59998f);
        pathInstancePath3.cubicTo(13.8558f, 3.59998f, 15.3601f, 5.1043f, 15.3601f, 6.95998f);
        pathInstancePath3.lineTo(15.3601f, 12.0f);
        pathInstancePath3.cubicTo(15.3601f, 13.8557f, 13.8558f, 15.36f, 12.0001f, 15.36f);
        pathInstancePath3.cubicTo(10.1444f, 15.36f, 8.64012f, 13.8557f, 8.64012f, 12.0f);
        pathInstancePath3.lineTo(8.64012f, 6.95998f);
        pathInstancePath3.cubicTo(8.64012f, 5.1043f, 10.1444f, 3.59998f, 12.0001f, 3.59998f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
        canvas.drawPath(pathInstancePath3, paintInstancePaint6);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}

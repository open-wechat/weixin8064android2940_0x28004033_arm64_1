package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class bluetooth_filled extends c {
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
        pathInstancePath3.moveTo(12.058f, 3.15895f);
        pathInstancePath3.lineTo(16.3429f, 7.44094f);
        pathInstancePath3.cubicTo(16.763f, 7.86016f, 16.7632f, 8.54056f, 16.3437f, 8.96035f);
        pathInstancePath3.cubicTo(16.3441f, 8.96055f, 16.3436f, 8.96045f, 16.3437f, 8.96035f);
        pathInstancePath3.lineTo(13.3036f, 11.9996f);
        pathInstancePath3.lineTo(16.3431f, 15.0392f);
        pathInstancePath3.cubicTo(16.7627f, 15.4589f, 16.7628f, 16.1393f, 16.3432f, 16.559f);
        pathInstancePath3.lineTo(12.0582f, 20.8443f);
        pathInstancePath3.cubicTo(11.8484f, 21.0542f, 11.5082f, 21.0542f, 11.2983f, 20.8444f);
        pathInstancePath3.cubicTo(11.1975f, 20.7436f, 11.1409f, 20.6069f, 11.1409f, 20.4644f);
        pathInstancePath3.lineTo(11.1409f, 14.1622f);
        pathInstancePath3.lineTo(7.6048f, 17.6987f);
        pathInstancePath3.lineTo(6.33838f, 16.4323f);
        pathInstancePath3.lineTo(10.7702f, 11.9996f);
        pathInstancePath3.lineTo(6.33838f, 7.56732f);
        pathInstancePath3.lineTo(7.6048f, 6.3009f);
        pathInstancePath3.lineTo(11.1409f, 9.83696f);
        pathInstancePath3.lineTo(11.1409f, 3.53901f);
        pathInstancePath3.cubicTo(11.1409f, 3.24227f, 11.3815f, 3.00171f, 11.6782f, 3.00171f);
        pathInstancePath3.cubicTo(11.8207f, 3.00171f, 11.9573f, 3.05827f, 12.058f, 3.15895f);
        pathInstancePath3.close();
        pathInstancePath3.moveTo(12.9319f, 14.1613f);
        pathInstancePath3.lineTo(12.9319f, 17.4379f);
        pathInstancePath3.lineTo(14.5707f, 15.7992f);
        pathInstancePath3.lineTo(12.9319f, 14.1613f);
        pathInstancePath3.close();
        pathInstancePath3.moveTo(12.9319f, 6.56571f);
        pathInstancePath3.lineTo(12.9319f, 9.83786f);
        pathInstancePath3.lineTo(14.568f, 8.20178f);
        pathInstancePath3.lineTo(12.9319f, 6.56571f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
        canvas.drawPath(pathInstancePath3, paintInstancePaint6);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}

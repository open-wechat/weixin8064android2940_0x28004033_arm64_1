package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_finder_enable_auto_scroll extends c {
    private final int width = 32;
    private final int height = 32;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 32;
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
        paintInstancePaint3.setColor(-436207616);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(25.333334f, 2.6666667f);
        pathInstancePath.cubicTo(26.069714f, 2.6666667f, 26.666666f, 3.2636204f, 26.666666f, 4.0f);
        pathInstancePath.lineTo(26.666666f, 28.0f);
        pathInstancePath.cubicTo(26.666666f, 28.73638f, 26.069714f, 29.333334f, 25.333334f, 29.333334f);
        pathInstancePath.lineTo(6.6666665f, 29.333334f);
        pathInstancePath.cubicTo(5.930287f, 29.333334f, 5.3333335f, 28.73638f, 5.3333335f, 28.0f);
        pathInstancePath.lineTo(5.3333335f, 4.0f);
        pathInstancePath.cubicTo(5.3333335f, 3.2636204f, 5.930287f, 2.6666667f, 6.6666665f, 2.6666667f);
        pathInstancePath.lineTo(25.333334f, 2.6666667f);
        pathInstancePath.close();
        pathInstancePath.moveTo(25.066668f, 4.266667f);
        pathInstancePath.lineTo(6.9333334f, 4.266667f);
        pathInstancePath.lineTo(6.9333334f, 27.733334f);
        pathInstancePath.lineTo(25.066668f, 27.733334f);
        pathInstancePath.lineTo(25.066668f, 4.266667f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, -1.8369701E-16f, -1.0f, 32.0f, 1.0f, -1.8369701E-16f, 2.9391522E-15f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(12.540255f, 11.284008f);
        pathInstancePath2.lineTo(13.668269f, 12.412023f);
        pathInstancePath2.lineTo(10.878406f, 15.202008f);
        pathInstancePath2.lineTo(16.699594f, 15.2023735f);
        pathInstancePath2.lineTo(16.699594f, 16.797626f);
        pathInstancePath2.lineTo(10.877405f, 16.797009f);
        pathInstancePath2.lineTo(13.668269f, 19.587978f);
        pathInstancePath2.lineTo(12.540255f, 20.715992f);
        pathInstancePath2.lineTo(8.952405f, 17.128008f);
        pathInstancePath2.lineTo(8.952277f, 17.128014f);
        pathInstancePath2.lineTo(8.177816f, 16.353554f);
        pathInstancePath2.cubicTo(7.982554f, 16.15829f, 7.982554f, 15.841709f, 8.177816f, 15.646446f);
        pathInstancePath2.lineTo(8.952277f, 14.871985f);
        pathInstancePath2.lineTo(8.952405f, 14.872008f);
        pathInstancePath2.lineTo(12.540255f, 11.284008f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(18.299595f, 15.2023735f);
        pathInstancePath2.lineTo(20.299595f, 15.2023735f);
        pathInstancePath2.lineTo(20.299595f, 16.797626f);
        pathInstancePath2.lineTo(18.299595f, 16.797626f);
        pathInstancePath2.lineTo(18.299595f, 15.2023735f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(21.899595f, 15.2023735f);
        pathInstancePath2.lineTo(23.899595f, 15.2023735f);
        pathInstancePath2.lineTo(23.899595f, 16.797626f);
        pathInstancePath2.lineTo(21.899595f, 16.797626f);
        pathInstancePath2.lineTo(21.899595f, 15.2023735f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}

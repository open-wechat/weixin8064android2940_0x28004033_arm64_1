package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_transform extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 72;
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
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(0.0f, 0.0f);
                pathInstancePath.lineTo(72.0f, 0.0f);
                pathInstancePath.lineTo(72.0f, 72.0f);
                pathInstancePath.lineTo(0.0f, 72.0f);
                pathInstancePath.lineTo(0.0f, 0.0f);
                pathInstancePath.close();
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-436207616);
                float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, -1.8369701E-16f, -1.0f, 72.0f, 1.0f, -1.8369701E-16f, 6.6130924E-15f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray);
                canvas.concat(matrixInstanceMatrix);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(57.57888f, 13.5f);
                pathInstancePath2.cubicTo(58.738678f, 13.5f, 59.67888f, 14.440202f, 59.67888f, 15.6f);
                pathInstancePath2.cubicTo(59.67888f, 16.19069f, 59.430107f, 16.754065f, 58.993565f, 17.151989f);
                pathInstancePath2.lineTo(38.315105f, 36.0f);
                pathInstancePath2.lineTo(58.993565f, 54.84801f);
                pathInstancePath2.cubicTo(59.850704f, 55.629322f, 59.912174f, 56.957546f, 59.130867f, 57.814686f);
                pathInstancePath2.cubicTo(58.732944f, 58.25123f, 58.169567f, 58.5f, 57.57888f, 58.5f);
                pathInstancePath2.lineTo(14.421122f, 58.5f);
                pathInstancePath2.cubicTo(13.261323f, 58.5f, 12.321121f, 57.5598f, 12.321121f, 56.4f);
                pathInstancePath2.cubicTo(12.321121f, 55.80931f, 12.569893f, 55.245934f, 13.006436f, 54.84801f);
                pathInstancePath2.lineTo(33.68411f, 36.0f);
                pathInstancePath2.lineTo(13.006436f, 17.151989f);
                pathInstancePath2.cubicTo(12.149298f, 16.37068f, 12.087824f, 15.042455f, 12.869133f, 14.185315f);
                pathInstancePath2.cubicTo(13.2670555f, 13.748772f, 13.830432f, 13.5f, 14.421122f, 13.5f);
                pathInstancePath2.lineTo(57.57888f, 13.5f);
                pathInstancePath2.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
                canvas.drawPath(pathInstancePath2, paintInstancePaint3);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}

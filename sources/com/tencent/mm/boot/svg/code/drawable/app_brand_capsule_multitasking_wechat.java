package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class app_brand_capsule_multitasking_wechat extends c {
    private final int width = 150;
    private final int height = 150;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 150;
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
                float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, -239.0f, 0.0f, 1.0f, -739.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 239.0f, 0.0f, 1.0f, 739.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray2);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-16139513);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(75.0f, 0.0f);
                pathInstancePath.cubicTo(116.42136f, 0.0f, 150.0f, 33.57864f, 150.0f, 75.0f);
                pathInstancePath.cubicTo(150.0f, 116.42136f, 116.42136f, 150.0f, 75.0f, 150.0f);
                pathInstancePath.cubicTo(33.57864f, 150.0f, 0.0f, 116.42136f, 0.0f, 75.0f);
                pathInstancePath.cubicTo(0.0f, 33.57864f, 33.57864f, 0.0f, 75.0f, 0.0f);
                pathInstancePath.close();
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint4.setColor(-1);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(40.333332f, 110.27027f);
                pathInstancePath2.cubicTo(37.63287f, 110.70741f, 36.316177f, 109.3305f, 37.133335f, 107.076164f);
                pathInstancePath2.lineTo(41.4f, 94.29975f);
                pathInstancePath2.cubicTo(37.380486f, 88.30855f, 35.0f, 83.169525f, 35.0f, 76.19984f);
                pathInstancePath2.cubicTo(35.0f, 56.08848f, 52.9088f, 40.0f, 75.53333f, 40.0f);
                pathInstancePath2.cubicTo(97.0912f, 40.0f, 115.0f, 56.08848f, 115.0f, 76.19984f);
                pathInstancePath2.cubicTo(115.0f, 95.78047f, 97.0912f, 110.27027f, 75.53333f, 110.27027f);
                pathInstancePath2.cubicTo(67.61395f, 110.27027f, 60.69544f, 108.47199f, 55.266666f, 104.94676f);
                pathInstancePath2.lineTo(40.333332f, 110.27027f);
                pathInstancePath2.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
                canvas.drawPath(pathInstancePath2, paintInstancePaint4);
                canvas.restore();
                canvas.restore();
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}

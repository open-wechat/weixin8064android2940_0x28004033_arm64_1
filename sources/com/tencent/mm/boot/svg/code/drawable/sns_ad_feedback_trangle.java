package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class sns_ad_feedback_trangle extends c {
    private final int width = 15;
    private final int height = 6;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 15;
        }
        if (i16 == 1) {
            return 6;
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
            c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
            canvas.save();
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-1);
            float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, -1.8369701E-16f, -1.0f, 12.71027f, 1.0f, -1.8369701E-16f, -2.4164877f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray);
            canvas.concat(matrixInstanceMatrix);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(8.416489f, -3.8531091f);
            pathInstancePath.lineTo(8.416489f, -1.4806807f);
            pathInstancePath.cubicTo(8.416489f, -0.9334073f, 8.088407f, -0.1992531f, 7.6654387f, 0.17526627f);
            pathInstancePath.lineTo(2.7301433f, 4.545249f);
            pathInstancePath.cubicTo(2.31535f, 4.91253f, 2.3161323f, 5.5073094f, 2.7301433f, 5.8721867f);
            pathInstancePath.lineTo(7.6654387f, 10.221771f);
            pathInstancePath.cubicTo(8.080232f, 10.5873375f, 8.416489f, 11.337422f, 8.416489f, 11.880487f);
            pathInstancePath.lineTo(8.416489f, 14.146891f);
            pathInstancePath.lineTo(13.147665f, 14.146891f);
            pathInstancePath.lineTo(13.147665f, -3.8531091f);
            pathInstancePath.lineTo(8.416489f, -3.8531091f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}

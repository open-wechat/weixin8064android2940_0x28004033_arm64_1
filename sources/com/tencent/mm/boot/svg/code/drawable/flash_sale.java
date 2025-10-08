package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class flash_sale extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 24;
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
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-16777216);
                float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 5.0f, 0.0f, 1.0f, 3.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(7.0744f, 0.0f);
                pathInstancePath.cubicTo(8.641f, 0.0f, 9.9111f, 1.27002f, 9.9111f, 2.83666f);
                pathInstancePath.lineTo(9.9111f, 4.80371f);
                pathInstancePath.lineTo(12.4406f, 4.80371f);
                pathInstancePath.cubicTo(12.9224f, 4.80371f, 13.3216f, 5.17722f, 13.3537f, 5.65789f);
                pathInstancePath.lineTo(14.1467f, 17.9196f);
                pathInstancePath.cubicTo(14.1803f, 18.4238f, 13.7988f, 18.8599f, 13.2946f, 18.8935f);
                pathInstancePath.lineTo(13.2337f, 18.8955f);
                pathInstancePath.lineTo(0.91505f, 18.8955f);
                pathInstancePath.cubicTo(0.40968f, 18.8955f, 0.0f, 18.4858f, 0.0f, 17.9805f);
                pathInstancePath.lineTo(0.79507f, 5.65789f);
                pathInstancePath.cubicTo(0.82712f, 5.17722f, 1.22636f, 4.80371f, 1.7081f, 4.80371f);
                pathInstancePath.lineTo(4.23773f, 4.80371f);
                pathInstancePath.lineTo(4.23773f, 2.83666f);
                pathInstancePath.cubicTo(4.23773f, 1.27002f, 5.5077f, 0.0f, 7.0744f, 0.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(7.6841f, 8.3568f);
                pathInstancePath.cubicTo(7.41968f, 8.1984f, 7.082117f, 8.255622f, 6.886029f, 8.478092f);
                pathInstancePath.lineTo(6.8262f, 8.5583f);
                pathInstancePath.lineTo(5.0417f, 11.4063f);
                pathInstancePath.lineTo(4.99799f, 11.4889f);
                pathInstancePath.cubicTo(4.839845f, 11.852157f, 5.0793934f, 12.270339f, 5.4787197f, 12.328226f);
                pathInstancePath.lineTo(5.5736f, 12.335f);
                pathInstancePath.lineTo(7.317f, 12.3348f);
                pathInstancePath.lineTo(6.2635f, 14.6503f);
                pathInstancePath.lineTo(6.2161f, 14.7381f);
                pathInstancePath.cubicTo(6.0981f, 15.0082f, 6.1941f, 15.3298f, 6.4559f, 15.4922f);
                pathInstancePath.cubicTo(6.7178f, 15.65465f, 7.056164f, 15.602693f, 7.255864f, 15.383277f);
                pathInstancePath.lineTo(7.317f, 15.304f);
                pathInstancePath.lineTo(9.4276f, 12.0518f);
                pathInstancePath.lineTo(9.473f, 11.9691f);
                pathInstancePath.cubicTo(9.637915f, 11.605286f, 9.399125f, 11.180597f, 8.996591f, 11.121783f);
                pathInstancePath.lineTo(8.9009f, 11.1149f);
                pathInstancePath.lineTo(7.0408f, 11.1147f);
                pathInstancePath.lineTo(7.8901f, 9.1956f);
                pathInstancePath.lineTo(7.936f, 9.1071f);
                pathInstancePath.cubicTo(8.0497f, 8.8353f, 7.9485f, 8.5152f, 7.6841f, 8.3568f);
                pathInstancePath.close();
                pathInstancePath.moveTo(7.0744f, 1.0979f);
                pathInstancePath.cubicTo(6.1599f, 1.0979f, 5.4103f, 1.80393f, 5.341f, 2.70063f);
                pathInstancePath.lineTo(5.3358f, 2.8365f);
                pathInstancePath.lineTo(5.3358f, 4.80371f);
                pathInstancePath.lineTo(8.813f, 4.80371f);
                pathInstancePath.lineTo(8.813f, 2.8365f);
                pathInstancePath.cubicTo(8.813f, 1.92202f, 8.107f, 1.17245f, 7.2103f, 1.10313f);
                pathInstancePath.lineTo(7.0744f, 1.0979f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}

package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_pk_crit_annouce_left extends c {
    private final int width = 56;
    private final int height = 32;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 56;
        }
        if (i16 == 1) {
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-9176);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(23.1934f, 7.64462f);
        pathInstancePath.cubicTo(23.1436f, 7.21005f, 23.6364f, 6.92552f, 23.9878f, 7.18595f);
        pathInstancePath.lineTo(27.179f, 9.55076f);
        pathInstancePath.cubicTo(27.2809f, 9.62626f, 27.4077f, 9.66023f, 27.5337f, 9.64579f);
        pathInstancePath.lineTo(31.4797f, 9.1934f);
        pathInstancePath.cubicTo(31.9143f, 9.14358f, 32.1988f, 9.6364f, 31.9384f, 9.98784f);
        pathInstancePath.lineTo(29.5736f, 13.179f);
        pathInstancePath.cubicTo(29.4981f, 13.2809f, 29.4641f, 13.4077f, 29.4786f, 13.5337f);
        pathInstancePath.lineTo(29.931f, 17.4797f);
        pathInstancePath.cubicTo(29.9808f, 17.9143f, 29.488f, 18.1988f, 29.1365f, 17.9384f);
        pathInstancePath.lineTo(25.9453f, 15.5736f);
        pathInstancePath.cubicTo(25.8434f, 15.4981f, 25.7167f, 15.4641f, 25.5907f, 15.4786f);
        pathInstancePath.lineTo(21.6446f, 15.931f);
        pathInstancePath.cubicTo(21.21f, 15.9808f, 20.9255f, 15.488f, 21.186f, 15.1365f);
        pathInstancePath.lineTo(23.5508f, 11.9453f);
        pathInstancePath.cubicTo(23.6263f, 11.8434f, 23.6602f, 11.7167f, 23.6458f, 11.5907f);
        pathInstancePath.lineTo(23.1934f, 7.64462f);
        pathInstancePath.close();
        canvas.saveLayerAlpha(null, 204, 31);
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(48.6276f, 27.0378f);
        pathInstancePath2.lineTo(50.7205f, 23.8371f);
        pathInstancePath2.cubicTo(48.1667f, 21.2606f, 44.1817f, 18.8994f, 42.0682f, 19.9442f);
        pathInstancePath2.cubicTo(40.0113f, 20.9611f, 38.7668f, 22.6919f, 38.6323f, 23.3491f);
        pathInstancePath2.cubicTo(38.7384f, 23.1654f, 39.4913f, 22.4978f, 40.7668f, 22.6219f);
        pathInstancePath2.cubicTo(43.6813f, 22.8348f, 47.2217f, 25.6545f, 48.6276f, 27.0378f);
        pathInstancePath2.close();
        Paint paintInstancePaint6 = c.instancePaint(looper);
        paintInstancePaint6.setFlags(385);
        paintInstancePaint6.setStyle(Paint.Style.FILL);
        Paint paintInstancePaint7 = c.instancePaint(looper);
        paintInstancePaint7.setFlags(385);
        paintInstancePaint7.setStyle(Paint.Style.STROKE);
        paintInstancePaint6.setColor(-16777216);
        paintInstancePaint7.setStrokeWidth(1.0f);
        paintInstancePaint7.setStrokeCap(Paint.Cap.BUTT);
        paintInstancePaint7.setStrokeJoin(Paint.Join.MITER);
        paintInstancePaint7.setStrokeMiter(4.0f);
        paintInstancePaint7.setPathEffect(null);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        WeChatSVGRenderC2Java.setLinearGradient(paintInstancePaint5, 49.763f, 20.2637f, 41.6165f, 27.1467f, new int[]{-20589, -31488}, new float[]{0.0f, 1.0f}, matrixInstanceMatrix, 0);
        canvas.saveLayerAlpha(null, 204, 31);
        Paint paintInstancePaint8 = c.instancePaint(paintInstancePaint5, looper);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint8);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}

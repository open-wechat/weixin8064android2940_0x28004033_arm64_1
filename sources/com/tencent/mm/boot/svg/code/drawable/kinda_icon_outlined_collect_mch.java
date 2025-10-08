package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class kinda_icon_outlined_collect_mch extends c {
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
                c.instanceMatrix(looper);
                c.instanceMatrixArray(looper);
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
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(27.88653f, 31.466108f);
                pathInstancePath.lineTo(28.066225f, 31.69833f);
                pathInstancePath.cubicTo(29.816444f, 34.14857f, 32.79663f, 35.7f, 36.010094f, 35.7f);
                pathInstancePath.cubicTo(38.894596f, 35.7f, 41.604324f, 34.449062f, 43.48548f, 32.280422f);
                pathInstancePath.lineTo(43.969425f, 31.672972f);
                pathInstancePath.cubicTo(44.30595f, 31.209223f, 44.74379f, 31.1818f, 45.00319f, 31.458992f);
                pathInstancePath.lineTo(45.186497f, 31.68798f);
                pathInstancePath.cubicTo(47.00873f, 34.15187f, 50.044872f, 35.7f, 53.31148f, 35.7f);
                pathInstancePath.cubicTo(54.58133f, 35.7f, 55.833035f, 35.446995f, 57.002457f, 34.995018f);
                pathInstancePath.lineTo(57.002525f, 55.873737f);
                pathInstancePath.cubicTo(57.002525f, 57.32418f, 55.826706f, 58.5f, 54.376263f, 58.5f);
                pathInstancePath.lineTo(40.5f, 58.5f);
                pathInstancePath.lineTo(40.5f, 45.0f);
                pathInstancePath.lineTo(31.5f, 45.0f);
                pathInstancePath.lineTo(31.5f, 58.5f);
                pathInstancePath.lineTo(17.628788f, 58.5f);
                pathInstancePath.cubicTo(16.178343f, 58.5f, 15.002525f, 57.32418f, 15.002525f, 55.873737f);
                pathInstancePath.lineTo(15.001129f, 35.085335f);
                pathInstancePath.cubicTo(15.91218f, 35.39009f, 16.886227f, 35.58857f, 17.90241f, 35.66842f);
                pathInstancePath.lineTo(18.567924f, 35.697247f);
                pathInstancePath.cubicTo(21.672098f, 35.7f, 24.457079f, 34.425243f, 26.404032f, 32.208424f);
                pathInstancePath.lineTo(26.86088f, 31.647106f);
                pathInstancePath.cubicTo(27.192781f, 31.203848f, 27.630913f, 31.183739f, 27.88653f, 31.466108f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint4.setColor(-16777216);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(52.499844f, 12.0f);
                pathInstancePath2.cubicTo(53.623856f, 12.0f, 54.642044f, 12.626716f, 55.15539f, 13.604061f);
                pathInstancePath2.lineTo(55.307262f, 13.942451f);
                pathInstancePath2.lineTo(60.0f, 26.4f);
                pathInstancePath2.cubicTo(60.0f, 29.08669f, 56.84016f, 32.1f, 53.31148f, 32.1f);
                pathInstancePath2.cubicTo(51.354244f, 32.1f, 49.543137f, 31.24666f, 48.28144f, 29.793364f);
                pathInstancePath2.lineTo(47.631737f, 28.999168f);
                pathInstancePath2.cubicTo(45.94007f, 27.19147f, 43.060207f, 27.23113f, 41.41867f, 29.096111f);
                pathInstancePath2.lineTo(40.766037f, 29.921478f);
                pathInstancePath2.cubicTo(39.57726f, 31.291927f, 37.86376f, 32.1f, 36.010094f, 32.1f);
                pathInstancePath2.cubicTo(34.1216f, 32.1f, 32.37735f, 31.261152f, 31.181078f, 29.840384f);
                pathInstancePath2.lineTo(30.86871f, 29.438667f);
                pathInstancePath2.lineTo(30.555408f, 29.050102f);
                pathInstancePath2.cubicTo(28.89311f, 27.213821f, 26.012299f, 27.205408f, 24.340797f, 29.043337f);
                pathInstancePath2.lineTo(23.699135f, 29.832811f);
                pathInstancePath2.cubicTo(22.570066f, 31.118382f, 21.003021f, 31.926348f, 19.286148f, 32.075085f);
                pathInstancePath2.lineTo(18.708702f, 32.1f);
                pathInstancePath2.lineTo(18.184422f, 32.079483f);
                pathInstancePath2.cubicTo(14.889109f, 31.820543f, 12.261129f, 29.823675f, 12.018318f, 26.852835f);
                pathInstancePath2.lineTo(12.0f, 26.4f);
                pathInstancePath2.lineTo(16.70822f, 13.939609f);
                pathInstancePath2.cubicTo(17.105164f, 12.889091f, 18.05004f, 12.158422f, 19.144682f, 12.022794f);
                pathInstancePath2.lineTo(19.514565f, 12.0f);
                pathInstancePath2.lineTo(52.499844f, 12.0f);
                pathInstancePath2.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
                canvas.drawPath(pathInstancePath2, paintInstancePaint4);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}

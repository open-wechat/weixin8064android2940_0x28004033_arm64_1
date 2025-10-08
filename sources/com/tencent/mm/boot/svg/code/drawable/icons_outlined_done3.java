package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_done3 extends c {
    private final int width = 80;
    private final int height = 80;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 80;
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
                paintInstancePaint3.setColor(14211288);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(0.0f, 0.0f);
                pathInstancePath.lineTo(80.0f, 0.0f);
                pathInstancePath.lineTo(80.0f, 80.0f);
                pathInstancePath.lineTo(0.0f, 80.0f);
                pathInstancePath.lineTo(0.0f, 0.0f);
                pathInstancePath.close();
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint4.setColor(-16268960);
                float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 11.0f, 0.0f, 1.0f, 11.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint4, looper);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(29.0f, 4.8333335f);
                pathInstancePath2.cubicTo(42.34688f, 4.8333335f, 53.166668f, 15.653118f, 53.166668f, 29.0f);
                pathInstancePath2.cubicTo(53.166668f, 42.34688f, 42.34688f, 53.166668f, 29.0f, 53.166668f);
                pathInstancePath2.cubicTo(15.653118f, 53.166668f, 4.8333335f, 42.34688f, 4.8333335f, 29.0f);
                pathInstancePath2.cubicTo(4.8333335f, 15.653118f, 15.653118f, 4.8333335f, 29.0f, 4.8333335f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(29.0f, 7.733333f);
                pathInstancePath2.cubicTo(17.254744f, 7.733333f, 7.733333f, 17.254744f, 7.733333f, 29.0f);
                pathInstancePath2.cubicTo(7.733333f, 40.745255f, 17.254744f, 50.266666f, 29.0f, 50.266666f);
                pathInstancePath2.cubicTo(40.745255f, 50.266666f, 50.266666f, 40.745255f, 50.266666f, 29.0f);
                pathInstancePath2.cubicTo(50.266666f, 17.254744f, 40.745255f, 7.733333f, 29.0f, 7.733333f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(40.205486f, 21.145834f);
                pathInstancePath2.lineTo(42.256096f, 23.196444f);
                pathInstancePath2.lineTo(27.87754f, 37.575f);
                pathInstancePath2.cubicTo(26.933773f, 38.51877f, 25.403625f, 38.51877f, 24.459858f, 37.575f);
                pathInstancePath2.lineTo(16.916666f, 30.031809f);
                pathInstancePath2.lineTo(18.967276f, 27.9812f);
                pathInstancePath2.lineTo(26.1687f, 35.18262f);
                pathInstancePath2.lineTo(40.205486f, 21.145834f);
                pathInstancePath2.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
                canvas.drawPath(pathInstancePath2, paintInstancePaint5);
                canvas.restore();
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}

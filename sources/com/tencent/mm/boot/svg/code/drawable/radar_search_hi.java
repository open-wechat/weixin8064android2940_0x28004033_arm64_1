package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class radar_search_hi extends c {
    private final int width = 48;
    private final int height = 48;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 48;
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
                paintInstancePaint3.setColor(-1);
                float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 5.0f, 0.0f, 1.0f, 8.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(0.0f, 0.0f);
                pathInstancePath.lineTo(6.0f, 0.0f);
                pathInstancePath.lineTo(6.0f, 13.0f);
                pathInstancePath.lineTo(19.0f, 13.0f);
                pathInstancePath.lineTo(19.0f, 0.0f);
                pathInstancePath.lineTo(25.0f, 0.0f);
                pathInstancePath.lineTo(25.0f, 32.0f);
                pathInstancePath.lineTo(19.0f, 32.0f);
                pathInstancePath.lineTo(19.0f, 18.0f);
                pathInstancePath.cubicTo(14.64f, 17.98f, 10.29f, 18.1f, 5.94f, 18.07f);
                pathInstancePath.cubicTo(5.95f, 22.71f, 6.03f, 27.36f, 6.0f, 32.0f);
                pathInstancePath.lineTo(0.0f, 32.0f);
                pathInstancePath.lineTo(0.0f, 0.0f);
                pathInstancePath.lineTo(0.0f, 0.0f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(31.0f, 0.0f);
                pathInstancePath2.lineTo(37.0f, 0.0f);
                pathInstancePath2.lineTo(37.0f, 5.0f);
                pathInstancePath2.lineTo(31.0f, 5.0f);
                pathInstancePath2.lineTo(31.0f, 0.0f);
                pathInstancePath2.lineTo(31.0f, 0.0f);
                pathInstancePath2.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
                canvas.drawPath(pathInstancePath2, paintInstancePaint5);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath3 = c.instancePath(looper);
                pathInstancePath3.moveTo(31.0f, 9.0f);
                pathInstancePath3.lineTo(37.0f, 9.0f);
                pathInstancePath3.lineTo(37.0f, 32.0f);
                pathInstancePath3.lineTo(31.0f, 32.0f);
                pathInstancePath3.lineTo(31.0f, 9.0f);
                pathInstancePath3.lineTo(31.0f, 9.0f);
                pathInstancePath3.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
                canvas.drawPath(pathInstancePath3, paintInstancePaint6);
                canvas.restore();
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}

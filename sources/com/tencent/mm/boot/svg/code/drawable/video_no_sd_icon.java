package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class video_no_sd_icon extends c {
    private final int width = 255;
    private final int height = 255;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 255;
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
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-1);
                canvas.save();
                float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 74.0f, 0.0f, 1.0f, 65.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(98.000374f, 0.0f);
                pathInstancePath.lineTo(21.999622f, 0.0f);
                pathInstancePath.lineTo(24.0f, 0.0f);
                pathInstancePath.lineTo(12.0f, 12.0f);
                pathInstancePath.lineTo(12.0f, 10.000714f);
                pathInstancePath.lineTo(12.0f, 126.0f);
                pathInstancePath.lineTo(108.0f, 126.0f);
                pathInstancePath.lineTo(108.0f, 10.000714f);
                pathInstancePath.lineTo(108.0f, 12.0f);
                pathInstancePath.lineTo(96.0f, 0.0f);
                pathInstancePath.lineTo(98.000374f, 0.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(108.0f, 114.0f);
                pathInstancePath.lineTo(96.0f, 126.0f);
                pathInstancePath.lineTo(108.0f, 126.0f);
                pathInstancePath.lineTo(108.0f, 114.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(0.0f, 48.0f);
                pathInstancePath.lineTo(12.0f, 48.0f);
                pathInstancePath.lineTo(12.0f, 126.0f);
                pathInstancePath.lineTo(0.0f, 126.0f);
                pathInstancePath.lineTo(0.0f, 48.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(0.0f, 114.0f);
                pathInstancePath.lineTo(12.0f, 126.0f);
                pathInstancePath.lineTo(0.0f, 126.0f);
                pathInstancePath.lineTo(0.0f, 114.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(0.0f, 60.0f);
                pathInstancePath.lineTo(12.0f, 48.0f);
                pathInstancePath.lineTo(0.0f, 48.0f);
                pathInstancePath.lineTo(0.0f, 60.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(36.0f, 12.0f);
                pathInstancePath.lineTo(48.0f, 12.0f);
                pathInstancePath.lineTo(48.0f, 42.0f);
                pathInstancePath.lineTo(36.0f, 42.0f);
                pathInstancePath.lineTo(36.0f, 12.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(54.0f, 12.0f);
                pathInstancePath.lineTo(66.0f, 12.0f);
                pathInstancePath.lineTo(66.0f, 42.0f);
                pathInstancePath.lineTo(54.0f, 42.0f);
                pathInstancePath.lineTo(54.0f, 12.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(72.0f, 12.0f);
                pathInstancePath.lineTo(84.0f, 12.0f);
                pathInstancePath.lineTo(84.0f, 42.0f);
                pathInstancePath.lineTo(72.0f, 42.0f);
                pathInstancePath.lineTo(72.0f, 12.0f);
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

package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class crop_video_unselected extends c {
    private final int width = 63;
    private final int height = 63;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 63;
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
                float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 6.0f, 0.0f, 1.0f, 12.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(0.0f, 0.0f);
                pathInstancePath.lineTo(51.0f, 0.0f);
                pathInstancePath.lineTo(51.0f, 3.0f);
                pathInstancePath.lineTo(0.0f, 3.0f);
                pathInstancePath.lineTo(0.0f, 0.0f);
                pathInstancePath.close();
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(0.0f, 0.0f);
                pathInstancePath2.lineTo(9.0f, 0.0f);
                pathInstancePath2.lineTo(9.0f, 41.0f);
                pathInstancePath2.lineTo(0.0f, 41.0f);
                pathInstancePath2.lineTo(0.0f, 0.0f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(3.0f, 18.222221f);
                pathInstancePath2.lineTo(3.0f, 24.296297f);
                pathInstancePath2.lineTo(6.0f, 24.296297f);
                pathInstancePath2.lineTo(6.0f, 18.222221f);
                pathInstancePath2.lineTo(3.0f, 18.222221f);
                pathInstancePath2.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
                canvas.drawPath(pathInstancePath2, paintInstancePaint5);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath3 = c.instancePath(looper);
                pathInstancePath3.moveTo(42.0f, 0.0f);
                pathInstancePath3.lineTo(51.0f, 0.0f);
                pathInstancePath3.lineTo(51.0f, 41.0f);
                pathInstancePath3.lineTo(42.0f, 41.0f);
                pathInstancePath3.lineTo(42.0f, 0.0f);
                pathInstancePath3.close();
                pathInstancePath3.moveTo(45.0f, 18.222221f);
                pathInstancePath3.lineTo(45.0f, 24.296297f);
                pathInstancePath3.lineTo(48.0f, 24.296297f);
                pathInstancePath3.lineTo(48.0f, 18.222221f);
                pathInstancePath3.lineTo(45.0f, 18.222221f);
                pathInstancePath3.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
                canvas.drawPath(pathInstancePath3, paintInstancePaint6);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath4 = c.instancePath(looper);
                pathInstancePath4.moveTo(0.0f, 38.0f);
                pathInstancePath4.lineTo(51.0f, 38.0f);
                pathInstancePath4.lineTo(51.0f, 41.0f);
                pathInstancePath4.lineTo(0.0f, 41.0f);
                pathInstancePath4.lineTo(0.0f, 38.0f);
                pathInstancePath4.close();
                canvas.drawPath(pathInstancePath4, paintInstancePaint7);
                canvas.restore();
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}

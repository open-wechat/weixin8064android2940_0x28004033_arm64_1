package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class more_icon extends c {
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
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-436207616);
                canvas.save();
                float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 3.0f, 0.0f, 1.0f, 10.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(3.75f, 2.0f);
                pathInstancePath.cubicTo(3.75f, 2.96635f, 2.96635f, 3.75f, 2.0f, 3.75f);
                pathInstancePath.cubicTo(1.03365f, 3.75f, 0.25f, 2.96635f, 0.25f, 2.0f);
                pathInstancePath.cubicTo(0.25f, 1.0333f, 1.03365f, 0.25f, 2.0f, 0.25f);
                pathInstancePath.cubicTo(2.96635f, 0.25f, 3.75f, 1.0333f, 3.75f, 2.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(9.0f, 0.25f);
                pathInstancePath.cubicTo(9.96635f, 0.25f, 10.75f, 1.0333f, 10.75f, 2.0f);
                pathInstancePath.cubicTo(10.75f, 2.96635f, 9.96635f, 3.75f, 9.0f, 3.75f);
                pathInstancePath.cubicTo(8.03365f, 3.75f, 7.25f, 2.96635f, 7.25f, 2.0f);
                pathInstancePath.cubicTo(7.25f, 1.0333f, 8.03365f, 0.25f, 9.0f, 0.25f);
                pathInstancePath.close();
                pathInstancePath.moveTo(16.0f, 0.25f);
                pathInstancePath.cubicTo(16.96635f, 0.25f, 17.75f, 1.0333f, 17.75f, 2.0f);
                pathInstancePath.cubicTo(17.75f, 2.96635f, 16.96635f, 3.75f, 16.0f, 3.75f);
                pathInstancePath.cubicTo(15.03365f, 3.75f, 14.25f, 2.96635f, 14.25f, 2.0f);
                pathInstancePath.cubicTo(14.25f, 1.0333f, 15.03365f, 0.25f, 16.0f, 0.25f);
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

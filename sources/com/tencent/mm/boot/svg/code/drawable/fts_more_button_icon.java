package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class fts_more_button_icon extends c {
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
                paintInstancePaint3.setColor(-11048043);
                canvas.save();
                float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 4.0f, 0.0f, 1.0f, 4.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(12.309931f, 11.561403f);
                pathInstancePath.lineTo(16.424265f, 15.675735f);
                pathInstancePath.lineTo(15.575736f, 16.524263f);
                pathInstancePath.lineTo(11.452851f, 12.401379f);
                pathInstancePath.cubicTo(10.24281f, 13.400067f, 8.691467f, 14.0f, 7.0f, 14.0f);
                pathInstancePath.cubicTo(3.134f, 14.0f, 0.0f, 10.866f, 0.0f, 7.0f);
                pathInstancePath.cubicTo(0.0f, 3.134f, 3.134f, 0.0f, 7.0f, 0.0f);
                pathInstancePath.cubicTo(10.866f, 0.0f, 14.0f, 3.134f, 14.0f, 7.0f);
                pathInstancePath.cubicTo(14.0f, 8.742484f, 13.363332f, 10.336264f, 12.309931f, 11.561403f);
                pathInstancePath.close();
                pathInstancePath.moveTo(12.799997f, 7.0000124f);
                pathInstancePath.cubicTo(12.799997f, 3.796755f, 10.203255f, 1.2000122f, 6.999997f, 1.2000122f);
                pathInstancePath.cubicTo(3.7967398f, 1.2000122f, 1.199997f, 3.796755f, 1.199997f, 7.0000124f);
                pathInstancePath.cubicTo(1.199997f, 10.20327f, 3.7967398f, 12.800013f, 6.999997f, 12.800013f);
                pathInstancePath.cubicTo(10.203255f, 12.800013f, 12.799997f, 10.20327f, 12.799997f, 7.0000124f);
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

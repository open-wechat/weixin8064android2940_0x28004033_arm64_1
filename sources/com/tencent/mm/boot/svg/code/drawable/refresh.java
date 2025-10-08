package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class refresh extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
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
        c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
        canvas.save();
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 9.0f, 0.0f, 1.0f, 6.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-372399);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(46.091885f, 13.908117f);
        pathInstancePath.cubicTo(50.97792f, 18.794155f, 54.0f, 25.544155f, 54.0f, 33.0f);
        pathInstancePath.cubicTo(54.0f, 47.91169f, 41.91169f, 60.0f, 27.0f, 60.0f);
        pathInstancePath.cubicTo(12.088312f, 60.0f, 0.0f, 47.91169f, 0.0f, 33.0f);
        pathInstancePath.cubicTo(0.0f, 18.088312f, 12.088312f, 6.0f, 27.0f, 6.0f);
        pathInstancePath.lineTo(27.0f, 9.6f);
        pathInstancePath.cubicTo(14.076537f, 9.6f, 3.6f, 20.076536f, 3.6f, 33.0f);
        pathInstancePath.cubicTo(3.6f, 45.923462f, 14.076537f, 56.4f, 27.0f, 56.4f);
        pathInstancePath.cubicTo(39.923462f, 56.4f, 50.4f, 45.923462f, 50.4f, 33.0f);
        pathInstancePath.cubicTo(50.4f, 26.706247f, 47.908665f, 20.816067f, 43.5463f, 16.453701f);
        pathInstancePath.lineTo(46.091885f, 13.908117f);
        pathInstancePath.close();
        pathInstancePath.moveTo(25.730843f, 9.633832f);
        pathInstancePath.cubicTo(13.397545f, 10.293022f, 3.6f, 20.502342f, 3.6f, 33.0f);
        pathInstancePath.cubicTo(3.6f, 45.923462f, 14.076537f, 56.4f, 27.0f, 56.4f);
        pathInstancePath.cubicTo(39.923462f, 56.4f, 50.4f, 45.923462f, 50.4f, 33.0f);
        pathInstancePath.cubicTo(50.4f, 26.706247f, 47.908665f, 20.816067f, 43.5463f, 16.453701f);
        pathInstancePath.lineTo(46.091885f, 13.908117f);
        pathInstancePath.cubicTo(50.97792f, 18.794155f, 54.0f, 25.544155f, 54.0f, 33.0f);
        pathInstancePath.cubicTo(54.0f, 47.91169f, 41.91169f, 60.0f, 27.0f, 60.0f);
        pathInstancePath.cubicTo(12.088312f, 60.0f, 0.0f, 47.91169f, 0.0f, 33.0f);
        pathInstancePath.cubicTo(0.0f, 18.928625f, 10.764283f, 7.3713818f, 24.507618f, 6.1135054f);
        pathInstancePath.lineTo(20.939697f, 2.5455844f);
        pathInstancePath.lineTo(23.485281f, 3.0375702E-13f);
        pathInstancePath.lineTo(30.909903f, 7.424621f);
        pathInstancePath.cubicTo(31.49569f, 8.010407f, 31.49569f, 8.9601555f, 30.909903f, 9.545941f);
        pathInstancePath.lineTo(29.424978f, 11.030866f);
        pathInstancePath.lineTo(23.485281f, 16.970562f);
        pathInstancePath.lineTo(20.939697f, 14.424978f);
        pathInstancePath.lineTo(25.730843f, 9.633832f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}

package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_pay extends c {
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16777216);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 6.0f, 0.0f, 1.0f, 12.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(3.6000366f, 33.0f);
        pathInstancePath.lineTo(3.6000366f, 44.40001f);
        pathInstancePath.lineTo(15.0f, 44.40001f);
        pathInstancePath.lineTo(15.0f, 48.0f);
        pathInstancePath.lineTo(3.0f, 48.0f);
        pathInstancePath.cubicTo(1.3431457f, 48.0f, -2.0290612E-16f, 46.656853f, 0.0f, 45.0f);
        pathInstancePath.lineTo(0.0f, 45.0f);
        pathInstancePath.lineTo(0.0f, 33.0f);
        pathInstancePath.lineTo(3.6000366f, 33.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(60.0f, 33.0f);
        pathInstancePath.lineTo(60.0f, 45.0f);
        pathInstancePath.cubicTo(60.0f, 46.656853f, 58.656853f, 48.0f, 57.0f, 48.0f);
        pathInstancePath.lineTo(45.0f, 48.0f);
        pathInstancePath.lineTo(45.0f, 44.40001f);
        pathInstancePath.lineTo(56.399963f, 44.40001f);
        pathInstancePath.lineTo(56.399963f, 33.0f);
        pathInstancePath.lineTo(60.0f, 33.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(43.91026f, 14.25f);
        pathInstancePath.lineTo(46.455845f, 16.795584f);
        pathInstancePath.lineTo(28.606602f, 34.64483f);
        pathInstancePath.cubicTo(27.43503f, 35.8164f, 25.535534f, 35.8164f, 24.363962f, 34.64483f);
        pathInstancePath.lineTo(15.0f, 25.280865f);
        pathInstancePath.lineTo(17.545584f, 22.735281f);
        pathInstancePath.lineTo(26.485281f, 31.674978f);
        pathInstancePath.lineTo(43.91026f, 14.25f);
        pathInstancePath.close();
        pathInstancePath.moveTo(15.0f, 0.0f);
        pathInstancePath.lineTo(15.0f, 3.5999908f);
        pathInstancePath.lineTo(3.6000366f, 3.5999908f);
        pathInstancePath.lineTo(3.6000366f, 15.0f);
        pathInstancePath.lineTo(0.0f, 15.0f);
        pathInstancePath.lineTo(0.0f, 3.0f);
        pathInstancePath.cubicTo(-2.0290612E-16f, 1.3431457f, 1.3431457f, 3.043592E-16f, 3.0f, 0.0f);
        pathInstancePath.lineTo(15.0f, 0.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(57.0f, 0.0f);
        pathInstancePath.cubicTo(58.656853f, 3.043592E-16f, 60.0f, 1.3431457f, 60.0f, 3.0f);
        pathInstancePath.lineTo(60.0f, 3.0f);
        pathInstancePath.lineTo(60.0f, 15.0f);
        pathInstancePath.lineTo(56.399963f, 15.0f);
        pathInstancePath.lineTo(56.399963f, 3.5999908f);
        pathInstancePath.lineTo(45.0f, 3.5999908f);
        pathInstancePath.lineTo(45.0f, 0.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}

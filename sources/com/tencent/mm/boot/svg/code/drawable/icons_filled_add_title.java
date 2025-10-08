package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_add_title extends c {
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
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 6.0f, 0.0f, 0.0f, 0.0f, 6.0f, 0.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-1);
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, -2.0f, 0.0f, 1.0f, -2.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(12.666667f, 2.0f);
        pathInstancePath.lineTo(3.3333333f, 2.0f);
        pathInstancePath.cubicTo(2.7810485f, 2.0f, 2.3333333f, 2.4477153f, 2.3333333f, 3.0f);
        pathInstancePath.lineTo(2.3333333f, 5.0f);
        pathInstancePath.cubicTo(2.3333333f, 5.5522847f, 2.7810485f, 6.0f, 3.3333333f, 6.0f);
        pathInstancePath.lineTo(6.0f, 6.0f);
        pathInstancePath.lineTo(6.0f, 6.0f);
        pathInstancePath.lineTo(6.0f, 13.0f);
        pathInstancePath.cubicTo(6.0f, 13.552284f, 6.4477153f, 14.0f, 7.0f, 14.0f);
        pathInstancePath.lineTo(9.0f, 14.0f);
        pathInstancePath.cubicTo(9.552285f, 14.0f, 10.0f, 13.552284f, 10.0f, 13.0f);
        pathInstancePath.lineTo(10.0f, 6.0f);
        pathInstancePath.lineTo(10.0f, 6.0f);
        pathInstancePath.lineTo(12.666667f, 6.0f);
        pathInstancePath.cubicTo(13.218951f, 6.0f, 13.666667f, 5.5522847f, 13.666667f, 5.0f);
        pathInstancePath.lineTo(13.666667f, 3.0f);
        pathInstancePath.cubicTo(13.666667f, 2.4477153f, 13.218951f, 2.0f, 12.666667f, 2.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(12.333333f, 3.3333333f);
        pathInstancePath.lineTo(12.333333f, 4.6666665f);
        pathInstancePath.lineTo(8.666667f, 4.6666665f);
        pathInstancePath.lineTo(8.666667f, 12.666667f);
        pathInstancePath.lineTo(7.3333335f, 12.666667f);
        pathInstancePath.lineTo(7.3333335f, 4.6666665f);
        pathInstancePath.lineTo(3.6666667f, 4.6666665f);
        pathInstancePath.lineTo(3.6666667f, 3.3333333f);
        pathInstancePath.lineTo(12.333333f, 3.3333333f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}

package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_quote_pencil extends c {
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint2, looper);
        paintInstancePaint3.setStrokeWidth(1.0f);
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint4.setColor(-16777216);
        paintInstancePaint5.setColor(-16777216);
        paintInstancePaint5.setStrokeWidth(1.5f);
        canvas.save();
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 9.0f, 0.0f, 1.0f, 7.75f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint4, looper);
        Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint5, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(33.0f, 2.0f);
        pathInstancePath.lineTo(33.0f, 5.6f);
        pathInstancePath.lineTo(3.6f, 5.6f);
        pathInstancePath.lineTo(3.6f, 52.4f);
        pathInstancePath.lineTo(50.4f, 52.4f);
        pathInstancePath.lineTo(50.4f, 23.0f);
        pathInstancePath.lineTo(54.0f, 23.0f);
        pathInstancePath.lineTo(54.0f, 53.0f);
        pathInstancePath.cubicTo(54.0f, 54.656853f, 52.656853f, 56.0f, 51.0f, 56.0f);
        pathInstancePath.lineTo(3.0f, 56.0f);
        pathInstancePath.cubicTo(1.3431457f, 56.0f, 0.0f, 54.656853f, 0.0f, 53.0f);
        pathInstancePath.lineTo(0.0f, 5.0f);
        pathInstancePath.cubicTo(0.0f, 3.3431458f, 1.3431457f, 2.0f, 3.0f, 2.0f);
        pathInstancePath.lineTo(33.0f, 2.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(52.698658f, 1.2382401f);
        pathInstancePath.lineTo(54.814667f, 3.354252f);
        pathInstancePath.cubicTo(55.39899f, 3.9385726f, 55.39899f, 4.8859434f, 54.814667f, 5.470264f);
        pathInstancePath.lineTo(26.285717f, 33.999214f);
        pathInstancePath.lineTo(19.335936f, 37.885635f);
        pathInstancePath.cubicTo(18.903196f, 38.12764f, 18.356207f, 37.97302f, 18.114202f, 37.54028f);
        pathInstancePath.cubicTo(17.960512f, 37.265457f, 17.962038f, 36.930202f, 18.118221f, 36.65679f);
        pathInstancePath.lineTo(22.054068f, 29.766817f);
        pathInstancePath.lineTo(50.582645f, 1.2382401f);
        pathInstancePath.cubicTo(51.166965f, 0.6539196f, 52.114338f, 0.6539196f, 52.698658f, 1.2382401f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint6);
        canvas.drawPath(pathInstancePath, paintInstancePaint7);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}

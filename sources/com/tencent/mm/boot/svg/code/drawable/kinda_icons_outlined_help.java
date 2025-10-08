package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class kinda_icons_outlined_help extends c {
    private final int width = 96;
    private final int height = 96;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 96;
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16777216);
        canvas.save();
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 12.0f, 0.0f, 1.0f, 12.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(36.0f, 67.68f);
        pathInstancePath.cubicTo(53.49638f, 67.68f, 67.68f, 53.49638f, 67.68f, 36.0f);
        pathInstancePath.cubicTo(67.68f, 18.503618f, 53.49638f, 4.32f, 36.0f, 4.32f);
        pathInstancePath.cubicTo(18.503618f, 4.32f, 4.32f, 18.503618f, 4.32f, 36.0f);
        pathInstancePath.cubicTo(4.32f, 53.49638f, 18.503618f, 67.68f, 36.0f, 67.68f);
        pathInstancePath.close();
        pathInstancePath.moveTo(36.0f, 72.0f);
        pathInstancePath.cubicTo(16.117748f, 72.0f, 0.0f, 55.88225f, 0.0f, 36.0f);
        pathInstancePath.cubicTo(0.0f, 16.117748f, 16.117748f, 0.0f, 36.0f, 0.0f);
        pathInstancePath.cubicTo(55.88225f, 0.0f, 72.0f, 16.117748f, 72.0f, 36.0f);
        pathInstancePath.cubicTo(72.0f, 55.88225f, 55.88225f, 72.0f, 36.0f, 72.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(25.2f, 27.745117f);
        pathInstancePath2.lineTo(29.494884f, 27.745117f);
        pathInstancePath2.cubicTo(29.771162f, 24.153488f, 32.182327f, 21.91814f, 35.974884f, 21.91814f);
        pathInstancePath2.cubicTo(39.71721f, 21.91814f, 42.128372f, 24.20372f, 42.128372f, 27.31814f);
        pathInstancePath2.cubicTo(42.128372f, 30.00558f, 40.99814f, 31.587908f, 38.084652f, 33.371162f);
        pathInstancePath2.cubicTo(34.643723f, 35.4307f, 33.036278f, 37.691162f, 33.061394f, 41.00651f);
        pathInstancePath2.lineTo(33.061394f, 43.31721f);
        pathInstancePath2.lineTo(37.456745f, 43.31721f);
        pathInstancePath2.lineTo(37.456745f, 41.68465f);
        pathInstancePath2.cubicTo(37.456745f, 39.047443f, 38.36093f, 37.64093f, 41.550697f, 35.75721f);
        pathInstancePath2.cubicTo(44.765583f, 33.823257f, 46.8f, 31.035349f, 46.8f, 27.092093f);
        pathInstancePath2.cubicTo(46.8f, 21.91814f, 42.48f, 18.0f, 36.150696f, 18.0f);
        pathInstancePath2.cubicTo(29.093023f, 18.0f, 25.476278f, 22.32f, 25.2f, 27.745117f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(35.27163f, 54.770233f);
        pathInstancePath2.cubicTo(36.904186f, 54.770233f, 38.134884f, 53.51442f, 38.134884f, 51.90698f);
        pathInstancePath2.cubicTo(38.134884f, 50.274418f, 36.904186f, 49.04372f, 35.27163f, 49.04372f);
        pathInstancePath2.cubicTo(33.664185f, 49.04372f, 32.40837f, 50.274418f, 32.40837f, 51.90698f);
        pathInstancePath2.cubicTo(32.40837f, 53.51442f, 33.664185f, 54.770233f, 35.27163f, 54.770233f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}

package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class app_attach_file_icon_music extends c {
    private final int width = 90;
    private final int height = 90;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 90;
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
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 11.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-10197008);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(46.0f, 0.0f);
        pathInstancePath.lineTo(68.0f, 22.0f);
        pathInstancePath.lineTo(68.0f, 87.0f);
        pathInstancePath.cubicTo(68.0f, 88.65685f, 66.65685f, 90.0f, 65.0f, 90.0f);
        pathInstancePath.lineTo(3.0f, 90.0f);
        pathInstancePath.cubicTo(1.3431457f, 90.0f, 2.0290612E-16f, 88.65685f, 0.0f, 87.0f);
        pathInstancePath.lineTo(0.0f, 3.0f);
        pathInstancePath.cubicTo(-2.0290612E-16f, 1.3431457f, 1.3431457f, 3.043592E-16f, 3.0f, 0.0f);
        pathInstancePath.lineTo(46.0f, 0.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16777216);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(68.0f, 22.0f);
        pathInstancePath2.lineTo(49.0f, 22.0f);
        pathInstancePath2.cubicTo(47.343147f, 22.0f, 46.0f, 20.656855f, 46.0f, 19.0f);
        pathInstancePath2.lineTo(46.0f, 0.0f);
        pathInstancePath2.lineTo(68.0f, 22.0f);
        pathInstancePath2.close();
        canvas.saveLayerAlpha(null, 51, 31);
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint4, looper);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint6.setColor(-1);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(46.252487f, 44.839684f);
        pathInstancePath3.lineTo(26.667143f, 48.85265f);
        pathInstancePath3.lineTo(26.667143f, 66.858986f);
        pathInstancePath3.lineTo(26.667143f, 68.5715f);
        pathInstancePath3.cubicTo(26.667143f, 70.166306f, 25.580133f, 71.72134f, 24.118086f, 72.391304f);
        pathInstancePath3.cubicTo(23.846298f, 72.51585f, 22.129362f, 72.89289f, 21.905174f, 72.9372f);
        pathInstancePath3.cubicTo(19.751049f, 73.36299f, 18.095936f, 71.55011f, 18.004787f, 69.71689f);
        pathInstancePath3.cubicTo(17.913637f, 67.88367f, 19.13724f, 66.35503f, 20.556929f, 66.07441f);
        pathInstancePath3.lineTo(22.858772f, 65.61942f);
        pathInstancePath3.cubicTo(24.065191f, 65.38096f, 24.934671f, 64.32279f, 24.934671f, 63.09303f);
        pathInstancePath3.lineTo(24.934671f, 46.618843f);
        pathInstancePath3.cubicTo(24.935736f, 46.618027f, 24.936798f, 46.617214f, 24.93786f, 46.6164f);
        pathInstancePath3.lineTo(24.93786f, 45.481544f);
        pathInstancePath3.cubicTo(24.93786f, 44.873074f, 25.365826f, 44.34853f, 25.961914f, 44.226395f);
        pathInstancePath3.lineTo(46.461594f, 40.026085f);
        pathInstancePath3.cubicTo(47.154797f, 39.88405f, 47.83189f, 40.330856f, 47.973923f, 41.02406f);
        pathInstancePath3.cubicTo(47.991264f, 41.10869f, 48.0f, 41.19485f, 48.0f, 41.28124f);
        pathInstancePath3.lineTo(48.0f, 44.02073f);
        pathInstancePath3.lineTo(48.0f, 62.217106f);
        pathInstancePath3.lineTo(48.0f, 63.929623f);
        pathInstancePath3.cubicTo(48.0f, 65.52442f, 46.903553f, 67.07946f, 45.42881f, 67.74942f);
        pathInstancePath3.cubicTo(45.15466f, 67.87396f, 43.422817f, 68.251015f, 43.196682f, 68.29533f);
        pathInstancePath3.cubicTo(41.023853f, 68.721115f, 39.35437f, 66.908226f, 39.26243f, 65.075005f);
        pathInstancePath3.cubicTo(39.170486f, 63.241783f, 40.404713f, 61.713146f, 41.836727f, 61.432526f);
        pathInstancePath3.lineTo(44.172447f, 60.97482f);
        pathInstancePath3.cubicTo(45.380814f, 60.738026f, 46.252487f, 59.67896f, 46.252487f, 58.447613f);
        pathInstancePath3.lineTo(46.252487f, 44.839684f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
        canvas.drawPath(pathInstancePath3, paintInstancePaint6);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
